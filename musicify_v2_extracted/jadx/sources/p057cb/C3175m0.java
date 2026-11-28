package p057cb;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.concerts.x;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: cb.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3175m0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37072c;

    public /* synthetic */ C3175m0(int i10, int i11, Object obj, Object obj2) {
        this.f37070a = i11;
        this.f37071b = obj;
        this.f37072c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f37072c;
        Object obj4 = this.f37071b;
        int i10 = this.f37070a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C3177n0.b((String) obj4, (String) obj3, interfaceC6988n, o.m(1));
                break;
            default:
                int i11 = ConcertHubRoomFragment.f42801e;
                ((ConcertHubRoomFragment) obj4).t1((x) obj3, interfaceC6988n, o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
