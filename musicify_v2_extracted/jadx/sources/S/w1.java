package S;

import V0.C2545k;
import android.graphics.Path;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import java.util.WeakHashMap;
import p468x2.C6761e;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final WeakHashMap<View, w1> f18866x = new WeakHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2048b f18867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2048b f18868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2048b f18869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2048b f18870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2048b f18871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2048b f18872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2048b f18873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2048b f18874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2048b f18875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q1 f18876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p506z0.C0 f18877k;
    public final k1 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k1 f18878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q1 f18879n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q1 f18880o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final q1 f18881p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final q1 f18882q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final q1 f18883r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final q1 f18884s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final q1 f18885t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f18886u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f18887v;
    public final RunnableC2070i0 w;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final C2048b a(int i10, String str) {
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            return new C2048b(i10, str);
        }

        public static final q1 b(int i10, String str) {
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            return new q1(new C2081n0(0, 0, 0, 0), str);
        }

        public static w1 c(InterfaceC6988n interfaceC6988n) {
            View view = (View) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29976f);
            w1 w1VarD = d(view);
            boolean zC = interfaceC6988n.C(w1VarD) | interfaceC6988n.C(view);
            Object objA = interfaceC6988n.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new u1(w1VarD, 0, view);
                interfaceC6988n.t(objA);
            }
            p506z0.V.c(w1VarD, (p308oi.l) objA, interfaceC6988n);
            return w1VarD;
        }

        public static w1 d(View view) {
            w1 w1Var;
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            synchronized (weakHashMap) {
                try {
                    w1 w1Var2 = weakHashMap.get(view);
                    if (w1Var2 == null) {
                        w1Var2 = new w1(view);
                        weakHashMap.put(view, w1Var2);
                    }
                    w1Var = w1Var2;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return w1Var;
        }
    }

    public w1(View view) {
        C2048b c2048bA = a.a(4, "captionBar");
        this.f18867a = c2048bA;
        C2048b c2048bA2 = a.a(128, "displayCutout");
        this.f18868b = c2048bA2;
        C2048b c2048bA3 = a.a(8, "ime");
        this.f18869c = c2048bA3;
        C2048b c2048bA4 = a.a(32, "mandatorySystemGestures");
        this.f18870d = c2048bA4;
        C2048b c2048bA5 = a.a(2, "navigationBars");
        this.f18871e = c2048bA5;
        C2048b c2048bA6 = a.a(1, "statusBars");
        this.f18872f = c2048bA6;
        C2048b c2048bA7 = a.a(519, "systemBars");
        this.f18873g = c2048bA7;
        C2048b c2048bA8 = a.a(16, "systemGestures");
        this.f18874h = c2048bA8;
        C2048b c2048bA9 = a.a(64, "tappableElement");
        this.f18875i = c2048bA9;
        q1 q1Var = new q1(new C2081n0(0, 0, 0, 0), "waterfall");
        this.f18876j = q1Var;
        this.f18877k = C4.f.h(null);
        k1 k1Var = new k1(new k1(c2048bA7, c2048bA3), c2048bA2);
        this.l = k1Var;
        this.f18878m = new k1(k1Var, new k1(new k1(new k1(c2048bA9, c2048bA4), c2048bA8), q1Var));
        this.f18879n = a.b(4, "captionBarIgnoringVisibility");
        this.f18880o = a.b(2, "navigationBarsIgnoringVisibility");
        this.f18881p = a.b(1, "statusBarsIgnoringVisibility");
        this.f18882q = a.b(519, "systemBarsIgnoringVisibility");
        this.f18883r = a.b(64, "tappableElementIgnoringVisibility");
        this.f18884s = new q1(new C2081n0(0, 0, 0, 0), "imeAnimationTarget");
        this.f18885t = new q1(new C2081n0(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f18886u = bool != null ? bool.booleanValue() : false;
        this.w = new RunnableC2070i0(this);
        WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
        p468x2.V vA = x2.E.e.a(view);
        if (vA != null) {
            x2.V.k kVar = vA.f82818a;
            c2048bA.f(kVar.q(4));
            c2048bA2.f(kVar.q(128));
            c2048bA3.f(kVar.q(8));
            c2048bA4.f(kVar.q(32));
            c2048bA5.f(kVar.q(2));
            c2048bA6.f(kVar.q(1));
            c2048bA7.f(kVar.q(519));
            c2048bA8.f(kVar.q(16));
            c2048bA9.f(kVar.q(64));
        }
    }

    public static void b(w1 w1Var, p468x2.V v9) {
        boolean z10 = false;
        w1Var.f18867a.g(v9, 0);
        w1Var.f18869c.g(v9, 0);
        w1Var.f18868b.g(v9, 0);
        w1Var.f18871e.g(v9, 0);
        w1Var.f18872f.g(v9, 0);
        w1Var.f18873g.g(v9, 0);
        w1Var.f18874h.g(v9, 0);
        w1Var.f18875i.g(v9, 0);
        w1Var.f18870d.g(v9, 0);
        w1Var.f18879n.f(C1.a(v9.f82818a.h(4)));
        w1Var.f18880o.f(C1.a(v9.f82818a.h(2)));
        w1Var.f18881p.f(C1.a(v9.f82818a.h(1)));
        w1Var.f18882q.f(C1.a(v9.f82818a.h(519)));
        w1Var.f18883r.f(C1.a(v9.f82818a.h(64)));
        C6761e c6761eF = v9.f82818a.f();
        w1Var.f18876j.f(C1.a(c6761eF != null ? p272n2.b.b(c6761eF.f82863a.getWaterfallInsets()) : p272n2.b.f65669e));
        C2545k c2545k = null;
        if (c6761eF != null) {
            Path pathA = Build.VERSION.SDK_INT >= 31 ? C6761e.a.a(c6761eF.f82863a) : null;
            if (pathA != null) {
                c2545k = new C2545k(pathA);
            }
        }
        w1Var.f18877k.setValue(c2545k);
        synchronized (M0.n.f11908c) {
            F.L<M0.w> l = M0.n.f11915j.f11869h;
            if (l != null && l.c()) {
                z10 = true;
            }
        }
        if (z10) {
            M0.n.a();
        }
    }

    public final void a(View view) {
        if (this.f18887v == 0) {
            WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
            RunnableC2070i0 runnableC2070i0 = this.w;
            x2.E.d.m(view, runnableC2070i0);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(runnableC2070i0);
            p468x2.E.m(view, runnableC2070i0);
        }
        this.f18887v++;
    }
}
