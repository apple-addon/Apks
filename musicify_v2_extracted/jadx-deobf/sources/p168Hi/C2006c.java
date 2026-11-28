package p168Hi;

import p803oi.InterfaceC21222a;
import p980yi.AbstractC25437E;
import p980yi.C25499y;

/* JADX INFO: renamed from: Hi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2006c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6541a;

    /* JADX INFO: renamed from: b */
    public final Object f6542b;

    public /* synthetic */ C2006c(Object obj, int i10) {
        this.f6541a = i10;
        this.f6542b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f6541a) {
            case 0:
                return new C1981E((AbstractC2008d) this.f6542b);
            default:
                C25499y c25499y = (C25499y) this.f6542b;
                return c25499y.m31580r(c25499y.getDescriptor().mo1865m().mo8499l(), AbstractC25437E.c.INHERITED);
        }
    }
}
