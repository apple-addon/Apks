package p970y7;

import ai.C8537n;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0814t;
import p150H.InterfaceC1817m;
import p368Rb.C5068n;
import p389Sb.C5907M0;
import p389Sb.C6191z5;
import p449Vb.C7104J0;
import p568bc.C9922g;
import p803oi.InterfaceC21239r;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: y7.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25293D implements InterfaceC21239r<InterfaceC1817m, Boolean, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6191z5 f86786a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f86787b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0814t f86788c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f86789d;

    public C25293D(C6191z5 c6191z5, boolean z10, InterfaceC0814t interfaceC0814t, boolean z11) {
        this.f86786a = c6191z5;
        this.f86787b = z10;
        this.f86788c = interfaceC0814t;
        this.f86789d = z11;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC1817m interfaceC1817m, Boolean bool, InterfaceC25604n interfaceC25604n, Integer num) {
        Integer num2;
        C25665X c25665xM24823d;
        InterfaceC1817m AnimatedContent = interfaceC1817m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
        boolean z10 = this.f86787b;
        C6191z5 c6191z5 = this.f86786a;
        if (zBooleanValue) {
            interfaceC25604n2.mo31810P(-2075219013);
            C5907M0.m8340a(c6191z5.f20877e.m14197a(z10), interfaceC25604n2, 0);
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(-2075097741);
            InterfaceC0814t interfaceC0814t = this.f86788c;
            if (interfaceC0814t instanceof InterfaceC0814t.b) {
                num2 = 0;
            } else if (interfaceC0814t instanceof InterfaceC0814t.c) {
                num2 = ((InterfaceC0814t.c) interfaceC0814t).f2747a;
            } else {
                if (!(interfaceC0814t instanceof InterfaceC0814t.a)) {
                    throw new C8537n();
                }
                num2 = null;
            }
            Integer num3 = num2;
            boolean z11 = this.f86789d;
            long jM14197a = z11 ? c6191z5.f20873a.m14197a(z10) : c6191z5.f20877e.m14197a(z10);
            if (z11) {
                interfaceC25604n2.mo31810P(-2074469712);
                c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-2074362607);
                c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36263q.m24823d(interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            }
            C7104J0.m9622b(null, num3, jM14197a, c25665xM24823d, interfaceC25604n2, 0, 1);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
