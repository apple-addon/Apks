package p437V;

import ai.C8541r;
import bi.C10075n;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p022B0.C0212c;
import p032Ba.C0299W;
import p048C4.C0558f;
import p212K.C3034o;
import p212K.EnumC2970O0;
import p234L0.C3408a;
import p234L0.C3427t;
import p234L0.C3428u;
import p253M0.AbstractC3574g;
import p293O.C4149D;
import p293O.InterfaceC4172O0;
import p293O.InterfaceC4208e1;
import p335Q.C4710l;
import p356R.C4907d;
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

/* JADX INFO: renamed from: V.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6924Z implements InterfaceC4208e1 {

    /* JADX INFO: renamed from: w */
    public static final C3428u f23375w = C3408a.m5312q(new C3034o(3), new C3427t(1));

    /* JADX INFO: renamed from: a */
    public final C6925a f23376a;

    /* JADX INFO: renamed from: b */
    public boolean f23377b;

    /* JADX INFO: renamed from: c */
    public C6907H f23378c;

    /* JADX INFO: renamed from: d */
    public final C6913N f23379d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f23380e;

    /* JADX INFO: renamed from: f */
    public final C4710l f23381f;

    /* JADX INFO: renamed from: g */
    public float f23382g;

    /* JADX INFO: renamed from: h */
    public final C4149D f23383h;

    /* JADX INFO: renamed from: i */
    public final boolean f23384i;

    /* JADX INFO: renamed from: j */
    public C20956E f23385j;

    /* JADX INFO: renamed from: k */
    public final C6922X f23386k;

    /* JADX INFO: renamed from: l */
    public final C7318c f23387l;

    /* JADX INFO: renamed from: m */
    public final C7276A<C6908I> f23388m;

    /* JADX INFO: renamed from: n */
    public final C7334k f23389n;

    /* JADX INFO: renamed from: o */
    public final C7325f0 f23390o;

    /* JADX INFO: renamed from: p */
    public final C6921W f23391p;

    /* JADX INFO: renamed from: q */
    public final C7323e0 f23392q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC25623t0<Unit> f23393r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC25623t0<Unit> f23394s;

    /* JADX INFO: renamed from: t */
    public final C25512C0 f23395t;

    /* JADX INFO: renamed from: u */
    public final C25512C0 f23396u;

    /* JADX INFO: renamed from: v */
    public final C7329h0 f23397v;

    /* JADX INFO: renamed from: V.Z$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.grid.LazyGridState", m24904f = "LazyGridState.kt", m24905l = {496, 498}, m24906m = "scroll", m24907v = 1)
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public EnumC2970O0 f23398a;

        /* JADX INFO: renamed from: b */
        public InterfaceC21237p f23399b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f23400c;

        /* JADX INFO: renamed from: e */
        public int f23402e;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f23400c = obj;
            this.f23402e |= Integer.MIN_VALUE;
            return C6924Z.this.mo4863a(null, null, this);
        }
    }

    public C6924Z() {
        this(0, 0, new C6925a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        if (r5.f23383h.mo4863a(r6, r7, r0) == r1) goto L23;
     */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo4863a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f23402e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f23402e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.f23400c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f23402e;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            if (this.f23380e.getValue() == C6930c0.f23413a) {
                aVar.f23398a = enumC2970O0;
                aVar.f23399b = interfaceC21237p;
                aVar.f23402e = 1;
                if (this.f23387l.m9779e(aVar) != enumC18475a) {
                }
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            interfaceC21237p = aVar.f23399b;
            enumC2970O0 = aVar.f23398a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
        aVar.f23398a = null;
        aVar.f23399b = null;
        aVar.f23402e = 2;
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: b */
    public final boolean mo4864b() {
        return this.f23383h.mo4864b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: c */
    public final boolean mo4865c() {
        return ((Boolean) this.f23396u.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: d */
    public final boolean mo4866d() {
        return ((Boolean) this.f23395t.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: e */
    public final float mo4867e(float f10) {
        return this.f23383h.mo4867e(f10);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: f */
    public final void m9315f(C6907H c6907h, boolean z10, boolean z11) {
        C6908I c6908i;
        C6908I c6908i2;
        this.f23390o.f24818f = c6907h.f23294m.size();
        if (!z10 && this.f23377b) {
            this.f23378c = c6907h;
            return;
        }
        if (z10) {
            this.f23377b = true;
        }
        this.f23382g -= c6907h.f23285d;
        this.f23380e.setValue(c6907h);
        C6909J c6909j = c6907h.f23282a;
        int i10 = c6909j != null ? c6909j.f23325a : 0;
        int i11 = c6907h.f23283b;
        this.f23396u.setValue(Boolean.valueOf((i10 == 0 && i11 == 0) ? false : true));
        this.f23395t.setValue(Boolean.valueOf(c6907h.f23284c));
        C6913N c6913n = this.f23379d;
        if (z11) {
            c6913n.getClass();
            if (i11 < 0.0f) {
                C4907d.m7141c("scrollOffset should be non-negative");
            }
            c6913n.f23339b.mo31949f(i11);
        } else {
            c6913n.getClass();
            c6913n.f23341d = (c6909j == null || (c6908i2 = (C6908I) C10075n.m14359S(c6909j.f23326b)) == null) ? null : c6908i2.f23302b;
            boolean z12 = c6913n.f23340c;
            int i12 = c6907h.f23297p;
            if (z12 || i12 > 0) {
                c6913n.f23340c = true;
                if (i11 < 0.0f) {
                    C4907d.m7141c("scrollOffset should be non-negative (" + i11 + ')');
                }
                c6913n.m9304a((c6909j == null || (c6908i = (C6908I) C10075n.m14359S(c6909j.f23326b)) == null) ? 0 : c6908i.f23301a, i11);
            }
            if (this.f23384i) {
                C6925a c6925a = this.f23376a;
                int i13 = c6925a.f23403a;
                boolean z13 = c6925a.f23405c;
                C0212c<C7325f0.b> c0212c = c6925a.f23404b;
                if (i13 != -1 && !c6907h.mo9285h().isEmpty() && i13 != C6925a.m9321b(c6907h, z13)) {
                    c6925a.f23403a = -1;
                    C7325f0.b[] bVarArr = c0212c.f732a;
                    int i14 = c0212c.f734c;
                    for (int i15 = 0; i15 < i14; i15++) {
                        bVarArr[i15].cancel();
                    }
                    c0212c.m408o();
                }
                int i16 = c6925a.f23406d;
                if (i16 != -1 && c6925a.f23407e != 0.0f && i16 != i12 && !c6907h.mo9285h().isEmpty()) {
                    int iM9321b = C6925a.m9321b(c6907h, c6925a.f23407e < 0.0f);
                    int iM9320a = C6925a.m9320a(c6907h, c6925a.f23407e < 0.0f);
                    if (iM9320a >= 0 && iM9320a < i12 && iM9321b != c6925a.f23403a && iM9321b >= 0) {
                        c6925a.f23403a = iM9321b;
                        c0212c.m408o();
                        c0212c.m405g(c0212c.f734c, this.f23391p.m9314a(iM9321b));
                    }
                }
                c6925a.f23406d = i12;
            }
        }
        if (z10) {
            this.f23397v.m9784a(c6907h.f23287f, c6907h.f23290i, c6907h.f23289h);
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m9316g() {
        return this.f23379d.f23338a.mo31950p();
    }

    /* JADX INFO: renamed from: h */
    public final int m9317h() {
        return this.f23379d.f23339b.mo31950p();
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC6904E m9318i() {
        return (InterfaceC6904E) this.f23380e.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final void m9319j(int i10, int i11, boolean z10) {
        C6913N c6913n = this.f23379d;
        if (c6913n.f23338a.mo31950p() != i10 || c6913n.f23339b.mo31950p() != i11) {
            C7276A<C6908I> c7276a = this.f23388m;
            c7276a.m9732e();
            c7276a.f24663b = null;
            c7276a.f24664c = -1;
        }
        c6913n.m9304a(i10, i11);
        c6913n.f23341d = null;
        if (!z10) {
            C7279B0.m9740b(this.f23394s);
            return;
        }
        C20956E c20956e = this.f23385j;
        if (c20956e != null) {
            c20956e.mo27009f();
        }
    }

    public C6924Z(int i10, int i11) {
        this(i10, i11, new C6925a());
    }

    public C6924Z(final int i10, int i11, C6925a c6925a) {
        this.f23376a = c6925a;
        this.f23379d = new C6913N(i10, i11);
        this.f23380e = new C25512C0(C6930c0.f23413a, C25629v0.f88111a);
        this.f23381f = new C4710l();
        this.f23383h = new C4149D(new C0299W(this, 3));
        this.f23384i = true;
        this.f23386k = new C6922X(this);
        this.f23387l = new C7318c();
        this.f23388m = new C7276A<>();
        this.f23389n = new C7334k();
        this.f23390o = new C7325f0(null, new InterfaceC21233l() { // from class: V.T
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                InterfaceC7277A0 interfaceC7277A0 = (InterfaceC7277A0) obj;
                C6925a c6925a2 = this.f23362a.f23376a;
                AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, AbstractC3574g.a.m5512b(abstractC3574gM5511a), abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null);
                c6925a2.getClass();
                int iMo9738b = interfaceC7277A0.mo9738b() == -1 ? 2 : interfaceC7277A0.mo9738b();
                for (int i12 = 0; i12 < iMo9738b; i12++) {
                    interfaceC7277A0.mo9737a(i10 + i12);
                }
                return Unit.f64582a;
            }
        });
        this.f23391p = new C6921W(this);
        this.f23392q = new C7323e0();
        this.f23393r = C7279B0.m9739a();
        this.f23394s = C7279B0.m9739a();
        Boolean bool = Boolean.FALSE;
        this.f23395t = C0558f.m1093h(bool);
        this.f23396u = C0558f.m1093h(bool);
        this.f23397v = new C7329h0();
    }
}
