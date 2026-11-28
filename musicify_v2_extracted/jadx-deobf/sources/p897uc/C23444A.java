package p897uc;

import android.graphics.Bitmap;
import kotlin.Unit;
import p480X2.C7593D;
import p480X2.C7598a;
import p480X2.C7602e;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p797oc.C21181b;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23444A implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f78285a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78286b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f78287c;

    public C23444A(Bitmap bitmap, int i10, String str) {
        float f10 = C21181b.f69006a;
        this.f78285a = bitmap;
        this.f78286b = i10;
        this.f78287c = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            Bitmap bitmap = this.f78285a;
            C7593D.m10093a(bitmap != null ? new C7602e(bitmap) : new C7598a(this.f78286b), this.f78287c, C18637B.m24772e(InterfaceC7616s.a.f25880a, C21181b.f68997R), 0, null, interfaceC25604n2, 0, 16);
        }
        return Unit.f64582a;
    }
}
