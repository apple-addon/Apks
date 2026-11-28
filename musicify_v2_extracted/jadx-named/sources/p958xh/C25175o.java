package p958xh;

import ai.C8541r;
import bi.C10086y;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p170I.InterfaceC2125l;
import p212K.C2974Q0;
import p212K.C2975R0;
import p212K.EnumC2970O0;
import p292Nj.C4054H;
import p293O.AbstractC4180T;
import p293O.C4201c0;
import p293O.InterfaceC4188X;
import p293O.InterfaceC4207e0;
import p537Zj.C8348c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25538M;
import p984z0.C25641z0;

/* JADX INFO: renamed from: xh.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25175o<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<Float, Float> f85924a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<Float> f85925b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2125l<Float> f85926c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<T, Boolean> f85927d;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f85930g;

    /* JADX INFO: renamed from: k */
    public final C25641z0 f85934k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f85935l;

    /* JADX INFO: renamed from: m */
    public final C25512C0 f85936m;

    /* JADX INFO: renamed from: n */
    public final a f85937n;

    /* JADX INFO: renamed from: e */
    public final C2974Q0 f85928e = new C2974Q0();

    /* JADX INFO: renamed from: f */
    public final c f85929f = new c(this);

    /* JADX INFO: renamed from: h */
    public final C25538M f85931h = C0558f.m1091f(new e(this));

    /* JADX INFO: renamed from: i */
    public final C25538M f85932i = C0558f.m1091f(new b(this));

    /* JADX INFO: renamed from: j */
    public final C25641z0 f85933j = new C25641z0(Float.NaN);

    /* JADX INFO: renamed from: xh.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25162b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25175o<T> f85938a;

        public a(C25175o<T> c25175o) {
            this.f85938a = c25175o;
        }

        @Override // p958xh.InterfaceC25162b
        /* JADX INFO: renamed from: a */
        public final void mo31296a(float f10, float f11) {
            C25175o<T> c25175o = this.f85938a;
            c25175o.f85933j.mo31896o(f10);
            c25175o.f85934k.mo31896o(f11);
        }
    }

    /* JADX INFO: renamed from: xh.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25175o<T> f85939a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C25175o<T> c25175o) {
            super(0);
            this.f85939a = c25175o;
        }

        @Override // p803oi.InterfaceC21222a
        public final T invoke() {
            C25175o<T> c25175o = this.f85939a;
            T value = c25175o.f85935l.getValue();
            if (value != null) {
                return value;
            }
            float fMo31756a = c25175o.f85933j.mo31756a();
            boolean zIsNaN = Float.isNaN(fMo31756a);
            C25512C0 c25512c0 = c25175o.f85930g;
            if (zIsNaN) {
                return c25512c0.getValue();
            }
            T value2 = c25512c0.getValue();
            InterfaceC25158Y<T> interfaceC25158YM31301e = c25175o.m31301e();
            float fMo31292c = interfaceC25158YM31301e.mo31292c(value2);
            if (fMo31292c != fMo31756a && !Float.isNaN(fMo31292c)) {
                T tMo31290a = interfaceC25158YM31301e.mo31290a(fMo31756a, fMo31756a - fMo31292c > 0.0f);
                if (tMo31290a != null) {
                    return tMo31290a;
                }
            }
            return value2;
        }
    }

    /* JADX INFO: renamed from: xh.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC4207e0 {

        /* JADX INFO: renamed from: a */
        public final a f85940a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C25175o<T> f85941b;

        /* JADX INFO: renamed from: xh.o$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC4188X {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C25175o<T> f85942a;

            public a(C25175o<T> c25175o) {
                this.f85942a = c25175o;
            }

            @Override // p293O.InterfaceC4188X
            /* JADX INFO: renamed from: a */
            public final void mo6358a(float f10) {
                C25175o<T> c25175o = this.f85942a;
                c25175o.f85937n.mo31296a(c25175o.m31302f(f10), 0.0f);
            }
        }

        public c(C25175o<T> c25175o) {
            this.f85941b = c25175o;
            this.f85940a = new a(c25175o);
        }

        @Override // p293O.InterfaceC4207e0
        /* JADX INFO: renamed from: a */
        public final Object mo6371a(EnumC2970O0 enumC2970O0, C4201c0 c4201c0, AbstractC4180T.b bVar) {
            Object objM31297a = this.f85941b.m31297a(enumC2970O0, new C25176p(this, c4201c0, null), bVar);
            return objM31297a == EnumC18475a.COROUTINE_SUSPENDED ? objM31297a : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: xh.o$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<Float> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25175o<T> f85943a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C25175o<T> c25175o) {
            super(0);
            this.f85943a = c25175o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21222a
        public final Float invoke() {
            C25175o<T> c25175o = this.f85943a;
            float fMo31292c = c25175o.m31301e().mo31292c(c25175o.f85930g.getValue());
            float fMo31292c2 = c25175o.m31301e().mo31292c(c25175o.f85932i.getValue()) - fMo31292c;
            float fAbs = Math.abs(fMo31292c2);
            float f10 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fM31303g = (c25175o.m31303g() - fMo31292c) / fMo31292c2;
                if (fM31303g < 1.0E-6f) {
                    f10 = 0.0f;
                } else if (fM31303g <= 0.999999f) {
                    f10 = fM31303g;
                }
            }
            return Float.valueOf(f10);
        }
    }

    /* JADX INFO: renamed from: xh.o$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25175o<T> f85944a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C25175o<T> c25175o) {
            super(0);
            this.f85944a = c25175o;
        }

        @Override // p803oi.InterfaceC21222a
        public final T invoke() {
            C25175o<T> c25175o = this.f85944a;
            T value = c25175o.f85935l.getValue();
            if (value != null) {
                return value;
            }
            float fMo31756a = c25175o.f85933j.mo31756a();
            boolean zIsNaN = Float.isNaN(fMo31756a);
            C25512C0 c25512c0 = c25175o.f85930g;
            return !zIsNaN ? (T) c25175o.m31299c(fMo31756a, 0.0f, c25512c0.getValue()) : c25512c0.getValue();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C25175o(T t9, InterfaceC21233l<? super Float, Float> interfaceC21233l, InterfaceC21222a<Float> interfaceC21222a, InterfaceC2125l<Float> interfaceC2125l, InterfaceC21233l<? super T, Boolean> interfaceC21233l2) {
        this.f85924a = interfaceC21233l;
        this.f85925b = interfaceC21222a;
        this.f85926c = interfaceC2125l;
        this.f85927d = interfaceC21233l2;
        this.f85930g = C0558f.m1093h(t9);
        C0558f.m1092g(new d(this), C25525G1.f87792a);
        this.f85934k = new C25641z0(0.0f);
        this.f85935l = C0558f.m1093h(null);
        this.f85936m = C0558f.m1093h(new C25161a0(C10086y.f36820a));
        this.f85937n = new a(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m31297a(EnumC2970O0 enumC2970O0, C25176p c25176p, AbstractC18775c abstractC18775c) {
        C25171k c25171k;
        if (abstractC18775c instanceof C25171k) {
            c25171k = (C25171k) abstractC18775c;
            int i10 = c25171k.f85902d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25171k.f85902d = i10 - Integer.MIN_VALUE;
            } else {
                c25171k = new C25171k(this, abstractC18775c);
            }
        } else {
            c25171k = new C25171k(this, abstractC18775c);
        }
        Object obj = c25171k.f85900b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25171k.f85902d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C2974Q0 c2974q0 = this.f85928e;
                C25172l c25172l = new C25172l(null, c25176p, this);
                c25171k.f85899a = this;
                c25171k.f85902d = 1;
                c2974q0.getClass();
                if (C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, c25172l, null), c25171k) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c25171k.f85899a;
                C8541r.m11034b(obj);
            }
            InterfaceC25158Y<T> interfaceC25158YM31301e = this.m31301e();
            C25641z0 c25641z0 = this.f85933j;
            T tMo31291b = interfaceC25158YM31301e.mo31291b(c25641z0.mo31756a());
            if (tMo31291b != null && Math.abs(c25641z0.mo31756a() - this.m31301e().mo31292c(tMo31291b)) <= 0.5f && this.f85927d.invoke(tMo31291b).booleanValue()) {
                this.m31304h(tMo31291b);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            InterfaceC25158Y<T> interfaceC25158YM31301e2 = this.m31301e();
            C25641z0 c25641z1 = this.f85933j;
            T tMo31291b2 = interfaceC25158YM31301e2.mo31291b(c25641z1.mo31756a());
            if (tMo31291b2 != null && Math.abs(c25641z1.mo31756a() - this.m31301e().mo31292c(tMo31291b2)) <= 0.5f && this.f85927d.invoke(tMo31291b2).booleanValue()) {
                this.m31304h(tMo31291b2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Object m31298b(Object obj, EnumC2970O0 enumC2970O0, C25166f c25166f, AbstractC18775c abstractC18775c) {
        C25173m c25173m;
        if (abstractC18775c instanceof C25173m) {
            c25173m = (C25173m) abstractC18775c;
            int i10 = c25173m.f85914d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25173m.f85914d = i10 - Integer.MIN_VALUE;
            } else {
                c25173m = new C25173m(this, abstractC18775c);
            }
        } else {
            c25173m = new C25173m(this, abstractC18775c);
        }
        Object obj2 = c25173m.f85912b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25173m.f85914d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj2);
                if (m31301e().mo31295f(obj)) {
                    C2974Q0 c2974q0 = this.f85928e;
                    C25174n c25174n = new C25174n(this, obj, c25166f, null);
                    c25173m.f85911a = this;
                    c25173m.f85914d = 1;
                    c2974q0.getClass();
                    if (C4054H.m6146e(new C2975R0(enumC2970O0, c2974q0, c25174n, null), c25173m) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    m31304h(obj);
                }
                return Unit.f64582a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c25173m.f85911a;
            C8541r.m11034b(obj2);
            this.f85935l.setValue(null);
            InterfaceC25158Y<T> interfaceC25158YM31301e = this.m31301e();
            C25641z0 c25641z0 = this.f85933j;
            T tMo31291b = interfaceC25158YM31301e.mo31291b(c25641z0.mo31756a());
            if (tMo31291b != null && Math.abs(c25641z0.mo31756a() - this.m31301e().mo31292c(tMo31291b)) <= 0.5f && this.f85927d.invoke(tMo31291b).booleanValue()) {
                this.m31304h(tMo31291b);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            this.f85935l.setValue(null);
            InterfaceC25158Y<T> interfaceC25158YM31301e2 = this.m31301e();
            C25641z0 c25641z1 = this.f85933j;
            T tMo31291b2 = interfaceC25158YM31301e2.mo31291b(c25641z1.mo31756a());
            if (tMo31291b2 != null && Math.abs(c25641z1.mo31756a() - this.m31301e().mo31292c(tMo31291b2)) <= 0.5f && this.f85927d.invoke(tMo31291b2).booleanValue()) {
                this.m31304h(tMo31291b2);
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final Object m31299c(float f10, float f11, Object obj) {
        InterfaceC25158Y<T> interfaceC25158YM31301e = m31301e();
        float fMo31292c = interfaceC25158YM31301e.mo31292c(obj);
        float fFloatValue = this.f85925b.invoke().floatValue();
        if (fMo31292c != f10 && !Float.isNaN(fMo31292c)) {
            if (Math.abs(f11) >= Math.abs(fFloatValue)) {
                T tMo31290a = interfaceC25158YM31301e.mo31290a(f10, f10 - fMo31292c > 0.0f);
                C19981l.m26522d(tMo31290a);
                return tMo31290a;
            }
            T tMo31290a2 = interfaceC25158YM31301e.mo31290a(f10, f10 - fMo31292c > 0.0f);
            C19981l.m26522d(tMo31290a2);
            if (Math.abs(fMo31292c - f10) > Math.abs(this.f85924a.invoke(Float.valueOf(Math.abs(fMo31292c - interfaceC25158YM31301e.mo31292c(tMo31290a2)))).floatValue())) {
                return tMo31290a2;
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public final float m31300d(float f10) {
        float fM31302f = m31302f(f10);
        C25641z0 c25641z0 = this.f85933j;
        float fMo31756a = Float.isNaN(c25641z0.mo31756a()) ? 0.0f : c25641z0.mo31756a();
        c25641z0.mo31896o(fM31302f);
        return fM31302f - fMo31756a;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC25158Y<T> m31301e() {
        return (InterfaceC25158Y) this.f85936m.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final float m31302f(float f10) {
        C25641z0 c25641z0 = this.f85933j;
        return C23539j.m29859g((Float.isNaN(c25641z0.mo31756a()) ? 0.0f : c25641z0.mo31756a()) + f10, m31301e().mo31293d(), m31301e().mo31294e());
    }

    /* JADX INFO: renamed from: g */
    public final float m31303g() {
        C25641z0 c25641z0 = this.f85933j;
        if (Float.isNaN(c25641z0.mo31756a())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return c25641z0.mo31756a();
    }

    /* JADX INFO: renamed from: h */
    public final void m31304h(T t9) {
        this.f85930g.setValue(t9);
    }

    /* JADX INFO: renamed from: i */
    public final Object m31305i(float f10, AbstractC18781i abstractC18781i) {
        T value = this.f85930g.getValue();
        Object objM31299c = m31299c(m31303g(), f10, value);
        if (this.f85927d.invoke((T) objM31299c).booleanValue()) {
            Object objM21475c = C17167h0.m21475c(this, objM31299c, f10, abstractC18781i);
            return objM21475c == EnumC18475a.COROUTINE_SUSPENDED ? objM21475c : Unit.f64582a;
        }
        Object objM21475c2 = C17167h0.m21475c(this, value, f10, abstractC18781i);
        return objM21475c2 == EnumC18475a.COROUTINE_SUSPENDED ? objM21475c2 : Unit.f64582a;
    }

    /* JADX INFO: renamed from: j */
    public final void m31306j(InterfaceC25158Y<T> newAnchors, T t9) {
        C19981l.m26525g(newAnchors, "newAnchors");
        if (C19981l.m26521c(m31301e(), newAnchors)) {
            return;
        }
        this.f85936m.setValue(newAnchors);
        C2974Q0 c2974q0 = this.f85928e;
        C8348c c8348c = c2974q0.f9633b;
        C8348c c8348c2 = c2974q0.f9633b;
        boolean zM10876f = c8348c.m10876f();
        C25512C0 c25512c0 = this.f85935l;
        if (zM10876f) {
            try {
                a aVar = this.f85937n;
                float fMo31292c = m31301e().mo31292c(t9);
                if (!Float.isNaN(fMo31292c)) {
                    aVar.mo31296a(fMo31292c, 0.0f);
                    c25512c0.setValue(null);
                }
                m31304h(t9);
                c8348c2.mo10874b(null);
            } catch (Throwable th2) {
                c8348c2.mo10874b(null);
                throw th2;
            }
        }
        if (zM10876f) {
            return;
        }
        c25512c0.setValue(t9);
    }
}
