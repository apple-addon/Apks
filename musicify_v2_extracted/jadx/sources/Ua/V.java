package Ua;

import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import kotlin.Unit;
import p242la.B1;
import p456wa.C6703v;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class V implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f22383d;

    public /* synthetic */ V(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f22380a = i11;
        this.f22381b = obj;
        this.f22382c = obj2;
        this.f22383d = obj3;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f22380a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = com.apple.android.music.library3.librarypin.o.m(385);
                X.b((p308oi.a) this.f22381b, (p308oi.a) this.f22382c, (H0.h) this.f22383d, interfaceC6988n, iM);
                break;
            case 1:
                B1.b((Concert) this.f22381b, (O0.i) this.f22382c, (String) this.f22383d, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                C6703v.b((O0.i) this.f22381b, (MusicSummaries) this.f22382c, (p308oi.l) this.f22383d, interfaceC6988n, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
