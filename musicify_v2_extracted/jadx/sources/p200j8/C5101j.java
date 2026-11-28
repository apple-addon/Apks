package p200j8;

import H0.h;
import H0.i;
import S.R0;
import W.w0;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.concerts.x;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.p;
import p331q0.g1;
import p331q0.h1;
import p331q0.i1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: j8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5101j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60314a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f60315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f60316c;

    public /* synthetic */ C5101j(R0 r10, h hVar) {
        this.f60315b = r10;
        this.f60316c = hVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f60315b;
        Object obj4 = this.f60316c;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f60314a) {
            case 0:
                num.getClass();
                int i10 = ConcertHubRoomFragment.f42801e;
                ((ConcertHubRoomFragment) obj3).t1((x) obj4, interfaceC6988n, o.m(1));
                break;
            default:
                int iIntValue = num.intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    g1.a(((h1) interfaceC6988n.y(i1.f69200b)).f69191k, i.c(165539859, true, new w0((R0) obj3, (h) obj4), interfaceC6988n), interfaceC6988n, 48);
                } else {
                    interfaceC6988n.I();
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C5101j(ConcertHubRoomFragment concertHubRoomFragment, x xVar, int i10) {
        this.f60315b = concertHubRoomFragment;
        this.f60316c = xVar;
    }
}
