package p418U;

import ai.C8541r;
import android.os.Trace;
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p048C4.C0558f;
import p170I.C2118i1;
import p170I.C2131n;
import p212K.C3009f1;
import p212K.EnumC2970O0;
import p234L0.C3408a;
import p234L0.C3428u;
import p253M0.AbstractC3574g;
import p292Nj.C4042B;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4139z;
import p292Nj.InterfaceC4052G;
import p293O.C4149D;
import p293O.InterfaceC4172O0;
import p293O.InterfaceC4208e1;
import p335Q.C4710l;
import p356R.C4907d;
import p377S.C5516B0;
import p457W.C7276A;
import p457W.C7279B0;
import p457W.C7318c;
import p457W.C7323e0;
import p457W.C7325f0;
import p457W.C7329h0;
import p457W.C7334k;
import p457W.InterfaceC7277A0;
import p786o1.C20956E;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.C25629v0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: U.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6509L implements InterfaceC4208e1 {

    /* JADX INFO: renamed from: x */
    public static final C3428u f21872x = C3408a.m5312q(new C4042B(2), new C4139z(1, 0));

    /* JADX INFO: renamed from: a */
    public final C6515a f21873a;

    /* JADX INFO: renamed from: b */
    public boolean f21874b;

    /* JADX INFO: renamed from: c */
    public C6540z f21875c;

    /* JADX INFO: renamed from: d */
    public boolean f21876d;

    /* JADX INFO: renamed from: e */
    public final C6503F f21877e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f21878f;

    /* JADX INFO: renamed from: g */
    public final C4710l f21879g;

    /* JADX INFO: renamed from: h */
    public float f21880h;

    /* JADX INFO: renamed from: i */
    public final C4149D f21881i;

    /* JADX INFO: renamed from: j */
    public final boolean f21882j;

    /* JADX INFO: renamed from: k */
    public C20956E f21883k;

    /* JADX INFO: renamed from: l */
    public final C6508K f21884l;

    /* JADX INFO: renamed from: m */
    public final C7318c f21885m;

    /* JADX INFO: renamed from: n */
    public final C7276A<C6498A> f21886n;

    /* JADX INFO: renamed from: o */
    public final C7334k f21887o;

    /* JADX INFO: renamed from: p */
    public final C7325f0 f21888p;

    /* JADX INFO: renamed from: q */
    public final C6507J f21889q;

    /* JADX INFO: renamed from: r */
    public final C7323e0 f21890r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC25623t0<Unit> f21891s;

    /* JADX INFO: renamed from: t */
    public final C25512C0 f21892t;

    /* JADX INFO: renamed from: u */
    public final C25512C0 f21893u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC25623t0<Unit> f21894v;

    /* JADX INFO: renamed from: w */
    public final C7329h0 f21895w;

    /* JADX INFO: renamed from: U.L$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1", m24904f = "LazyListState.kt", m24905l = {C13449BR.startMargin}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f21896a;

        /* JADX INFO: renamed from: U.L$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.LazyListState$requestScrollToItem$1$1", m24904f = "LazyListState.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
        public static final class C26038a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {
            public C26038a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C26038a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
                return ((C26038a) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Unit.f64582a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C6509L.this.new a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f21896a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C26038a c26038a = new C26038a(2, null);
                this.f21896a = 1;
                if (C6509L.this.mo4863a(EnumC2970O0.Default, c26038a, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: U.L$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.LazyListState", m24904f = "LazyListState.kt", m24905l = {C13449BR.widthPercent, 464}, m24906m = "scroll", m24907v = 1)
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public EnumC2970O0 f21898a;

        /* JADX INFO: renamed from: b */
        public InterfaceC21237p f21899b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f21900c;

        /* JADX INFO: renamed from: e */
        public int f21902e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f21900c = obj;
            this.f21902e |= Integer.MIN_VALUE;
            return C6509L.this.mo4863a(null, null, this);
        }
    }

    public C6509L() {
        C6515a c6515a = new C6515a();
        c6515a.f21914a = -1;
        c6515a.f21917d = -1;
        this(0, 0, c6515a);
    }

    /* JADX INFO: renamed from: f */
    public static Object m8755f(C6509L c6509l, int i10, Continuation continuation) {
        c6509l.getClass();
        Object objMo4863a = c6509l.mo4863a(EnumC2970O0.Default, new C6506I(c6509l, i10, null), continuation);
        return objMo4863a == EnumC18475a.COROUTINE_SUSPENDED ? objMo4863a : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r5.f21881i.mo4863a(r6, r7, r0) == r1) goto L23;
     */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo4863a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f21902e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f21902e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f21900c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f21902e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (this.f21878f.getValue() == C6512O.f21907a) {
                bVar.f21898a = enumC2970O0;
                bVar.f21899b = interfaceC21237p;
                bVar.f21902e = 1;
                if (this.f21885m.m9779e(bVar) != enumC18475a) {
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            interfaceC21237p = bVar.f21899b;
            enumC2970O0 = bVar.f21898a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        bVar.f21898a = null;
        bVar.f21899b = null;
        bVar.f21902e = 2;
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: b */
    public final boolean mo4864b() {
        return this.f21881i.mo4864b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: c */
    public final boolean mo4865c() {
        return ((Boolean) this.f21893u.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: d */
    public final boolean mo4866d() {
        return ((Boolean) this.f21892t.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: e */
    public final float mo4867e(float f10) {
        return this.f21881i.mo4867e(f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: g */
    public final void m8756g(C6540z c6540z, boolean z10, boolean z11) {
        ?? r10 = c6540z.f22008k;
        this.f21888p.f24818f = r10.size();
        C7329h0 c7329h0 = this.f21895w;
        C6503F c6503f = this.f21877e;
        int i10 = c6540z.f21999b;
        C6498A c6498a = c6540z.f21998a;
        if (!z10 && this.f21874b) {
            this.f21875c = c6540z;
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                if (((Number) c7329h0.f24830b.f6868b.getValue()).floatValue() != 0.0f && c6498a != null && c6498a.f21827a == c6503f.f21857a.mo31950p() && i10 == c6503f.f21858b.mo31950p()) {
                    C4059J0 c4059j0 = c7329h0.f24829a;
                    if (c4059j0 != null) {
                        c4059j0.mo6132a(null);
                    }
                    c7329h0.f24830b = new C2131n<>(C2118i1.f6833a, Float.valueOf(0.0f), null, 60);
                }
                Unit unit = Unit.f64582a;
                return;
            } finally {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            }
        }
        if (z10) {
            this.f21874b = true;
        }
        this.f21893u.setValue(Boolean.valueOf(((c6498a != null ? c6498a.f21827a : 0) == 0 && i10 == 0) ? false : true));
        this.f21892t.setValue(Boolean.valueOf(c6540z.f22000c));
        this.f21880h -= c6540z.f22001d;
        this.f21878f.setValue(c6540z);
        if (z11) {
            c6503f.getClass();
            if (!(((float) i10) >= 0.0f)) {
                C4907d.m7141c("scrollOffset should be non-negative");
            }
            c6503f.f21858b.mo31949f(i10);
        } else {
            C6498A c6498a2 = (C6498A) C10083v.m14448d0(r10);
            C6498A c6498a3 = (C6498A) C10083v.m14457m0(r10);
            Trace.setCounter("firstVisibleItem:index", c6498a2 != null ? c6498a2.f21827a : -1L);
            Trace.setCounter("lastVisibleItem:index", c6498a3 != null ? c6498a3.f21827a : -1L);
            c6503f.getClass();
            c6503f.f21860d = c6498a != null ? c6498a.f21837k : null;
            boolean z12 = c6503f.f21859c;
            int i11 = c6540z.f22011n;
            if (z12 || i11 > 0) {
                c6503f.f21859c = true;
                if (!(((float) i10) >= 0.0f)) {
                    C4907d.m7141c("scrollOffset should be non-negative");
                }
                c6503f.m8748a(c6498a != null ? c6498a.f21827a : 0, i10);
            }
            if (this.f21882j) {
                C6515a c6515a = this.f21873a;
                int i12 = c6515a.f21914a;
                boolean z13 = c6515a.f21916c;
                if (i12 != -1 && !c6540z.mo8799h().isEmpty() && i12 != C6515a.m8767a(c6540z, z13)) {
                    c6515a.f21914a = -1;
                    C7325f0.b bVar = c6515a.f21915b;
                    if (bVar != null) {
                        bVar.cancel();
                    }
                    c6515a.f21915b = null;
                }
                int i13 = c6515a.f21917d;
                if (i13 != -1 && c6515a.f21918e != 0.0f && i13 != i11 && !c6540z.mo8799h().isEmpty()) {
                    int iM8767a = C6515a.m8767a(c6540z, c6515a.f21918e < 0.0f);
                    if (iM8767a >= 0 && iM8767a < i11) {
                        c6515a.f21914a = iM8767a;
                        C6509L c6509l = this.f21889q.f21870a;
                        AbstractC3574g abstractC3574gM5511a2 = AbstractC3574g.a.m5511a();
                        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e2 = abstractC3574gM5511a2 != null ? abstractC3574gM5511a2.mo5485e() : null;
                        AbstractC3574g abstractC3574gM5512b2 = AbstractC3574g.a.m5512b(abstractC3574gM5511a2);
                        try {
                            C6540z c6540z2 = (C6540z) c6509l.f21878f.getValue();
                            AbstractC3574g.a.m5514d(abstractC3574gM5511a2, abstractC3574gM5512b2, interfaceC21233lMo5485e2);
                            c6515a.f21915b = c6509l.f21888p.m9783a(iM8767a, c6540z2.f22007j, c6509l.f21876d, new C3009f1(iM8767a, c6540z2));
                        } catch (Throwable th2) {
                            AbstractC3574g.a.m5514d(abstractC3574gM5511a2, abstractC3574gM5512b2, interfaceC21233lMo5485e2);
                            throw th2;
                        }
                    }
                }
                c6515a.f21917d = i11;
            }
        }
        if (z10) {
            c7329h0.m9784a(c6540z.f22003f, c6540z.f22006i, c6540z.f22005h);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m8757h() {
        return this.f21877e.f21857a.mo31950p();
    }

    /* JADX INFO: renamed from: i */
    public final int m8758i() {
        return this.f21877e.f21858b.mo31950p();
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC6537w m8759j() {
        return (InterfaceC6537w) this.f21878f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final void m8760k(int i10, int i11) {
        if (this.f21881i.mo4864b()) {
            C4101g.m6221c(((C6540z) this.f21878f.getValue()).f22005h, null, null, new a(null), 3);
        }
        m8761l(i10, i11, false);
    }

    /* JADX INFO: renamed from: l */
    public final void m8761l(int i10, int i11, boolean z10) {
        C6503F c6503f = this.f21877e;
        if (c6503f.f21857a.mo31950p() != i10 || c6503f.f21858b.mo31950p() != i11) {
            C7276A<C6498A> c7276a = this.f21886n;
            c7276a.m9732e();
            c7276a.f24663b = null;
            c7276a.f24664c = -1;
        }
        c6503f.m8748a(i10, i11);
        c6503f.f21860d = null;
        if (!z10) {
            C7279B0.m9740b(this.f21891s);
            return;
        }
        C20956E c20956e = this.f21883k;
        if (c20956e != null) {
            c20956e.mo27009f();
        }
    }

    public C6509L(int i10, int i11) {
        C6515a c6515a = new C6515a();
        c6515a.f21914a = -1;
        c6515a.f21917d = -1;
        this(i10, i11, c6515a);
    }

    public C6509L(final int i10, int i11, C6515a c6515a) {
        this.f21873a = c6515a;
        this.f21877e = new C6503F(i10, i11);
        this.f21878f = new C25512C0(C6512O.f21907a, C25629v0.f88111a);
        this.f21879g = new C4710l();
        this.f21881i = new C4149D(new C5516B0(this, 1));
        this.f21882j = true;
        this.f21884l = new C6508K(this);
        this.f21885m = new C7318c();
        this.f21886n = new C7276A<>();
        this.f21887o = new C7334k();
        this.f21888p = new C7325f0(null, new InterfaceC21233l() { // from class: U.H
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                InterfaceC7277A0 interfaceC7277A0 = (InterfaceC7277A0) obj;
                C6515a c6515a2 = this.f21864a.f21873a;
                AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, AbstractC3574g.a.m5512b(abstractC3574gM5511a), abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null);
                c6515a2.getClass();
                int iMo9738b = interfaceC7277A0.mo9738b() == -1 ? 2 : interfaceC7277A0.mo9738b();
                for (int i12 = 0; i12 < iMo9738b; i12++) {
                    interfaceC7277A0.mo9737a(i10 + i12);
                }
                return Unit.f64582a;
            }
        });
        this.f21889q = new C6507J(this);
        this.f21890r = new C7323e0();
        this.f21891s = C7279B0.m9739a();
        Boolean bool = Boolean.FALSE;
        this.f21892t = C0558f.m1093h(bool);
        this.f21893u = C0558f.m1093h(bool);
        this.f21894v = C7279B0.m9739a();
        this.f21895w = new C7329h0();
    }
}
