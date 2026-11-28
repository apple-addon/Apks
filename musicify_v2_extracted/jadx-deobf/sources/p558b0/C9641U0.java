package p558b0;

import kotlin.Unit;
import p032Ba.C0304a0;
import p048C4.C0558f;
import p064Ck.C0660H;
import p089E1.C0952L;
import p089E1.C0963X;
import p089E1.C0977l;
import p089E1.C0978m;
import p295O1.C4292f;
import p377S.C5649z1;
import p424U5.C6637V;
import p438V0.C6996i;
import p438V0.C6998j;
import p438V0.C7017y;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;
import p984z0.C25512C0;
import p984z0.InterfaceC25547Q0;
import p985z1.C25664W;
import p985z1.C25672c;
import p985z1.C25674e;

/* JADX INFO: renamed from: b0.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9641U0 {

    /* JADX INFO: renamed from: A */
    public final C25512C0 f34915A;

    /* JADX INFO: renamed from: B */
    public final C25512C0 f34916B;

    /* JADX INFO: renamed from: a */
    public C9694k1 f34917a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25547Q0 f34918b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21430a1 f34919c;

    /* JADX INFO: renamed from: d */
    public final C0977l f34920d;

    /* JADX INFO: renamed from: e */
    public C0963X f34921e;

    /* JADX INFO: renamed from: f */
    public final C25512C0 f34922f;

    /* JADX INFO: renamed from: g */
    public final C25512C0 f34923g;

    /* JADX INFO: renamed from: h */
    public InterfaceC20458A f34924h;

    /* JADX INFO: renamed from: i */
    public final C25512C0 f34925i;

    /* JADX INFO: renamed from: j */
    public C25672c f34926j;

    /* JADX INFO: renamed from: k */
    public final C25512C0 f34927k;

    /* JADX INFO: renamed from: l */
    public final C25512C0 f34928l;

    /* JADX INFO: renamed from: m */
    public final C25512C0 f34929m;

    /* JADX INFO: renamed from: n */
    public final C25512C0 f34930n;

    /* JADX INFO: renamed from: o */
    public final C25512C0 f34931o;

    /* JADX INFO: renamed from: p */
    public boolean f34932p;

    /* JADX INFO: renamed from: q */
    public final C25512C0 f34933q;

    /* JADX INFO: renamed from: r */
    public final C9630Q0 f34934r;

    /* JADX INFO: renamed from: s */
    public final C25512C0 f34935s;

    /* JADX INFO: renamed from: t */
    public final C25512C0 f34936t;

    /* JADX INFO: renamed from: u */
    public InterfaceC21233l<? super C0952L, Unit> f34937u;

    /* JADX INFO: renamed from: v */
    public final C6637V f34938v;

    /* JADX INFO: renamed from: w */
    public final C0304a0 f34939w;

    /* JADX INFO: renamed from: x */
    public final C0660H f34940x;

    /* JADX INFO: renamed from: y */
    public final C6996i f34941y;

    /* JADX INFO: renamed from: z */
    public long f34942z;

    public C9641U0(C9694k1 c9694k1, InterfaceC25547Q0 interfaceC25547Q0, InterfaceC21430a1 interfaceC21430a1) {
        this.f34917a = c9694k1;
        this.f34918b = interfaceC25547Q0;
        this.f34919c = interfaceC21430a1;
        C0977l c0977l = new C0977l();
        C25672c c25672c = C25674e.f88279a;
        long j10 = C25664W.f88245b;
        C0952L c0952l = new C0952L(c25672c, j10, (C25664W) null);
        c0977l.f3140a = c0952l;
        c0977l.f3141b = new C0978m(c25672c, c0952l.f3075b);
        this.f34920d = c0977l;
        Boolean bool = Boolean.FALSE;
        this.f34922f = C0558f.m1093h(bool);
        this.f34923g = C0558f.m1093h(new C4292f(0));
        this.f34925i = C0558f.m1093h(null);
        this.f34927k = C0558f.m1093h(EnumC9600G0.None);
        this.f34928l = C0558f.m1093h(bool);
        this.f34929m = C0558f.m1093h(bool);
        this.f34930n = C0558f.m1093h(bool);
        this.f34931o = C0558f.m1093h(bool);
        this.f34932p = true;
        this.f34933q = C0558f.m1093h(Boolean.TRUE);
        this.f34934r = new C9630Q0(interfaceC21430a1);
        this.f34935s = C0558f.m1093h(bool);
        this.f34936t = C0558f.m1093h(bool);
        this.f34937u = new C5649z1(3);
        int i10 = 2;
        this.f34938v = new C6637V(this, i10);
        this.f34939w = new C0304a0(this, i10);
        this.f34940x = new C0660H(this, i10);
        this.f34941y = C6998j.m9441a();
        this.f34942z = C7017y.f23612i;
        this.f34915A = C0558f.m1093h(new C25664W(j10));
        this.f34916B = C0558f.m1093h(new C25664W(j10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final EnumC9600G0 m14001a() {
        return (EnumC9600G0) this.f34927k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final boolean m14002b() {
        return ((Boolean) this.f34922f.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC20458A m14003c() {
        InterfaceC20458A interfaceC20458A = this.f34924h;
        if (interfaceC20458A == null || !interfaceC20458A.mo26998b()) {
            return null;
        }
        return interfaceC20458A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final C9625O1 m14004d() {
        return (C9625O1) this.f34925i.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m14005e(long j10) {
        this.f34916B.setValue(new C25664W(j10));
    }

    /* JADX INFO: renamed from: f */
    public final void m14006f(long j10) {
        this.f34915A.setValue(new C25664W(j10));
    }
}
