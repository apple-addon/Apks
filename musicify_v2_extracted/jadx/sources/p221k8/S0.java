package p221k8;

import U.InterfaceC2404d;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import kotlin.Unit;
import p200j8.C;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f62169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f62170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConcertHubLocationPickerFragment.c f62171c;

    public S0(ConcertHubLocationPickerFragment.c cVar, C c10, l lVar) {
        this.f62169a = lVar;
        this.f62170b = c10;
        this.f62171c = cVar;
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
            C5196i1.c(this.f62169a, this.f62170b, this.f62171c, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
