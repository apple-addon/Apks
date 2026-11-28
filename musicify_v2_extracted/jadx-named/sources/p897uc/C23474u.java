package p897uc;

import android.graphics.Bitmap;
import kotlin.Unit;
import p480X2.C7593D;
import p480X2.C7598a;
import p480X2.C7602e;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23474u implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bitmap f78439a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f78440b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f78441c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f78442d;

    public C23474u(Bitmap bitmap, int i10, float f10, String str) {
        this.f78439a = bitmap;
        this.f78440b = i10;
        this.f78441c = f10;
        this.f78442d = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            Bitmap bitmap = this.f78439a;
            C7593D.m10093a(bitmap != null ? new C7602e(bitmap) : new C7598a(this.f78440b), this.f78442d, C18637B.m24772e(InterfaceC7616s.a.f25880a, this.f78441c), 0, null, interfaceC25604n2, 0, 16);
        }
        return Unit.f64582a;
    }
}
