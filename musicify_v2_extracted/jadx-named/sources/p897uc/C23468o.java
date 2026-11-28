package p897uc;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p480X2.C7593D;
import p480X2.C7598a;
import p480X2.C7602e;
import p480X2.InterfaceC7594E;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p651g3.C18637B;
import p651g3.C18639D;
import p651g3.C18650j;
import p651g3.InterfaceC18651k;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23468o implements InterfaceC21238q<InterfaceC18651k, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f78404a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78405b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78406c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f78407d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f78408e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f78409f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f78410g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C7900e f78411h;

    public C23468o(Bitmap bitmap, int i10, String str, String str2, String str3, String str4, boolean z10, C7900e c7900e) {
        this.f78404a = bitmap;
        this.f78405b = i10;
        this.f78406c = str;
        this.f78407d = str2;
        this.f78408e = str3;
        this.f78409f = str4;
        this.f78410g = z10;
        this.f78411h = c7900e;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18651k interfaceC18651k, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18651k Column = interfaceC18651k;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Column, "$this$Column");
        Bitmap bitmap = this.f78404a;
        InterfaceC7594E c7602e = bitmap != null ? new C7602e(bitmap) : new C7598a(this.f78405b);
        InterfaceC7616s.a aVar = InterfaceC7616s.a.f25880a;
        C7593D.m10093a(c7602e, this.f78406c, Column.mo24783a(C18637B.m24774g(aVar)), 1, null, interfaceC25604n2, 0, 16);
        C18639D.m24776a(C18637B.m24771d(aVar, C21181b.f69003X), interfaceC25604n2, 0);
        C18650j.m24782a(C18637B.m24774g(aVar), 0, 1, C1853i.m3073c(1762653642, true, new C23467n(this.f78407d, this.f78408e, this.f78409f, this.f78410g, this.f78411h), interfaceC25604n2), interfaceC25604n2, 3072, 2);
        return Unit.f64582a;
    }
}
