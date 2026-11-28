package p477X;

import ai.C8541r;
import bi.C10083v;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p032Ba.C0288K;
import p047C3.C0514b;
import p048C4.C0558f;
import p135G5.C1549e;
import p135G5.C1550f;
import p170I.C2126l0;
import p170I.InterfaceC2125l;
import p212K.EnumC2970O0;
import p253M0.AbstractC3574g;
import p293O.C4149D;
import p293O.EnumC4150D0;
import p293O.InterfaceC4172O0;
import p293O.InterfaceC4208e1;
import p295O1.C4288b;
import p295O1.InterfaceC4289c;
import p335Q.C4710l;
import p356R.C4907d;
import p361R4.C5013j;
import p419U0.C6543c;
import p449Vb.C7086A0;
import p457W.C7279B0;
import p457W.C7318c;
import p457W.C7323e0;
import p457W.C7325f0;
import p457W.C7334k;
import p757m1.InterfaceC20463C0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25538M;
import p984z0.C25629v0;
import p984z0.C25641z0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: X.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7532U implements InterfaceC4208e1 {

    /* JADX INFO: renamed from: A */
    public final C7530S f25561A;

    /* JADX INFO: renamed from: B */
    public long f25562B;

    /* JADX INFO: renamed from: C */
    public final C7323e0 f25563C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC25623t0<Unit> f25564D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC25623t0<Unit> f25565E;

    /* JADX INFO: renamed from: F */
    public final C25512C0 f25566F;

    /* JADX INFO: renamed from: G */
    public final C25512C0 f25567G;

    /* JADX INFO: renamed from: H */
    public final C25512C0 f25568H;

    /* JADX INFO: renamed from: I */
    public final C25512C0 f25569I;

    /* JADX INFO: renamed from: a */
    public boolean f25570a;

    /* JADX INFO: renamed from: b */
    public C7522J f25571b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f25572c;

    /* JADX INFO: renamed from: d */
    public final C7525M f25573d;

    /* JADX INFO: renamed from: e */
    public int f25574e;

    /* JADX INFO: renamed from: f */
    public int f25575f;

    /* JADX INFO: renamed from: g */
    public long f25576g;

    /* JADX INFO: renamed from: h */
    public long f25577h;

    /* JADX INFO: renamed from: i */
    public float f25578i;

    /* JADX INFO: renamed from: j */
    public float f25579j;

    /* JADX INFO: renamed from: k */
    public final C4149D f25580k;

    /* JADX INFO: renamed from: l */
    public final boolean f25581l;

    /* JADX INFO: renamed from: m */
    public int f25582m;

    /* JADX INFO: renamed from: n */
    public C7325f0.b f25583n;

    /* JADX INFO: renamed from: o */
    public boolean f25584o;

    /* JADX INFO: renamed from: p */
    public final C25512C0 f25585p;

    /* JADX INFO: renamed from: q */
    public InterfaceC4289c f25586q;

    /* JADX INFO: renamed from: r */
    public final C4710l f25587r;

    /* JADX INFO: renamed from: s */
    public final C25506A0 f25588s;

    /* JADX INFO: renamed from: t */
    public final C25506A0 f25589t;

    /* JADX INFO: renamed from: u */
    public final C25538M f25590u;

    /* JADX INFO: renamed from: v */
    public final C7325f0 f25591v;

    /* JADX INFO: renamed from: w */
    public final C7554q f25592w;

    /* JADX INFO: renamed from: x */
    public final C7334k f25593x;

    /* JADX INFO: renamed from: y */
    public final C7318c f25594y;

    /* JADX INFO: renamed from: z */
    public final C25512C0 f25595z;

    /* JADX INFO: renamed from: X.U$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerState", m24904f = "PagerState.kt", m24905l = {691, 696}, m24906m = "scroll$suspendImpl", m24907v = 1)
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public AbstractC7532U f25596a;

        /* JADX INFO: renamed from: b */
        public EnumC2970O0 f25597b;

        /* JADX INFO: renamed from: c */
        public InterfaceC21237p f25598c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f25599d;

        /* JADX INFO: renamed from: f */
        public int f25601f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f25599d = obj;
            this.f25601f |= Integer.MIN_VALUE;
            return AbstractC7532U.m9978u(AbstractC7532U.this, null, null, this);
        }
    }

    public AbstractC7532U(int i10, float f10) {
        double d10 = f10;
        if (-0.5d > d10 || d10 > 0.5d) {
            C4907d.m7139a("currentPageOffsetFraction " + f10 + " is not within the range -0.5 to 0.5");
        }
        this.f25572c = C0558f.m1093h(new C6543c(0L));
        this.f25573d = new C7525M(i10, f10, this);
        this.f25574e = i10;
        this.f25576g = Long.MAX_VALUE;
        this.f25580k = new C4149D(new C7086A0(this, 1));
        this.f25581l = true;
        this.f25582m = -1;
        this.f25585p = new C25512C0(C7535X.f25609c, C25629v0.f88111a);
        this.f25586q = C7535X.f25608b;
        this.f25587r = new C4710l();
        this.f25588s = new C25506A0(-1);
        this.f25589t = new C25506A0(i10);
        C25525G1 c25525g1 = C25525G1.f87792a;
        this.f25590u = C0558f.m1092g(new C1549e(this, 3), c25525g1);
        C0558f.m1092g(new C1550f(this, 4), c25525g1);
        this.f25591v = new C7325f0(null, new C5013j(this, 3));
        C0514b c0514b = new C0514b(this);
        new C0288K(this, 1);
        this.f25592w = new C7554q(c0514b);
        this.f25593x = new C7334k();
        this.f25594y = new C7318c();
        this.f25595z = C0558f.m1093h(null);
        this.f25561A = new C7530S(this);
        this.f25562B = C4288b.m6460b(0, 0, 15);
        this.f25563C = new C7323e0();
        this.f25564D = C7279B0.m9739a();
        this.f25565E = C7279B0.m9739a();
        Boolean bool = Boolean.FALSE;
        this.f25566F = C0558f.m1093h(bool);
        this.f25567G = C0558f.m1093h(bool);
        this.f25568H = C0558f.m1093h(bool);
        this.f25569I = C0558f.m1093h(bool);
    }

    /* JADX INFO: renamed from: j */
    public static int m9977j(boolean z10, C7522J c7522j) {
        int i10 = c7522j.f25523h;
        if (!z10) {
            return (((InterfaceC7550m) C10083v.m14446b0(c7522j.mo9971i())).getIndex() - i10) - 1;
        }
        int i11 = i10 + 1;
        return i11 < 0 ? Log.LOG_LEVEL_OFF : ((InterfaceC7550m) C10083v.m14456l0(c7522j.mo9971i())).getIndex() + i11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r5.f25580k.mo4863a(r6, r7, r0) == r1) goto L24;
     */
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m9978u(AbstractC7532U abstractC7532U, EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f25601f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f25601f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = abstractC7532U.new a(continuation);
            }
        } else {
            aVar = abstractC7532U.new a(continuation);
        }
        Object obj = aVar.f25599d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f25601f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            aVar.f25596a = abstractC7532U;
            aVar.f25597b = enumC2970O0;
            aVar.f25598c = interfaceC21237p;
            aVar.f25601f = 1;
            if (abstractC7532U.m9981i(aVar) != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            interfaceC21237p = aVar.f25598c;
            enumC2970O0 = aVar.f25597b;
            abstractC7532U = aVar.f25596a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC7532U = aVar.f25596a;
            C8541r.m11034b(obj);
        }
        abstractC7532U.f25588s.mo31949f(-1);
        return Unit.f64582a;
        if (!abstractC7532U.f25580k.mo4864b()) {
            abstractC7532U.f25589t.mo31949f(abstractC7532U.m9983l());
        }
        aVar.f25596a = abstractC7532U;
        aVar.f25597b = null;
        aVar.f25598c = null;
        aVar.f25601f = 2;
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: a */
    public final Object mo4863a(EnumC2970O0 enumC2970O0, InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        return m9978u(this, enumC2970O0, interfaceC21237p, continuation);
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: b */
    public final boolean mo4864b() {
        return this.f25580k.mo4864b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: c */
    public final boolean mo4865c() {
        return ((Boolean) this.f25567G.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: d */
    public final boolean mo4866d() {
        return ((Boolean) this.f25566F.getValue()).booleanValue();
    }

    @Override // p293O.InterfaceC4208e1
    /* JADX INFO: renamed from: e */
    public final float mo4867e(float f10) {
        return this.f25580k.mo4867e(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (mo4863a(p212K.EnumC2970O0.Default, r5, r0) == r1) goto L37;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m9979f(int i10, C2126l0 c2126l0, AbstractC18775c abstractC18775c) {
        C7528P c7528p;
        InterfaceC2125l interfaceC2125l;
        if (abstractC18775c instanceof C7528P) {
            c7528p = (C7528P) abstractC18775c;
            int i11 = c7528p.f25551e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c7528p.f25551e = i11 - Integer.MIN_VALUE;
            } else {
                c7528p = new C7528P(this, abstractC18775c);
            }
        } else {
            c7528p = new C7528P(this, abstractC18775c);
        }
        Object obj = c7528p.f25549c;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c7528p.f25551e;
        if (i12 != 0) {
            if (i12 == 1) {
                i10 = c7528p.f25547a;
                InterfaceC2125l interfaceC2125l2 = c7528p.f25548b;
                C8541r.m11034b(obj);
                interfaceC2125l = interfaceC2125l2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        if ((i10 == m9983l() && m9984m() == 0.0f) || mo9986o() == 0) {
            return Unit.f64582a;
        }
        c7528p.f25548b = c2126l0;
        c7528p.f25547a = i10;
        c7528p.f25551e = 1;
        interfaceC2125l = c2126l0;
        if (m9981i(c7528p) != obj2) {
        }
        return obj2;
        InterfaceC2125l interfaceC2125l3 = interfaceC2125l;
        double d10 = 0.0f;
        if (-0.5d > d10 || d10 > 0.5d) {
            C4907d.m7139a("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5");
        }
        InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> c7529q = new C7529Q(this, m9982k(i10), 0.0f * m9988q(), interfaceC2125l3, null);
        c7528p.f25548b = null;
        c7528p.f25551e = 2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x011e A[Catch: all -> 0x012c, TryCatch #0 {all -> 0x012c, blocks: (B:53:0x00bb, B:57:0x00ca, B:60:0x00d3, B:63:0x00e0, B:65:0x00ee, B:73:0x0124, B:71:0x011e, B:68:0x0106), top: B:89:0x00bb }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: h */
    public final void m9980h(C7522J c7522j, boolean z10, boolean z11) {
        ?? r10 = c7522j.f25516a;
        this.f25591v.f24818f = r10.size();
        if (!z10 && this.f25570a) {
            this.f25571b = c7522j;
            return;
        }
        boolean z12 = true;
        if (z10) {
            this.f25570a = true;
        }
        C7525M c7525m = this.f25573d;
        float f10 = c7522j.f25526k;
        if (z11) {
            c7525m.f25540c.mo31896o(f10);
        } else {
            c7525m.getClass();
            C7549l c7549l = c7522j.f25525j;
            c7525m.f25542e = c7549l != null ? c7549l.f25659d : null;
            if (c7525m.f25541d || !((Collection) r10).isEmpty()) {
                c7525m.f25541d = true;
                int i10 = c7549l != null ? c7549l.f25656a : 0;
                c7525m.f25539b.mo31949f(i10);
                c7525m.f25543f.m9776d(i10);
                c7525m.f25540c.mo31896o(f10);
            }
            if (this.f25582m != -1 && !c7522j.mo9971i().isEmpty()) {
                if (this.f25582m != m9977j(this.f25584o, c7522j)) {
                    this.f25582m = -1;
                    C7325f0.b bVar = this.f25583n;
                    if (bVar != null) {
                        bVar.cancel();
                    }
                    this.f25583n = null;
                }
            }
        }
        this.f25585p.setValue(c7522j);
        this.f25566F.setValue(Boolean.valueOf(c7522j.f25528m));
        C7549l c7549l2 = c7522j.f25524i;
        int i11 = c7549l2 != null ? c7549l2.f25656a : 0;
        int i12 = c7522j.f25527l;
        if (i11 == 0 && i12 == 0) {
            z12 = false;
        }
        this.f25567G.setValue(Boolean.valueOf(z12));
        if (c7549l2 != null) {
            this.f25574e = c7549l2.f25656a;
        }
        this.f25575f = i12;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            if (this.f25581l && c7522j.f25523h < mo9986o() && Math.abs(this.f25579j) > 0.5f) {
                float f11 = this.f25579j;
                if (m9985n().mo9965a() == EnumC4150D0.Vertical) {
                    if (Math.signum(f11) != Math.signum(-Float.intBitsToFloat((int) (m9989r() & 4294967295L)))) {
                        if (m9990s()) {
                        }
                    }
                } else if (Math.signum(f11) != Math.signum(-Float.intBitsToFloat((int) (m9989r() >> 32)))) {
                    if (m9990s()) {
                    }
                }
                m9991t(this.f25579j, c7522j);
                Unit unit = Unit.f64582a;
            }
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            this.f25576g = C7535X.m9993a(c7522j, mo9986o());
            mo9986o();
            int iMo9967c = (int) (c7522j.f25520e == EnumC4150D0.Horizontal ? c7522j.mo9967c() >> 32 : c7522j.mo9967c() & 4294967295L);
            c7522j.f25529n.getClass();
            long jM29860h = C23539j.m29860h(0, 0, iMo9967c);
            long j10 = this.f25576g;
            if (jM29860h > j10) {
                jM29860h = j10;
            }
            this.f25577h = jM29860h;
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final Object m9981i(AbstractC18775c abstractC18775c) {
        if (this.f25585p.getValue() != C7535X.f25609c) {
            return Unit.f64582a;
        }
        Object objM9779e = this.f25594y.m9779e(abstractC18775c);
        return objM9779e == EnumC18475a.COROUTINE_SUSPENDED ? objM9779e : Unit.f64582a;
    }

    /* JADX INFO: renamed from: k */
    public final int m9982k(int i10) {
        if (mo9986o() > 0) {
            return C23539j.m29860h(i10, 0, mo9986o() - 1);
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final int m9983l() {
        return this.f25573d.f25539b.mo31950p();
    }

    /* JADX INFO: renamed from: m */
    public final float m9984m() {
        return this.f25573d.f25540c.mo31756a();
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC7514B m9985n() {
        return (InterfaceC7514B) this.f25585p.getValue();
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo9986o();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final int m9987p() {
        return ((C7522J) this.f25585p.getValue()).f25517b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final int m9988q() {
        return ((C7522J) this.f25585p.getValue()).f25518c + m9987p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final long m9989r() {
        return ((C6543c) this.f25572c.getValue()).f22019a;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m9990s() {
        return ((int) Float.intBitsToFloat((int) (m9989r() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (m9989r() & 4294967295L))) == 0;
    }

    /* JADX INFO: renamed from: t */
    public final void m9991t(float f10, C7522J c7522j) {
        C7325f0.b bVar;
        C7325f0.b bVar2;
        C7325f0.b bVar3;
        if (this.f25581l && !c7522j.mo9971i().isEmpty()) {
            boolean z10 = f10 > 0.0f;
            int iM9977j = m9977j(z10, c7522j);
            if (iM9977j < 0 || iM9977j >= mo9986o()) {
                return;
            }
            if (iM9977j != this.f25582m) {
                if (this.f25584o != z10 && (bVar3 = this.f25583n) != null) {
                    bVar3.cancel();
                }
                this.f25584o = z10;
                this.f25582m = iM9977j;
                this.f25583n = this.f25591v.m9783a(iM9977j, this.f25562B, true, null);
            }
            if (z10) {
                if ((((InterfaceC7550m) C10083v.m14456l0(c7522j.mo9971i())).mo9997a() + (c7522j.f25518c + c7522j.f25517b)) - c7522j.f25522g >= f10 || (bVar2 = this.f25583n) == null) {
                    return;
                }
                bVar2.mo9743c();
                return;
            }
            if (c7522j.f25521f - ((InterfaceC7550m) C10083v.m14446b0(c7522j.mo9971i())).mo9997a() >= (-f10) || (bVar = this.f25583n) == null) {
                return;
            }
            bVar.mo9743c();
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m9992v(float f10, int i10, boolean z10) {
        C7525M c7525m = this.f25573d;
        int iMo31950p = c7525m.f25539b.mo31950p();
        C25641z0 c25641z0 = c7525m.f25540c;
        if (iMo31950p != i10 || c25641z0.mo31756a() != f10) {
            this.f25592w.m9782b();
        }
        c7525m.f25539b.mo31949f(i10);
        c7525m.f25543f.m9776d(i10);
        c25641z0.mo31896o(f10);
        c7525m.f25542e = null;
        if (!z10) {
            C7279B0.m9740b(this.f25565E);
            return;
        }
        InterfaceC20463C0 interfaceC20463C0 = (InterfaceC20463C0) this.f25595z.getValue();
        if (interfaceC20463C0 != null) {
            interfaceC20463C0.mo27009f();
        }
    }
}
