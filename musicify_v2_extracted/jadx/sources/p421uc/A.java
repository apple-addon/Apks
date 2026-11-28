package p421uc;

import X2.C2699a;
import X2.C2703e;
import X2.D;
import X2.s;
import android.graphics.Bitmap;
import kotlin.Unit;
import p135g3.B;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f76536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76538c;

    public A(Bitmap bitmap, int i10, String str) {
        float f10 = b.f67331a;
        this.f76536a = bitmap;
        this.f76537b = i10;
        this.f76538c = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Bitmap bitmap = this.f76536a;
            D.a(bitmap != null ? new C2703e(bitmap) : new C2699a(this.f76537b), this.f76538c, B.e(s.a.f25535a, b.f67322R), 0, null, interfaceC6988n2, 0, 16);
        }
        return Unit.f62964a;
    }
}
