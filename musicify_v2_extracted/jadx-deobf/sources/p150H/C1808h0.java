package p150H;

import kotlin.jvm.internal.C19981l;
import p168Hi.AbstractC2008d;
import p168Hi.C2002a;
import p170I.C2046C0;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21222a;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;
import p903uj.InterfaceC23572d0;
import p938wj.C24721i;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import p980yi.AbstractC25437E;
import p980yi.C25499y;

/* JADX INFO: renamed from: H.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1808h0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5849a;

    /* JADX INFO: renamed from: b */
    public final Object f5850b;

    public /* synthetic */ C1808h0(Object obj, int i10) {
        this.f5849a = i10;
        this.f5850b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f5850b;
        switch (this.f5849a) {
            case 0:
                return ((C2046C0) obj).f6625d.getValue();
            case 1:
                AbstractC2008d abstractC2008d = (AbstractC2008d) obj;
                InterfaceC20897l interfaceC20897lMo1870W = abstractC2008d.mo1870W();
                C2002a c2002a = new C2002a(this, 0);
                C24721i c24721i = C23590m0.f78821a;
                return C24724l.m30719f(abstractC2008d) ? C24724l.m30716c(EnumC24723k.UNABLE_TO_SUBSTITUTE_TYPE, abstractC2008d.toString()) : C23590m0.m29954l(abstractC2008d.mo1227i(), interfaceC20897lMo1870W, c2002a);
            case 2:
                AbstractC23607z type = ((InterfaceC23572d0) obj).getType();
                C19981l.m26524f(type, "getType(...)");
                return type;
            default:
                C25499y c25499y = (C25499y) obj;
                return c25499y.m31580r(c25499y.getDescriptor().mo1865m().mo8499l(), AbstractC25437E.c.DECLARED);
        }
    }
}
