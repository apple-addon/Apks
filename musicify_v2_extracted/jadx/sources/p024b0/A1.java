package p024b0;

import Bd.c;
import E1.C1043b;
import E1.L;
import W.K;
import android.view.KeyEvent;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.C5267k;
import p133g1.b;
import p308oi.l;
import p311p0.g0;
import p311p0.z0;
import p369rj.d;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A1 extends C5267k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34142a = 0;

    public /* synthetic */ A1(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(i10, obj, cls, str, str2, i11);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005e  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Integer numA;
        N0 n0A;
        switch (this.f34142a) {
            case 0:
                KeyEvent keyEvent = ((b) obj).f58485a;
                C3059y1 c3059y1 = (C3059y1) this.receiver;
                c3059y1.getClass();
                boolean z10 = true;
                C1043b c1043b = (K.f(keyEvent) && (numA = c3059y1.f34780i.a(keyEvent)) != null) ? new C1043b(new StringBuilder().appendCodePoint(numA.intValue()).toString(), 1) : null;
                z0 z0Var = c3059y1.f34777f;
                boolean z11 = c3059y1.f34775d;
                if (c1043b != null) {
                    if (z11) {
                        c3059y1.a(c.l(c1043b));
                        z0Var.f67745a = null;
                    } else {
                        z10 = false;
                    }
                } else if (p133g1.c.j(keyEvent) != 2 || (n0A = c3059y1.f34781j.a(keyEvent)) == null || (n0A.a() && !z11)) {
                    z10 = false;
                } else {
                    B b10 = new B();
                    b10.f62965a = true;
                    C3053w1 c3053w1 = new C3053w1(n0A, c3059y1, b10, 0);
                    O1 o1D = c3059y1.f34772a.d();
                    L l = c3059y1.f34774c;
                    g0 g0Var = new g0(l, c3059y1.f34778g, o1D, z0Var);
                    c3053w1.invoke(g0Var);
                    if (!W.c(g0Var.f67632f, l.f3072b) || !kotlin.jvm.internal.l.c(g0Var.f67633g, l.f3071a)) {
                        c3059y1.f34782k.invoke(L.a(l, g0Var.f67633g, g0Var.f67632f, 4));
                    }
                    Z1 z12 = c3059y1.f34779h;
                    if (z12 != null) {
                        z12.f34456f = true;
                    }
                    z10 = b10.f62965a;
                }
                return Boolean.valueOf(z10);
            default:
                String p8 = (String) obj;
                kotlin.jvm.internal.l.g(p8, "p0");
                ((d) this.receiver).getClass();
                return d.a(p8);
        }
    }

    public A1(Object obj) {
        super(1, obj, d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
    }
}
