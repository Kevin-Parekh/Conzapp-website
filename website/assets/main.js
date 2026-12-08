(function(){
  var nav=document.getElementById('nav');
  var onScroll=function(){nav.classList.toggle('scrolled',window.scrollY>20)};
  window.addEventListener('scroll',onScroll,{passive:true});onScroll();

  var burger=document.getElementById('burger'),menu=document.getElementById('menu');
  burger.addEventListener('click',function(){menu.classList.toggle('open')});
  menu.querySelectorAll('a').forEach(function(a){a.addEventListener('click',function(){menu.classList.remove('open')})});

  var count=function(el){
    var end=+el.dataset.count,suf=el.dataset.suffix||'+',t0=null;
    var step=function(ts){if(!t0)t0=ts;var p=Math.min((ts-t0)/1400,1);
      el.textContent=Math.round(end*(1-Math.pow(1-p,3)))+(p===1?suf:'');
      if(p<1)requestAnimationFrame(step)};
    requestAnimationFrame(step);
  };
  var io=new IntersectionObserver(function(es){es.forEach(function(e){
    if(!e.isIntersecting)return;
    e.target.classList.add('in');
    if(e.target.dataset.count&&!e.target.dataset.done){e.target.dataset.done=1;count(e.target)}
    io.unobserve(e.target);
  })},{threshold:.15});
  document.querySelectorAll('.reveal,[data-count]').forEach(function(el,i){
    if(el.classList.contains('reveal'))el.style.transitionDelay=(i%4)*80+'ms';
    io.observe(el);
  });

  var need=document.getElementById('need');
  document.querySelectorAll('[data-plan]').forEach(function(b){b.addEventListener('click',function(){
    var p=b.dataset.plan;
    for(var i=0;i<need.options.length;i++){if(need.options[i].text.indexOf(p.split(' ')[0])===0){need.selectedIndex=i;break}}
  })});

  document.getElementById('lead-form').addEventListener('submit',function(e){
    e.preventDefault();var f=new FormData(e.target);
    var v=function(k){return (f.get(k)||'').toString().trim()};
    var lines=[
      'Hello Kevin,',
      '',
      'I would like to enquire about a website for my practice.',
      '',
      '*Enquiry Details*',
      '*Name:* '+(v('name')||'-'),
      '*Phone:* '+(v('phone')||'-'),
      '*Email:* '+(v('email')||'-'),
      '*City / Country:* '+(v('city')||'-'),
      '*Requirement:* '+(v('need')||'-')
    ];
    if(v('msg')){lines.push('','*Details:*',v('msg'))}
    lines.push('','Please share the next steps and a convenient time for a 15 minute call.','','Sent from cztl.in');
    window.open('https://wa.me/919427690543?text='+encodeURIComponent(lines.join('\n')),'_blank');
  });
  document.getElementById('yr').textContent=new Date().getFullYear();
})();
