package p377S;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p048C4.C0558f;
import p108F.C1185L;
import p253M0.C3581n;
import p253M0.InterfaceC3590w;
import p438V0.C7000k;
import p771n2.C20728b;
import p803oi.InterfaceC21233l;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p943x2.C24883e;
import p984z0.C25512C0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S.w1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5640w1 {

    /* JADX INFO: renamed from: x */
    public static final WeakHashMap<View, C5640w1> f19107x = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    public final C5575b f19108a;

    /* JADX INFO: renamed from: b */
    public final C5575b f19109b;

    /* JADX INFO: renamed from: c */
    public final C5575b f19110c;

    /* JADX INFO: renamed from: d */
    public final C5575b f19111d;

    /* JADX INFO: renamed from: e */
    public final C5575b f19112e;

    /* JADX INFO: renamed from: f */
    public final C5575b f19113f;

    /* JADX INFO: renamed from: g */
    public final C5575b f19114g;

    /* JADX INFO: renamed from: h */
    public final C5575b f19115h;

    /* JADX INFO: renamed from: i */
    public final C5575b f19116i;

    /* JADX INFO: renamed from: j */
    public final C5622q1 f19117j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f19118k;

    /* JADX INFO: renamed from: l */
    public final C5604k1 f19119l;

    /* JADX INFO: renamed from: m */
    public final C5604k1 f19120m;

    /* JADX INFO: renamed from: n */
    public final C5622q1 f19121n;

    /* JADX INFO: renamed from: o */
    public final C5622q1 f19122o;

    /* JADX INFO: renamed from: p */
    public final C5622q1 f19123p;

    /* JADX INFO: renamed from: q */
    public final C5622q1 f19124q;

    /* JADX INFO: renamed from: r */
    public final C5622q1 f19125r;

    /* JADX INFO: renamed from: s */
    public final C5622q1 f19126s;

    /* JADX INFO: renamed from: t */
    public final C5622q1 f19127t;

    /* JADX INFO: renamed from: u */
    public final boolean f19128u;

    /* JADX INFO: renamed from: v */
    public int f19129v;

    /* JADX INFO: renamed from: w */
    public final RunnableC5597i0 f19130w;

    /* JADX INFO: renamed from: S.w1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final C5575b m8240a(int i10, String str) {
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            return new C5575b(i10, str);
        }

        /* JADX INFO: renamed from: b */
        public static final C5622q1 m8241b(int i10, String str) {
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            return new C5622q1(new C5612n0(0, 0, 0, 0), str);
        }

        /* JADX INFO: renamed from: c */
        public static C5640w1 m8242c(InterfaceC25604n interfaceC25604n) {
            View view = (View) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
            C5640w1 c5640w1M8243d = m8243d(view);
            boolean zMo31797C = interfaceC25604n.mo31797C(c5640w1M8243d) | interfaceC25604n.mo31797C(view);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5634u1(c5640w1M8243d, 0, view);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            C25555V.m31750c(c5640w1M8243d, (InterfaceC21233l) objMo31795A, interfaceC25604n);
            return c5640w1M8243d;
        }

        /* JADX INFO: renamed from: d */
        public static C5640w1 m8243d(View view) {
            C5640w1 c5640w1;
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            synchronized (weakHashMap) {
                try {
                    C5640w1 c5640w2 = weakHashMap.get(view);
                    if (c5640w2 == null) {
                        c5640w2 = new C5640w1(view);
                        weakHashMap.put(view, c5640w2);
                    }
                    c5640w1 = c5640w2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c5640w1;
        }
    }

    public C5640w1(View view) {
        C5575b c5575bM8240a = a.m8240a(4, "captionBar");
        this.f19108a = c5575bM8240a;
        C5575b c5575bM8240a2 = a.m8240a(128, "displayCutout");
        this.f19109b = c5575bM8240a2;
        C5575b c5575bM8240a3 = a.m8240a(8, "ime");
        this.f19110c = c5575bM8240a3;
        C5575b c5575bM8240a4 = a.m8240a(32, "mandatorySystemGestures");
        this.f19111d = c5575bM8240a4;
        C5575b c5575bM8240a5 = a.m8240a(2, "navigationBars");
        this.f19112e = c5575bM8240a5;
        C5575b c5575bM8240a6 = a.m8240a(1, "statusBars");
        this.f19113f = c5575bM8240a6;
        C5575b c5575bM8240a7 = a.m8240a(519, "systemBars");
        this.f19114g = c5575bM8240a7;
        C5575b c5575bM8240a8 = a.m8240a(16, "systemGestures");
        this.f19115h = c5575bM8240a8;
        C5575b c5575bM8240a9 = a.m8240a(64, "tappableElement");
        this.f19116i = c5575bM8240a9;
        C5622q1 c5622q1 = new C5622q1(new C5612n0(0, 0, 0, 0), "waterfall");
        this.f19117j = c5622q1;
        this.f19118k = C0558f.m1093h(null);
        C5604k1 c5604k1 = new C5604k1(new C5604k1(c5575bM8240a7, c5575bM8240a3), c5575bM8240a2);
        this.f19119l = c5604k1;
        this.f19120m = new C5604k1(c5604k1, new C5604k1(new C5604k1(new C5604k1(c5575bM8240a9, c5575bM8240a4), c5575bM8240a8), c5622q1));
        this.f19121n = a.m8241b(4, "captionBarIgnoringVisibility");
        this.f19122o = a.m8241b(2, "navigationBarsIgnoringVisibility");
        this.f19123p = a.m8241b(1, "statusBarsIgnoringVisibility");
        this.f19124q = a.m8241b(519, "systemBarsIgnoringVisibility");
        this.f19125r = a.m8241b(64, "tappableElementIgnoringVisibility");
        this.f19126s = new C5622q1(new C5612n0(0, 0, 0, 0), "imeAnimationTarget");
        this.f19127t = new C5622q1(new C5612n0(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f19128u = bool != null ? bool.booleanValue() : false;
        this.f19130w = new RunnableC5597i0(this);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24877V c24877vM30948a = C24861E.e.m30948a(view);
        if (c24877vM30948a != null) {
            C24877V.k kVar = c24877vM30948a.f84666a;
            c5575bM8240a.m8175f(kVar.mo31004q(4));
            c5575bM8240a2.m8175f(kVar.mo31004q(128));
            c5575bM8240a3.m8175f(kVar.mo31004q(8));
            c5575bM8240a4.m8175f(kVar.mo31004q(32));
            c5575bM8240a5.m8175f(kVar.mo31004q(2));
            c5575bM8240a6.m8175f(kVar.mo31004q(1));
            c5575bM8240a7.m8175f(kVar.mo31004q(519));
            c5575bM8240a8.m8175f(kVar.mo31004q(16));
            c5575bM8240a9.m8175f(kVar.mo31004q(64));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8238b(C5640w1 c5640w1, C24877V c24877v) {
        boolean z10 = false;
        c5640w1.f19108a.m8176g(c24877v, 0);
        c5640w1.f19110c.m8176g(c24877v, 0);
        c5640w1.f19109b.m8176g(c24877v, 0);
        c5640w1.f19112e.m8176g(c24877v, 0);
        c5640w1.f19113f.m8176g(c24877v, 0);
        c5640w1.f19114g.m8176g(c24877v, 0);
        c5640w1.f19115h.m8176g(c24877v, 0);
        c5640w1.f19116i.m8176g(c24877v, 0);
        c5640w1.f19111d.m8176g(c24877v, 0);
        c5640w1.f19121n.m8233f(C5520C1.m8125a(c24877v.f84666a.mo31000h(4)));
        c5640w1.f19122o.m8233f(C5520C1.m8125a(c24877v.f84666a.mo31000h(2)));
        c5640w1.f19123p.m8233f(C5520C1.m8125a(c24877v.f84666a.mo31000h(1)));
        c5640w1.f19124q.m8233f(C5520C1.m8125a(c24877v.f84666a.mo31000h(519)));
        c5640w1.f19125r.m8233f(C5520C1.m8125a(c24877v.f84666a.mo31000h(64)));
        C24883e c24883eMo31016f = c24877v.f84666a.mo31016f();
        c5640w1.f19117j.m8233f(C5520C1.m8125a(c24883eMo31016f != null ? C20728b.m27295b(c24883eMo31016f.f84712a.getWaterfallInsets()) : C20728b.f67325e));
        C7000k c7000k = null;
        if (c24883eMo31016f != null) {
            Path pathM31036a = Build.VERSION.SDK_INT >= 31 ? C24883e.a.m31036a(c24883eMo31016f.f84712a) : null;
            if (pathM31036a != null) {
                c7000k = new C7000k(pathM31036a);
            }
        }
        c5640w1.f19118k.setValue(c7000k);
        synchronized (C3581n.f12048c) {
            C1185L<InterfaceC3590w> c1185l = C3581n.f12055j.f12008h;
            if (c1185l != null && c1185l.m2082c()) {
                z10 = true;
            }
        }
        if (z10) {
            C3581n.m5528a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8239a(View view) {
        if (this.f19129v == 0) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            RunnableC5597i0 runnableC5597i0 = this.f19130w;
            C24861E.d.m30944m(view, runnableC5597i0);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(runnableC5597i0);
            C24861E.m30928m(view, runnableC5597i0);
        }
        this.f19129v++;
    }
}
