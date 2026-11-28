package p446w0;

import E5.a;
import H0.i;
import S.T0;
import V0.C2558y;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6420h5 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f79213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N4 f79214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f79215c;

    public C6420h5(long j10, N4 n10, String str) {
        this.f79213a = j10;
        this.f79214b = n10;
        this.f79215c = str;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            T0 t9 = C.f78010a;
            long j10 = C2558y.f23311i;
            B bA = C.d((C6464o0) interfaceC6988n2.y(C6478q0.f79637a)).a(j10, this.f79213a, j10, j10);
            N4 n10 = this.f79214b;
            boolean zO = interfaceC6988n2.O(n10);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(n10, 9);
                interfaceC6988n2.t(objA);
            }
            L.c((p308oi.a) objA, null, false, null, bA, null, i.c(521110564, true, new C6413g5(this.f79215c), interfaceC6988n2), interfaceC6988n2, C.ENCODING_PCM_32BIT, 494);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
