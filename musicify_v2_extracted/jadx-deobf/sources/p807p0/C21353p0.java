package p807p0;

import ai.C8541r;
import android.content.ClipDescription;
import com.apple.android.music.library3.C12941N0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p089E1.C0952L;
import p089E1.InterfaceC0942B;
import p089E1.InterfaceC0965Z;
import p253M0.AbstractC3574g;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p388Sa.C5766C;
import p398T0.C6219A;
import p419U0.C6543c;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p558b0.C9657Z1;
import p558b0.C9665b2;
import p558b0.C9694k1;
import p558b0.EnumC9597F0;
import p558b0.EnumC9600G0;
import p558b0.InterfaceC9700m1;
import p592d1.InterfaceC18030a;
import p662h0.C18860q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21442e1;
import p808p1.InterfaceC21462l0;
import p984z0.C25512C0;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: p0.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21353p0 {

    /* JADX INFO: renamed from: A */
    public final b f69336A;

    /* JADX INFO: renamed from: B */
    public final a f69337B;

    /* JADX INFO: renamed from: C */
    public boolean f69338C;

    /* JADX INFO: renamed from: a */
    public final C9657Z1 f69339a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0942B f69340b;

    /* JADX INFO: renamed from: c */
    public InterfaceC21233l<? super C0952L, Unit> f69341c;

    /* JADX INFO: renamed from: d */
    public C9641U0 f69342d;

    /* JADX INFO: renamed from: e */
    public final C25512C0 f69343e;

    /* JADX INFO: renamed from: f */
    public InterfaceC0965Z f69344f;

    /* JADX INFO: renamed from: g */
    public InterfaceC21222a<Unit> f69345g;

    /* JADX INFO: renamed from: h */
    public InterfaceC21462l0 f69346h;

    /* JADX INFO: renamed from: i */
    public InterfaceC4052G f69347i;

    /* JADX INFO: renamed from: j */
    public InterfaceC21358s f69348j;

    /* JADX INFO: renamed from: k */
    public InterfaceC21442e1 f69349k;

    /* JADX INFO: renamed from: l */
    public InterfaceC18030a f69350l;

    /* JADX INFO: renamed from: m */
    public C6219A f69351m;

    /* JADX INFO: renamed from: n */
    public final C25512C0 f69352n;

    /* JADX INFO: renamed from: o */
    public final C25512C0 f69353o;

    /* JADX INFO: renamed from: p */
    public long f69354p;

    /* JADX INFO: renamed from: q */
    public C25664W f69355q;

    /* JADX INFO: renamed from: r */
    public long f69356r;

    /* JADX INFO: renamed from: s */
    public final C25512C0 f69357s;

    /* JADX INFO: renamed from: t */
    public final C25512C0 f69358t;

    /* JADX INFO: renamed from: u */
    public int f69359u;

    /* JADX INFO: renamed from: v */
    public C0952L f69360v;

    /* JADX INFO: renamed from: w */
    public C21329d0 f69361w;

    /* JADX INFO: renamed from: x */
    public C25664W f69362x;

    /* JADX INFO: renamed from: y */
    public final C25512C0 f69363y;

    /* JADX INFO: renamed from: z */
    public final C18860q f69364z;

    /* JADX INFO: renamed from: p0.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21354q {

        /* JADX INFO: renamed from: a */
        public boolean f69365a = true;

        /* JADX INFO: renamed from: b */
        public C25664W f69366b;

        public a() {
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: a */
        public final void mo26985a() {
            if (this.f69365a) {
                C21353p0.m28109b(C21353p0.this, this.f69366b);
            }
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: b */
        public final boolean mo26986b(long j10) {
            C9641U0 c9641u0;
            C21353p0 c21353p0 = C21353p0.this;
            if (!c21353p0.m28118k() || c21353p0.m28121n().f3074a.f88265b.length() == 0 || (c9641u0 = c21353p0.f69342d) == null || c9641u0.m14004d() == null) {
                return false;
            }
            m28128f(c21353p0.m28121n(), j10, false, InterfaceC21301E.a.f69183a);
            return true;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: c */
        public final boolean mo26987c(long j10, InterfaceC21301E interfaceC21301E, int i10) {
            C9641U0 c9641u0;
            C21353p0 c21353p0 = C21353p0.this;
            if (!c21353p0.m28118k() || c21353p0.m28121n().f3074a.f88265b.length() == 0 || (c9641u0 = c21353p0.f69342d) == null || c9641u0.m14004d() == null) {
                return false;
            }
            C6219A c6219a = c21353p0.f69351m;
            if (c6219a != null) {
                C6219A.m8502a(c6219a);
            }
            c21353p0.f69354p = j10;
            c21353p0.f69359u = -1;
            c21353p0.m28115h(true);
            long jM28128f = m28128f(c21353p0.m28121n(), c21353p0.f69354p, true, interfaceC21301E);
            if (i10 >= 2) {
                this.f69365a = true;
                this.f69366b = new C25664W(jM28128f);
            }
            return true;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: d */
        public final boolean mo26988d(long j10, InterfaceC21301E interfaceC21301E) {
            C9641U0 c9641u0;
            C21353p0 c21353p0 = C21353p0.this;
            if (!c21353p0.m28118k() || c21353p0.m28121n().f3074a.f88265b.length() == 0 || (c9641u0 = c21353p0.f69342d) == null || c9641u0.m14004d() == null) {
                return false;
            }
            m28128f(c21353p0.m28121n(), j10, false, interfaceC21301E);
            return true;
        }

        @Override // p807p0.InterfaceC21354q
        /* JADX INFO: renamed from: e */
        public final boolean mo26989e(long j10) {
            C21353p0 c21353p0 = C21353p0.this;
            C9641U0 c9641u0 = c21353p0.f69342d;
            if (c9641u0 == null || c9641u0.m14004d() == null || !c21353p0.m28118k()) {
                return false;
            }
            c21353p0.f69359u = -1;
            C6219A c6219a = c21353p0.f69351m;
            if (c6219a != null) {
                C6219A.m8502a(c6219a);
            }
            m28128f(c21353p0.m28121n(), j10, false, InterfaceC21301E.a.f69183a);
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final long m28128f(C0952L c0952l, long j10, boolean z10, InterfaceC21301E interfaceC21301E) {
            long jM28110c = C21353p0.m28110c(C21353p0.this, c0952l, j10, z10, false, interfaceC21301E, false);
            if (!C25664W.m31986b(jM28110c, this.f69366b)) {
                this.f69365a = false;
            }
            C21353p0.this.m28124q(C25664W.m31988d(jM28110c) ? EnumC9600G0.Cursor : EnumC9600G0.Selection);
            return jM28110c;
        }
    }

    public C21353p0() {
        this(null);
    }

    /* JADX INFO: renamed from: a */
    public static final Pair m28108a(C21353p0 c21353p0) {
        String str;
        C25664W c25664w;
        C25672c c25672cM28120m = c21353p0.m28120m();
        if (c25672cM28120m == null || (str = c25672cM28120m.f88265b) == null || (c25664w = c21353p0.f69362x) == null) {
            return null;
        }
        InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
        long j10 = c25664w.f88247a;
        return new Pair(str, new C25664W(C4130u0.m6260d(interfaceC0942B.mo1645b((int) (j10 >> 32)), c21353p0.f69340b.mo1645b((int) (4294967295L & j10)))));
    }

    /* JADX INFO: renamed from: b */
    public static final void m28109b(C21353p0 c21353p0, C25664W c25664w) {
        C25672c c25672cM28120m;
        String str;
        InterfaceC4052G interfaceC4052G;
        if (c25664w == null) {
            c21353p0.getClass();
            return;
        }
        InterfaceC21358s interfaceC21358s = c21353p0.f69348j;
        if (interfaceC21358s == null || (c25672cM28120m = c21353p0.m28120m()) == null || (str = c25672cM28120m.f88265b) == null) {
            return;
        }
        InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
        long j10 = c25664w.f88247a;
        long jM6260d = C4130u0.m6260d(interfaceC0942B.mo1645b((int) (j10 >> 32)), interfaceC0942B.mo1645b((int) (j10 & 4294967295L)));
        if (str.length() <= 0 || C25664W.m31988d(jM6260d) || (interfaceC4052G = c21353p0.f69347i) == null) {
            return;
        }
        C4101g.m6221c(interfaceC4052G, null, null, new C21351o0(interfaceC21358s, str, jM6260d, c25664w, c21353p0, interfaceC0942B, null), 3);
    }

    /* JADX INFO: renamed from: c */
    public static final long m28110c(C21353p0 c21353p0, C0952L c0952l, long j10, boolean z10, boolean z11, InterfaceC21301E interfaceC21301E, boolean z12) {
        C9625O1 c9625o1M14004d;
        int i10;
        InterfaceC18030a interfaceC18030a;
        C9641U0 c9641u0 = c21353p0.f69342d;
        if (c9641u0 == null || (c9625o1M14004d = c9641u0.m14004d()) == null) {
            return C25664W.f88245b;
        }
        InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
        long j11 = c0952l.f3075b;
        int i11 = C25664W.f88246c;
        int iMo1645b = interfaceC0942B.mo1645b((int) (j11 >> 32));
        InterfaceC0942B interfaceC0942B2 = c21353p0.f69340b;
        long j12 = c0952l.f3075b;
        long jM6260d = C4130u0.m6260d(iMo1645b, interfaceC0942B2.mo1645b((int) (j12 & 4294967295L)));
        boolean z13 = false;
        int iM13983b = c9625o1M14004d.m13983b(j10, false);
        int i12 = (z11 || z10) ? iM13983b : (int) (jM6260d >> 32);
        int i13 = (!z11 || z10) ? iM13983b : (int) (jM6260d & 4294967295L);
        C21329d0 c21329d0 = c21353p0.f69361w;
        if (z10 || c21329d0 == null || (i10 = c21353p0.f69359u) == -1) {
            i10 = -1;
        }
        C21329d0 c21329d0M28070a = C21315T.m28070a(c9625o1M14004d.f34860a, i12, i13, i10, jM6260d, z10, z11);
        if (c21329d0M28070a.m28085b(c21329d0)) {
            c21353p0.f69361w = c21329d0M28070a;
            c21353p0.f69359u = iM13983b;
            C21300D c21300dMo3580c = interfaceC21301E.mo3580c(c21329d0M28070a);
            long jM6260d2 = C4130u0.m6260d(c21353p0.f69340b.mo1644a(c21300dMo3580c.f69177a.f69181b), c21353p0.f69340b.mo1644a(c21300dMo3580c.f69178b.f69181b));
            if (!C25664W.m31987c(jM6260d2, j12)) {
                boolean z14 = C25664W.m31992h(jM6260d2) != C25664W.m31992h(j12) && C25664W.m31987c(C4130u0.m6260d((int) (4294967295L & jM6260d2), (int) (jM6260d2 >> 32)), j12);
                boolean z15 = C25664W.m31988d(jM6260d2) && C25664W.m31988d(j12);
                C25672c c25672c = c0952l.f3074a;
                if (z12 && c25672c.f88265b.length() > 0 && !z14 && !z15 && (interfaceC18030a = c21353p0.f69350l) != null) {
                    interfaceC18030a.mo24018a(9);
                }
                c21353p0.f69341c.invoke(m28111e(c25672c, jM6260d2));
                c21353p0.f69362x = new C25664W(jM6260d2);
                if (!z12) {
                    c21353p0.m28127t(!C25664W.m31988d(jM6260d2));
                }
                C9641U0 c9641u1 = c21353p0.f69342d;
                if (c9641u1 != null) {
                    c9641u1.f34933q.setValue(Boolean.valueOf(z12));
                }
                C9641U0 c9641u2 = c21353p0.f69342d;
                if (c9641u2 != null) {
                    c9641u2.f34929m.setValue(Boolean.valueOf(!C25664W.m31988d(jM6260d2) && C21371y0.m28136a(c21353p0, true)));
                }
                C9641U0 c9641u3 = c21353p0.f69342d;
                if (c9641u3 != null) {
                    c9641u3.f34930n.setValue(Boolean.valueOf(!C25664W.m31988d(jM6260d2) && C21371y0.m28136a(c21353p0, false)));
                }
                C9641U0 c9641u4 = c21353p0.f69342d;
                if (c9641u4 != null) {
                    if (C25664W.m31988d(jM6260d2) && C21371y0.m28136a(c21353p0, true)) {
                        z13 = true;
                    }
                    c9641u4.f34931o.setValue(Boolean.valueOf(z13));
                }
                return jM6260d2;
            }
        }
        return j12;
    }

    /* JADX INFO: renamed from: e */
    public static C0952L m28111e(C25672c c25672c, long j10) {
        return new C0952L(c25672c, j10, (C25664W) null);
    }

    /* JADX INFO: renamed from: d */
    public final C4059J0 m28112d(boolean z10) {
        InterfaceC4052G interfaceC4052G = this.f69347i;
        if (interfaceC4052G != null) {
            return C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new C21343k0(this, z10, null), 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m28113f() {
        InterfaceC4052G interfaceC4052G = this.f69347i;
        if (interfaceC4052G != null) {
            C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new C21347m0(this, null), 1);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m28114g(C6543c c6543c) {
        if (!C25664W.m31988d(m28121n().f3075b)) {
            C9641U0 c9641u0 = this.f69342d;
            C9625O1 c9625o1M14004d = c9641u0 != null ? c9641u0.m14004d() : null;
            int iM31990f = (c6543c == null || c9625o1M14004d == null) ? C25664W.m31990f(m28121n().f3075b) : this.f69340b.mo1644a(c9625o1M14004d.m13983b(c6543c.f22019a, true));
            C0952L c0952lM1660a = C0952L.m1660a(m28121n(), null, C4130u0.m6260d(iM31990f, iM31990f), 5);
            this.f69341c.invoke(c0952lM1660a);
            this.f69362x = new C25664W(c0952lM1660a.f3075b);
        }
        m28124q((c6543c == null || m28121n().f3074a.f88265b.length() <= 0) ? EnumC9600G0.None : EnumC9600G0.Cursor);
        m28127t(false);
    }

    /* JADX INFO: renamed from: h */
    public final void m28115h(boolean z10) {
        C6219A c6219a;
        C9641U0 c9641u0 = this.f69342d;
        if (c9641u0 != null && !c9641u0.m14002b() && (c6219a = this.f69351m) != null) {
            C6219A.m8502a(c6219a);
        }
        this.f69360v = m28121n();
        m28127t(z10);
        m28124q(EnumC9600G0.Selection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final C6543c m28116i() {
        return (C6543c) this.f69358t.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final boolean m28117j() {
        return ((Boolean) this.f69352n.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final boolean m28118k() {
        return ((Boolean) this.f69353o.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public final long m28119l(boolean z10) {
        C9625O1 c9625o1M14004d;
        long j10;
        C9641U0 c9641u0 = this.f69342d;
        if (c9641u0 == null || (c9625o1M14004d = c9641u0.m14004d()) == null) {
            return 9205357640488583168L;
        }
        C25659Q c25659q = c9625o1M14004d.f34860a;
        C25672c c25672cM28120m = m28120m();
        if (c25672cM28120m == null) {
            return 9205357640488583168L;
        }
        if (!C19981l.m26521c(c25672cM28120m.f88265b, c25659q.f88231a.f88221a.f88265b)) {
            return 9205357640488583168L;
        }
        C0952L c0952lM28121n = m28121n();
        if (z10) {
            long j11 = c0952lM28121n.f3075b;
            int i10 = C25664W.f88246c;
            j10 = j11 >> 32;
        } else {
            long j12 = c0952lM28121n.f3075b;
            int i11 = C25664W.f88246c;
            j10 = j12 & 4294967295L;
        }
        return C12941N0.m16660h(c25659q, this.f69340b.mo1645b((int) j10), z10, C25664W.m31992h(m28121n().f3075b));
    }

    /* JADX INFO: renamed from: m */
    public final C25672c m28120m() {
        C9694k1 c9694k1;
        C9641U0 c9641u0 = this.f69342d;
        if (c9641u0 == null || (c9694k1 = c9641u0.f34917a) == null) {
            return null;
        }
        return c9694k1.f35096a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public final C0952L m28121n() {
        return (C0952L) this.f69343e.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final void m28122o() {
        this.f69364z.m25096a();
    }

    /* JADX INFO: renamed from: p */
    public final void m28123p() {
        InterfaceC4052G interfaceC4052G = this.f69347i;
        if (interfaceC4052G != null) {
            C4101g.m6221c(interfaceC4052G, null, EnumC4056I.UNDISPATCHED, new C21355q0(this, null), 1);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m28124q(EnumC9600G0 enumC9600G0) {
        C9641U0 c9641u0 = this.f69342d;
        if (c9641u0 != null) {
            if (c9641u0.m14001a() == enumC9600G0) {
                c9641u0 = null;
            }
            if (c9641u0 != null) {
                c9641u0.f34927k.setValue(enumC9600G0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final void m28125r() {
        C9641U0 c9641u0;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            if (m28118k() && ((c9641u0 = this.f69342d) == null || ((Boolean) c9641u0.f34933q.getValue()).booleanValue())) {
                Unit unit = Unit.f64582a;
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                this.f69364z.m25097b();
                return;
            }
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m28126s(AbstractC18775c abstractC18775c) {
        C21357r0 c21357r0;
        if (abstractC18775c instanceof C21357r0) {
            c21357r0 = (C21357r0) abstractC18775c;
            int i10 = c21357r0.f69377d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c21357r0.f69377d = i10 - Integer.MIN_VALUE;
            } else {
                c21357r0 = new C21357r0(this, abstractC18775c);
            }
        } else {
            c21357r0 = new C21357r0(this, abstractC18775c);
        }
        Object objValueOf = c21357r0.f69375b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c21357r0.f69377d;
        if (i11 == 0) {
            C8541r.m11034b(objValueOf);
            InterfaceC21462l0 interfaceC21462l0 = this.f69346h;
            if (interfaceC21462l0 != null) {
                c21357r0.f69374a = this;
                c21357r0.f69377d = 1;
                ClipDescription primaryClipDescription = interfaceC21462l0.mo28189c().getPrimaryClipDescription();
                objValueOf = Boolean.valueOf(primaryClipDescription != null && primaryClipDescription.hasMimeType("text/*"));
                if (objValueOf == obj) {
                    return obj;
                }
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c21357r0.f69374a;
        C8541r.m11034b(objValueOf);
        Boolean bool = (Boolean) objValueOf;
        bool.getClass();
        this.f69363y.setValue(bool);
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: t */
    public final void m28127t(boolean z10) {
        C9641U0 c9641u0 = this.f69342d;
        if (c9641u0 != null) {
            c9641u0.f34928l.setValue(Boolean.valueOf(z10));
        }
        if (z10) {
            m28125r();
        } else {
            m28122o();
        }
    }

    public C21353p0(C9657Z1 c9657z1) {
        this.f69339a = c9657z1;
        this.f69340b = C9665b2.f35003a;
        this.f69341c = new C5766C(7);
        this.f69343e = C0558f.m1093h(new C0952L(7, 0L, (String) null));
        this.f69344f = InterfaceC0965Z.a.f3110a;
        Boolean bool = Boolean.TRUE;
        this.f69352n = C0558f.m1093h(bool);
        this.f69353o = C0558f.m1093h(bool);
        this.f69354p = 0L;
        this.f69356r = 0L;
        this.f69357s = C0558f.m1093h(null);
        this.f69358t = C0558f.m1093h(null);
        this.f69359u = -1;
        this.f69360v = new C0952L(7, 0L, (String) null);
        this.f69363y = C0558f.m1093h(Boolean.FALSE);
        this.f69364z = new C18860q();
        this.f69336A = new b();
        this.f69337B = new a();
    }

    /* JADX INFO: renamed from: p0.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC9700m1 {

        /* JADX INFO: renamed from: b */
        public C25664W f69369b;

        /* JADX INFO: renamed from: a */
        public boolean f69368a = true;

        /* JADX INFO: renamed from: c */
        public InterfaceC21301E f69370c = InterfaceC21301E.a.f69183a;

        public b() {
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: a */
        public final void mo14030a() {
            m28129f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: c */
        public final void mo14032c(long j10, InterfaceC21301E interfaceC21301E) {
            long j11;
            C9625O1 c9625o1M14004d;
            C9625O1 c9625o1M14004d2;
            C21353p0 c21353p0 = C21353p0.this;
            if (c21353p0.m28118k()) {
                C25512C0 c25512c0 = c21353p0.f69357s;
                if (((EnumC9597F0) c25512c0.getValue()) != null) {
                    return;
                }
                c25512c0.setValue(EnumC9597F0.SelectionEnd);
                c21353p0.f69359u = -1;
                this.f69368a = true;
                this.f69370c = interfaceC21301E;
                c21353p0.m28122o();
                C9641U0 c9641u0 = c21353p0.f69342d;
                if (c9641u0 == null || (c9625o1M14004d2 = c9641u0.m14004d()) == null || !c9625o1M14004d2.m13984c(j10)) {
                    j11 = j10;
                    C9641U0 c9641u1 = c21353p0.f69342d;
                    if (c9641u1 != null && (c9625o1M14004d = c9641u1.m14004d()) != null) {
                        int iMo1644a = c21353p0.f69340b.mo1644a(c9625o1M14004d.m13983b(j11, true));
                        C0952L c0952lM28111e = C21353p0.m28111e(c21353p0.m28121n().f3074a, C4130u0.m6260d(iMo1644a, iMo1644a));
                        c21353p0.m28115h(false);
                        InterfaceC18030a interfaceC18030a = c21353p0.f69350l;
                        if (interfaceC18030a != null) {
                            interfaceC18030a.mo24018a(9);
                        }
                        c21353p0.f69341c.invoke(c0952lM28111e);
                        c21353p0.f69362x = new C25664W(c0952lM28111e.f3075b);
                    }
                    this.f69368a = false;
                } else {
                    if (c21353p0.m28121n().f3074a.f88265b.length() == 0) {
                        return;
                    }
                    c21353p0.m28115h(false);
                    long jM28110c = C21353p0.m28110c(c21353p0, C0952L.m1660a(c21353p0.m28121n(), null, C25664W.f88245b, 5), j10, true, false, this.f69370c, true);
                    j11 = j10;
                    c21353p0.f69355q = new C25664W(jM28110c);
                    this.f69369b = new C25664W(jM28110c);
                }
                c21353p0.m28124q(EnumC9600G0.None);
                c21353p0.f69354p = j11;
                c21353p0.f69358t.setValue(new C6543c(j11));
                c21353p0.f69356r = 0L;
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x008e  */
        /* JADX WARN: Code duplicated, block: B:23:0x0092  */
        /* JADX WARN: Code duplicated, block: B:24:0x009a  */
        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: e */
        public final void mo14034e(long j10) {
            C9625O1 c9625o1M14004d;
            C25664W c25664w;
            int iM13983b;
            long jM28110c;
            C21353p0 c21353p0 = C21353p0.this;
            if (!c21353p0.m28118k() || c21353p0.m28121n().f3074a.f88265b.length() == 0) {
                return;
            }
            c21353p0.f69356r = C6543c.m8816f(c21353p0.f69356r, j10);
            C9641U0 c9641u0 = c21353p0.f69342d;
            if (c9641u0 != null && (c9625o1M14004d = c9641u0.m14004d()) != null) {
                c21353p0.f69358t.setValue(new C6543c(C6543c.m8816f(c21353p0.f69354p, c21353p0.f69356r)));
                if (c21353p0.f69355q == null) {
                    C6543c c6543cM28116i = c21353p0.m28116i();
                    C19981l.m26522d(c6543cM28116i);
                    if (c9625o1M14004d.m13984c(c6543cM28116i.f22019a)) {
                        c25664w = c21353p0.f69355q;
                        if (c25664w != null) {
                            iM13983b = (int) (c25664w.f88247a >> 32);
                        } else {
                            iM13983b = c9625o1M14004d.m13983b(c21353p0.f69354p, false);
                        }
                        C6543c c6543cM28116i2 = c21353p0.m28116i();
                        C19981l.m26522d(c6543cM28116i2);
                        int iM13983b2 = c9625o1M14004d.m13983b(c6543cM28116i2.f22019a, false);
                        if (c21353p0.f69355q != null && iM13983b == iM13983b2) {
                            return;
                        }
                        C0952L c0952lM28121n = c21353p0.m28121n();
                        C6543c c6543cM28116i3 = c21353p0.m28116i();
                        C19981l.m26522d(c6543cM28116i3);
                        jM28110c = C21353p0.m28110c(c21353p0, c0952lM28121n, c6543cM28116i3.f22019a, false, false, this.f69370c, true);
                    } else {
                        int iMo1644a = c21353p0.f69340b.mo1644a(c9625o1M14004d.m13983b(c21353p0.f69354p, true));
                        InterfaceC0942B interfaceC0942B = c21353p0.f69340b;
                        C6543c c6543cM28116i4 = c21353p0.m28116i();
                        C19981l.m26522d(c6543cM28116i4);
                        InterfaceC21301E interfaceC21301E = iMo1644a == interfaceC0942B.mo1644a(c9625o1M14004d.m13983b(c6543cM28116i4.f22019a, true)) ? InterfaceC21301E.a.f69183a : InterfaceC21301E.a.f69185c;
                        C0952L c0952lM28121n2 = c21353p0.m28121n();
                        C6543c c6543cM28116i5 = c21353p0.m28116i();
                        C19981l.m26522d(c6543cM28116i5);
                        jM28110c = C21353p0.m28110c(c21353p0, c0952lM28121n2, c6543cM28116i5.f22019a, false, false, interfaceC21301E, true);
                    }
                } else {
                    c25664w = c21353p0.f69355q;
                    if (c25664w != null) {
                        iM13983b = (int) (c25664w.f88247a >> 32);
                    } else {
                        iM13983b = c9625o1M14004d.m13983b(c21353p0.f69354p, false);
                    }
                    C6543c c6543cM28116i6 = c21353p0.m28116i();
                    C19981l.m26522d(c6543cM28116i6);
                    int iM13983b3 = c9625o1M14004d.m13983b(c6543cM28116i6.f22019a, false);
                    if (c21353p0.f69355q != null) {
                    }
                    C0952L c0952lM28121n3 = c21353p0.m28121n();
                    C6543c c6543cM28116i7 = c21353p0.m28116i();
                    C19981l.m26522d(c6543cM28116i7);
                    jM28110c = C21353p0.m28110c(c21353p0, c0952lM28121n3, c6543cM28116i7.f22019a, false, false, this.f69370c, true);
                }
                this.f69369b = new C25664W(jM28110c);
                if (!C25664W.m31986b(jM28110c, c21353p0.f69355q)) {
                    this.f69368a = false;
                }
            }
            c21353p0.m28127t(false);
        }

        /* JADX INFO: renamed from: f */
        public final void m28129f() {
            C21353p0 c21353p0 = C21353p0.this;
            c21353p0.f69357s.setValue(null);
            c21353p0.f69358t.setValue(null);
            this.f69370c = InterfaceC21301E.a.f69183a;
            c21353p0.m28127t(true);
            C25664W c25664w = this.f69369b;
            boolean zM31988d = C25664W.m31988d(c25664w != null ? c25664w.f88247a : c21353p0.m28121n().f3075b);
            c21353p0.m28124q(zM31988d ? EnumC9600G0.Cursor : EnumC9600G0.Selection);
            C9641U0 c9641u0 = c21353p0.f69342d;
            if (c9641u0 != null) {
                c9641u0.f34929m.setValue(Boolean.valueOf(!zM31988d && C21371y0.m28136a(c21353p0, true)));
            }
            C9641U0 c9641u1 = c21353p0.f69342d;
            if (c9641u1 != null) {
                c9641u1.f34930n.setValue(Boolean.valueOf(!zM31988d && C21371y0.m28136a(c21353p0, false)));
            }
            C9641U0 c9641u2 = c21353p0.f69342d;
            if (c9641u2 != null) {
                c9641u2.f34931o.setValue(Boolean.valueOf(zM31988d && C21371y0.m28136a(c21353p0, true)));
            }
            if (this.f69368a) {
                C21353p0.m28109b(c21353p0, c21353p0.f69355q);
            }
            c21353p0.f69355q = null;
        }

        @Override // p558b0.InterfaceC9700m1
        public final void onCancel() {
            m28129f();
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: b */
        public final void mo14031b() {
        }

        @Override // p558b0.InterfaceC9700m1
        /* JADX INFO: renamed from: d */
        public final void mo14033d() {
        }
    }
}
