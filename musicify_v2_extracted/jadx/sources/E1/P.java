package E1;

import Ba.a0;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.internal.measurement.C4609h0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p020ai.InterfaceC2824d;
import p024b0.C3038r1;
import p024b0.C3041s1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class P implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f3079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V f3080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p308oi.l<? super List<? extends InterfaceC1051j>, Unit> f3082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p308oi.l<? super C1057p, Unit> f3083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public L f3084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1058q f3085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3087j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f3088k;
    public final C1047f l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final B0.c<a> f3089m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public O f3090n;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a HideKeyboard;
        public static final a ShowKeyboard;
        public static final a StartInput;
        public static final a StopInput;

        static {
            a aVar = new a("StartInput", 0);
            StartInput = aVar;
            a aVar2 = new a("StopInput", 1);
            StopInput = aVar2;
            a aVar3 = new a("ShowKeyboard", 2);
            ShowKeyboard = aVar3;
            a aVar4 = new a("HideKeyboard", 3);
            HideKeyboard = aVar4;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3091a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f3091a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<List<? extends InterfaceC1051j>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f3092a = new c(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC1051j> list) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<C1057p, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f3093a = new d(1);

        @Override // p308oi.l
        public final /* synthetic */ Unit invoke(C1057p c1057p) {
            int i10 = c1057p.f3146a;
            return Unit.f62964a;
        }
    }

    public P(View view, androidx.compose.ui.platform.a aVar) {
        r rVar = new r(view);
        V v9 = new V(Choreographer.getInstance(), 0);
        this.f3078a = view;
        this.f3079b = rVar;
        this.f3080c = v9;
        this.f3082e = T.f3097a;
        this.f3083f = U.f3098a;
        this.f3084g = new L(4, p507z1.W.f86327b, "");
        this.f3085h = C1058q.f3147g;
        this.f3086i = new ArrayList();
        this.f3087j = p020ai.l.a(p020ai.m.NONE, new Q(this, 0));
        this.l = new C1047f(aVar, rVar);
        this.f3089m = new B0.c<>(0, new a[16]);
    }

    @Override // E1.E
    public final void a() {
        i(a.StartInput);
    }

    @Override // E1.E
    public final void b(L l, B b10, p507z1.Q q2, C3041s1 c3041s1, U0.d dVar, U0.d dVar2) {
        C1047f c1047f = this.l;
        synchronized (c1047f.f3113c) {
            try {
                c1047f.f3120j = l;
                c1047f.l = b10;
                c1047f.f3121k = q2;
                c1047f.f3122m = c3041s1;
                c1047f.f3123n = dVar;
                c1047f.f3124o = dVar2;
                if (c1047f.f3115e || c1047f.f3114d) {
                    c1047f.a();
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // E1.E
    public final void c() {
        this.f3081d = false;
        this.f3082e = c.f3092a;
        this.f3083f = d.f3093a;
        this.f3088k = null;
        i(a.StopInput);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [ai.k, java.lang.Object] */
    @Override // E1.E
    public final void d(L l, L l10) {
        boolean z10 = (p507z1.W.c(this.f3084g.f3072b, l10.f3072b) && kotlin.jvm.internal.l.c(this.f3084g.f3073c, l10.f3073c)) ? false : true;
        this.f3084g = l10;
        int size = this.f3086i.size();
        for (int i10 = 0; i10 < size; i10++) {
            F f10 = (F) ((WeakReference) this.f3086i.get(i10)).get();
            if (f10 != null) {
                f10.f3058d = l10;
            }
        }
        C1047f c1047f = this.l;
        synchronized (c1047f.f3113c) {
            c1047f.f3120j = null;
            c1047f.l = null;
            c1047f.f3121k = null;
            c1047f.f3122m = C1045d.f3109a;
            c1047f.f3123n = null;
            c1047f.f3124o = null;
            Unit unit = Unit.f62964a;
        }
        if (kotlin.jvm.internal.l.c(l, l10)) {
            if (z10) {
                r rVar = this.f3079b;
                int iG = p507z1.W.g(l10.f3072b);
                int iF = p507z1.W.f(l10.f3072b);
                p507z1.W w = this.f3084g.f3073c;
                int iG2 = w != null ? p507z1.W.g(w.f86329a) : -1;
                p507z1.W w10 = this.f3084g.f3073c;
                rVar.a(iG, iF, iG2, w10 != null ? p507z1.W.f(w10.f86329a) : -1);
                return;
            }
            return;
        }
        if (l != null && (!kotlin.jvm.internal.l.c(l.f3071a.f86347b, l10.f3071a.f86347b) || (p507z1.W.c(l.f3072b, l10.f3072b) && !kotlin.jvm.internal.l.c(l.f3073c, l10.f3073c)))) {
            r rVar2 = this.f3079b;
            ((InputMethodManager) rVar2.f3155b.getValue()).restartInput(rVar2.f3154a);
            return;
        }
        int size2 = this.f3086i.size();
        for (int i11 = 0; i11 < size2; i11++) {
            F f11 = (F) ((WeakReference) this.f3086i.get(i11)).get();
            if (f11 != null) {
                L l11 = this.f3084g;
                r rVar3 = this.f3079b;
                if (f11.f3062h) {
                    f11.f3058d = l11;
                    if (f11.f3060f) {
                        ((InputMethodManager) rVar3.f3155b.getValue()).updateExtractedText(rVar3.f3154a, f11.f3059e, C1059s.g(l11));
                    }
                    p507z1.W w11 = l11.f3073c;
                    int iG3 = w11 != null ? p507z1.W.g(w11.f86329a) : -1;
                    p507z1.W w12 = l11.f3073c;
                    int iF2 = w12 != null ? p507z1.W.f(w12.f86329a) : -1;
                    long j10 = l11.f3072b;
                    rVar3.a(p507z1.W.g(j10), p507z1.W.f(j10), iG3, iF2);
                }
            }
        }
    }

    @Override // E1.E
    public final void e() {
        i(a.HideKeyboard);
    }

    @Override // E1.E
    public final void f() {
        i(a.ShowKeyboard);
    }

    @Override // E1.E
    public final void g(L l, C1058q c1058q, C3038r1 c3038r1, a0 a0Var) {
        this.f3081d = true;
        this.f3084g = l;
        this.f3085h = c1058q;
        this.f3082e = c3038r1;
        this.f3083f = a0Var;
        i(a.StartInput);
    }

    @Override // E1.E
    @InterfaceC2824d
    public final void h(U0.d dVar) {
        Rect rect;
        this.f3088k = new Rect(p347qi.a.b(dVar.f21745a), p347qi.a.b(dVar.f21746b), p347qi.a.b(dVar.f21747c), p347qi.a.b(dVar.f21748d));
        if (!this.f3086i.isEmpty() || (rect = this.f3088k) == null) {
            return;
        }
        this.f3078a.requestRectangleOnScreen(new Rect(rect));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [E1.O, java.lang.Runnable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(a aVar) {
        this.f3089m.e(aVar);
        if (this.f3090n == null) {
            ?? r10 = new Runnable() { // from class: E1.O
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v5, types: [ai.k, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v3, types: [ai.k, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.Boolean] */
                /* JADX WARN: Type inference failed for: r8v6, types: [T, java.lang.Boolean] */
                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindFocus;
                    P p8 = this.f3077a;
                    p8.f3090n = null;
                    View view = p8.f3078a;
                    boolean zIsFocused = view.isFocused();
                    B0.c<P.a> cVar = p8.f3089m;
                    if (!zIsFocused && (viewFindFocus = view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                        cVar.o();
                        return;
                    }
                    kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                    kotlin.jvm.internal.F f11 = new kotlin.jvm.internal.F();
                    P.a[] aVarArr = cVar.f755a;
                    int i10 = cVar.f757c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        P.a aVar2 = aVarArr[i11];
                        int i12 = P.b.f3091a[aVar2.ordinal()];
                        if (i12 == 1) {
                            ?? r11 = Boolean.TRUE;
                            f10.f62969a = r11;
                            f11.f62969a = r11;
                        } else if (i12 == 2) {
                            ?? r12 = Boolean.FALSE;
                            f10.f62969a = r12;
                            f11.f62969a = r12;
                        } else {
                            if (i12 != 3 && i12 != 4) {
                                throw new p020ai.n();
                            }
                            if (!kotlin.jvm.internal.l.c(f10.f62969a, Boolean.FALSE)) {
                                f11.f62969a = Boolean.valueOf(aVar2 == P.a.ShowKeyboard);
                            }
                        }
                    }
                    cVar.o();
                    boolean zC = kotlin.jvm.internal.l.c(f10.f62969a, Boolean.TRUE);
                    r rVar = p8.f3079b;
                    if (zC) {
                        ((InputMethodManager) rVar.f3155b.getValue()).restartInput(rVar.f3154a);
                    }
                    Boolean bool = (Boolean) f11.f62969a;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            rVar.f3156c.f82884a.b();
                        } else {
                            rVar.f3156c.f82884a.a();
                        }
                    }
                    if (kotlin.jvm.internal.l.c(f10.f62969a, Boolean.FALSE)) {
                        ((InputMethodManager) rVar.f3155b.getValue()).restartInput(rVar.f3154a);
                    }
                }
            };
            this.f3080c.execute(r10);
            this.f3090n = r10;
        }
    }
}
