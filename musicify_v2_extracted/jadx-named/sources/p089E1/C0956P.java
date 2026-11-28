package p089E1;

import ai.C8535l;
import ai.C8537n;
import ai.EnumC8536m;
import ai.InterfaceC8527d;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.google.android.gms.internal.measurement.C17167h0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p032Ba.C0304a0;
import p419U0.C6544d;
import p558b0.C9715r1;
import p558b0.C9718s1;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: E1.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class C0956P implements InterfaceC0945E {

    /* JADX INFO: renamed from: a */
    public final View f3081a;

    /* JADX INFO: renamed from: b */
    public final C0983r f3082b;

    /* JADX INFO: renamed from: c */
    public final ExecutorC0961V f3083c;

    /* JADX INFO: renamed from: d */
    public boolean f3084d;

    /* JADX INFO: renamed from: e */
    public InterfaceC21233l<? super List<? extends InterfaceC0975j>, Unit> f3085e;

    /* JADX INFO: renamed from: f */
    public InterfaceC21233l<? super C0981p, Unit> f3086f;

    /* JADX INFO: renamed from: g */
    public C0952L f3087g;

    /* JADX INFO: renamed from: h */
    public C0982q f3088h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f3089i;

    /* JADX INFO: renamed from: j */
    public final Object f3090j;

    /* JADX INFO: renamed from: k */
    public Rect f3091k;

    /* JADX INFO: renamed from: l */
    public final C0971f f3092l;

    /* JADX INFO: renamed from: m */
    public final C0212c<a> f3093m;

    /* JADX INFO: renamed from: n */
    public RunnableC0955O f3094n;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: E1.P$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: E1.P$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f3095a;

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
            f3095a = iArr;
        }
    }

    /* JADX INFO: renamed from: E1.P$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<List<? extends InterfaceC0975j>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f3096a = new c(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(List<? extends InterfaceC0975j> list) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: E1.P$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21233l<C0981p, Unit> {

        /* JADX INFO: renamed from: a */
        public static final d f3097a = new d(1);

        @Override // p803oi.InterfaceC21233l
        public final /* synthetic */ Unit invoke(C0981p c0981p) {
            int i10 = c0981p.f3151a;
            return Unit.f64582a;
        }
    }

    public C0956P(View view, ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a) {
        C0983r c0983r = new C0983r(view);
        ExecutorC0961V executorC0961V = new ExecutorC0961V(Choreographer.getInstance(), 0);
        this.f3081a = view;
        this.f3082b = c0983r;
        this.f3083c = executorC0961V;
        this.f3085e = C0959T.f3101a;
        this.f3086f = C0960U.f3102a;
        this.f3087g = new C0952L(4, C25664W.f88245b, "");
        this.f3088h = C0982q.f3152g;
        this.f3089i = new ArrayList();
        this.f3090j = C8535l.m11030a(EnumC8536m.NONE, new C0957Q(this, 0));
        this.f3092l = new C0971f(viewTreeObserverOnGlobalLayoutListenerC8824a, c0983r);
        this.f3093m = new C0212c<>(0, new a[16]);
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: a */
    public final void mo1648a() {
        m1681i(a.StartInput);
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: b */
    public final void mo1649b(C0952L c0952l, InterfaceC0942B interfaceC0942B, C25659Q c25659q, C9718s1 c9718s1, C6544d c6544d, C6544d c6544d2) {
        C0971f c0971f = this.f3092l;
        synchronized (c0971f.f3117c) {
            try {
                c0971f.f3124j = c0952l;
                c0971f.f3126l = interfaceC0942B;
                c0971f.f3125k = c25659q;
                c0971f.f3127m = c9718s1;
                c0971f.f3128n = c6544d;
                c0971f.f3129o = c6544d2;
                if (c0971f.f3119e || c0971f.f3118d) {
                    c0971f.m1685a();
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: c */
    public final void mo1650c() {
        this.f3084d = false;
        this.f3085e = c.f3096a;
        this.f3086f = d.f3097a;
        this.f3091k = null;
        m1681i(a.StopInput);
    }

    /* JADX WARN: Type inference failed for: r10v3, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [ai.k, java.lang.Object] */
    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: d */
    public final void mo1651d(C0952L c0952l, C0952L c0952l2) {
        boolean z10 = (C25664W.m31987c(this.f3087g.f3075b, c0952l2.f3075b) && C19981l.m26521c(this.f3087g.f3076c, c0952l2.f3076c)) ? false : true;
        this.f3087g = c0952l2;
        int size = this.f3089i.size();
        for (int i10 = 0; i10 < size; i10++) {
            InputConnectionC0946F inputConnectionC0946F = (InputConnectionC0946F) ((WeakReference) this.f3089i.get(i10)).get();
            if (inputConnectionC0946F != null) {
                inputConnectionC0946F.f3061d = c0952l2;
            }
        }
        C0971f c0971f = this.f3092l;
        synchronized (c0971f.f3117c) {
            c0971f.f3124j = null;
            c0971f.f3126l = null;
            c0971f.f3125k = null;
            c0971f.f3127m = C0969d.f3113a;
            c0971f.f3128n = null;
            c0971f.f3129o = null;
            Unit unit = Unit.f64582a;
        }
        if (C19981l.m26521c(c0952l, c0952l2)) {
            if (z10) {
                C0983r c0983r = this.f3082b;
                int iM31991g = C25664W.m31991g(c0952l2.f3075b);
                int iM31990f = C25664W.m31990f(c0952l2.f3075b);
                C25664W c25664w = this.f3087g.f3076c;
                int iM31991g2 = c25664w != null ? C25664W.m31991g(c25664w.f88247a) : -1;
                C25664W c25664w2 = this.f3087g.f3076c;
                c0983r.m1699a(iM31991g, iM31990f, iM31991g2, c25664w2 != null ? C25664W.m31990f(c25664w2.f88247a) : -1);
                return;
            }
            return;
        }
        if (c0952l != null && (!C19981l.m26521c(c0952l.f3074a.f88265b, c0952l2.f3074a.f88265b) || (C25664W.m31987c(c0952l.f3075b, c0952l2.f3075b) && !C19981l.m26521c(c0952l.f3076c, c0952l2.f3076c)))) {
            C0983r c0983r2 = this.f3082b;
            ((InputMethodManager) c0983r2.f3160b.getValue()).restartInput(c0983r2.f3159a);
            return;
        }
        int size2 = this.f3089i.size();
        for (int i11 = 0; i11 < size2; i11++) {
            InputConnectionC0946F inputConnectionC0946F2 = (InputConnectionC0946F) ((WeakReference) this.f3089i.get(i11)).get();
            if (inputConnectionC0946F2 != null) {
                C0952L c0952l3 = this.f3087g;
                C0983r c0983r3 = this.f3082b;
                if (inputConnectionC0946F2.f3065h) {
                    inputConnectionC0946F2.f3061d = c0952l3;
                    if (inputConnectionC0946F2.f3063f) {
                        ((InputMethodManager) c0983r3.f3160b.getValue()).updateExtractedText(c0983r3.f3159a, inputConnectionC0946F2.f3062e, C0984s.m1705g(c0952l3));
                    }
                    C25664W c25664w3 = c0952l3.f3076c;
                    int iM31991g3 = c25664w3 != null ? C25664W.m31991g(c25664w3.f88247a) : -1;
                    C25664W c25664w4 = c0952l3.f3076c;
                    int iM31990f2 = c25664w4 != null ? C25664W.m31990f(c25664w4.f88247a) : -1;
                    long j10 = c0952l3.f3075b;
                    c0983r3.m1699a(C25664W.m31991g(j10), C25664W.m31990f(j10), iM31991g3, iM31990f2);
                }
            }
        }
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: e */
    public final void mo1652e() {
        m1681i(a.HideKeyboard);
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: f */
    public final void mo1653f() {
        m1681i(a.ShowKeyboard);
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: g */
    public final void mo1654g(C0952L c0952l, C0982q c0982q, C9715r1 c9715r1, C0304a0 c0304a0) {
        this.f3084d = true;
        this.f3087g = c0952l;
        this.f3088h = c0982q;
        this.f3085e = c9715r1;
        this.f3086f = c0304a0;
        m1681i(a.StartInput);
    }

    @Override // p089E1.InterfaceC0945E
    @InterfaceC8527d
    /* JADX INFO: renamed from: h */
    public final void mo1655h(C6544d c6544d) {
        Rect rect;
        this.f3091k = new Rect(C22829a.m29134b(c6544d.f22021a), C22829a.m29134b(c6544d.f22022b), C22829a.m29134b(c6544d.f22023c), C22829a.m29134b(c6544d.f22024d));
        if (!this.f3089i.isEmpty() || (rect = this.f3091k) == null) {
            return;
        }
        this.f3081a.requestRectangleOnScreen(new Rect(rect));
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
    /* JADX INFO: renamed from: i */
    public final void m1681i(a aVar) {
        this.f3093m.m403e(aVar);
        if (this.f3094n == null) {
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
                    C0956P c0956p = this.f3080a;
                    c0956p.f3094n = null;
                    View view = c0956p.f3081a;
                    boolean zIsFocused = view.isFocused();
                    C0212c<C0956P.a> c0212c = c0956p.f3093m;
                    if (!zIsFocused && (viewFindFocus = view.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                        c0212c.m408o();
                        return;
                    }
                    C19964F c19964f = new C19964F();
                    C19964F c19964f2 = new C19964F();
                    C0956P.a[] aVarArr = c0212c.f732a;
                    int i10 = c0212c.f734c;
                    for (int i11 = 0; i11 < i10; i11++) {
                        C0956P.a aVar2 = aVarArr[i11];
                        int i12 = C0956P.b.f3095a[aVar2.ordinal()];
                        if (i12 == 1) {
                            ?? r11 = Boolean.TRUE;
                            c19964f.f64587a = r11;
                            c19964f2.f64587a = r11;
                        } else if (i12 == 2) {
                            ?? r12 = Boolean.FALSE;
                            c19964f.f64587a = r12;
                            c19964f2.f64587a = r12;
                        } else {
                            if (i12 != 3 && i12 != 4) {
                                throw new C8537n();
                            }
                            if (!C19981l.m26521c(c19964f.f64587a, Boolean.FALSE)) {
                                c19964f2.f64587a = Boolean.valueOf(aVar2 == C0956P.a.ShowKeyboard);
                            }
                        }
                    }
                    c0212c.m408o();
                    boolean zM26521c = C19981l.m26521c(c19964f.f64587a, Boolean.TRUE);
                    C0983r c0983r = c0956p.f3082b;
                    if (zM26521c) {
                        ((InputMethodManager) c0983r.f3160b.getValue()).restartInput(c0983r.f3159a);
                    }
                    Boolean bool = (Boolean) c19964f2.f64587a;
                    if (bool != null) {
                        if (bool.booleanValue()) {
                            c0983r.f3161c.f84733a.mo31051b();
                        } else {
                            c0983r.f3161c.f84733a.mo31050a();
                        }
                    }
                    if (C19981l.m26521c(c19964f.f64587a, Boolean.FALSE)) {
                        ((InputMethodManager) c0983r.f3160b.getValue()).restartInput(c0983r.f3159a);
                    }
                }
            };
            this.f3083c.execute(r10);
            this.f3094n = r10;
        }
    }
}
