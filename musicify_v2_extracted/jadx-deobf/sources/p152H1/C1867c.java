package p152H1;

import android.graphics.Typeface;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p067D1.InterfaceC0745A;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: H1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1867c implements InterfaceC21239r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1868d f6020a;

    public /* synthetic */ C1867c(C1868d c1868d) {
        this.f6020a = c1868d;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        C1868d c1868d = this.f6020a;
        InterfaceC0745A interfaceC0745AMo1387a = c1868d.f6025e.mo1387a((AbstractC0751f) obj, (C0761p) obj2, ((C0759n) obj3).f2512a, ((C0760o) obj4).f2513a);
        if (interfaceC0745AMo1387a instanceof InterfaceC0745A.a) {
            Object obj5 = ((InterfaceC0745A.a) interfaceC0745AMo1387a).f2491a;
            C19981l.m26523e(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
            return (Typeface) obj5;
        }
        C1879o c1879o = new C1879o(interfaceC0745AMo1387a, c1868d.f6030j);
        c1868d.f6030j = c1879o;
        Object obj6 = c1879o.f6056c;
        C19981l.m26523e(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
        return (Typeface) obj6;
    }
}
