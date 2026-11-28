package p172i0;

import O0.i;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.Concert;
import kotlin.Unit;
import p242la.f2;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f59391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f59392c;

    public /* synthetic */ b(int i10, int i11, Object obj, Object obj2) {
        this.f59390a = i11;
        this.f59391b = obj;
        this.f59392c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f59390a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((c) this.f59391b).b((a) this.f59392c, interfaceC6988n, o.m(7));
                break;
            default:
                f2.a((Concert) this.f59391b, (i) this.f59392c, interfaceC6988n, o.m(1));
                break;
        }
        return Unit.f62964a;
    }
}
