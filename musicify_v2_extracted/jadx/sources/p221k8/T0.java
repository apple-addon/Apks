package p221k8;

import Sb.B3;
import U.InterfaceC2404d;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import kotlin.Unit;
import p055c9.b;
import p200j8.C;
import p308oi.a;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T0 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B3<C> f62174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f62175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConcertHubLocationPickerFragment.d f62176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ N8.q f62177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f62178e;

    public T0(B3 b10, l lVar, ConcertHubLocationPickerFragment.d dVar, N8.q qVar, float f10) {
        this.f62174a = b10;
        this.f62175b = lVar;
        this.f62176c = dVar;
        this.f62177d = qVar;
        this.f62178e = f10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(375050492);
            ConcertHubLocationPickerFragment.d dVar = this.f62176c;
            boolean zO = interfaceC6988n2.O(dVar);
            N8.q qVar = this.f62177d;
            boolean zC = zO | interfaceC6988n2.C(qVar);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new b(dVar, 2, qVar);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            C5211n1.a(this.f62174a, this.f62175b, (a) objA, this.f62178e, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
