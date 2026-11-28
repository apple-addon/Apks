package p221k8;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import kotlin.Unit;
import p200j8.C;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: k8.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5193h1 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f62368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<C, Unit> f62369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConcertHubLocationPickerFragment.c f62370c;

    public C5193h1(ConcertHubLocationPickerFragment.c cVar, C c10, l lVar) {
        this.f62368a = c10;
        this.f62369b = lVar;
        this.f62370c = cVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C c10 = this.f62368a;
            if (c10 != null) {
                interfaceC6988n2.P(-1134425254);
                C5196i1.b(c10, this.f62369b, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1134317684);
                C5196i1.a(this.f62370c, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
