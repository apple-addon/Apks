package p558b0;

import android.view.KeyEvent;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p089E1.C0952L;
import p089E1.C0967b;
import p457W.C7296K;
import p649g1.C18622b;
import p649g1.C18623c;
import p803oi.InterfaceC21233l;
import p807p0.C21335g0;
import p807p0.C21373z0;
import p859rj.C23001d;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9583A1 extends C19980k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34663a = 0;

    public /* synthetic */ C9583A1(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(i10, obj, cls, str, str2, i11);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005e  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Integer numM13968a;
        EnumC9621N0 enumC9621N0M13987a;
        switch (this.f34663a) {
            case 0:
                KeyEvent keyEvent = ((C18622b) obj).f60038a;
                C9736y1 c9736y1 = (C9736y1) this.receiver;
                c9736y1.getClass();
                boolean z10 = true;
                C0967b c0967b = (C7296K.m9763f(keyEvent) && (numM13968a = c9736y1.f35317i.m13968a(keyEvent)) != null) ? new C0967b(new StringBuilder().appendCodePoint(numM13968a.intValue()).toString(), 1) : null;
                C21373z0 c21373z0 = c9736y1.f35314f;
                boolean z11 = c9736y1.f35312d;
                if (c0967b != null) {
                    if (z11) {
                        c9736y1.m14041a(C0354c.m568l(c0967b));
                        c21373z0.f69428a = null;
                    } else {
                        z10 = false;
                    }
                } else if (C18623c.m24755j(keyEvent) != 2 || (enumC9621N0M13987a = c9736y1.f35318j.m13987a(keyEvent)) == null || (enumC9621N0M13987a.m13980a() && !z11)) {
                    z10 = false;
                } else {
                    C19960B c19960b = new C19960B();
                    c19960b.f64583a = true;
                    C9730w1 c9730w1 = new C9730w1(enumC9621N0M13987a, c9736y1, c19960b, 0);
                    C9625O1 c9625o1M14004d = c9736y1.f35309a.m14004d();
                    C0952L c0952l = c9736y1.f35311c;
                    C21335g0 c21335g0 = new C21335g0(c0952l, c9736y1.f35315g, c9625o1M14004d, c21373z0);
                    c9730w1.invoke(c21335g0);
                    if (!C25664W.m31987c(c21335g0.f69312f, c0952l.f3075b) || !C19981l.m26521c(c21335g0.f69313g, c0952l.f3074a)) {
                        c9736y1.f35319k.invoke(C0952L.m1660a(c0952l, c21335g0.f69313g, c21335g0.f69312f, 4));
                    }
                    C9657Z1 c9657z1 = c9736y1.f35316h;
                    if (c9657z1 != null) {
                        c9657z1.f34985f = true;
                    }
                    z10 = c19960b.f64583a;
                }
                return Boolean.valueOf(z10);
            default:
                String p8 = (String) obj;
                C19981l.m26525g(p8, "p0");
                ((C23001d) this.receiver).getClass();
                return C23001d.m29333a(p8);
        }
    }

    public C9583A1(Object obj) {
        super(1, obj, C23001d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
    }
}
