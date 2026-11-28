package S;

import com.apple.android.music.library3.LibraryComposeContentFragment;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18839a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18841c;

    public /* synthetic */ r(LibraryComposeContentFragment libraryComposeContentFragment, List list, int i10) {
        this.f18840b = libraryComposeContentFragment;
        this.f18841c = list;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f18841c;
        Object obj4 = this.f18840b;
        switch (this.f18839a) {
            case 0:
                p252m1.N0 n10 = (p252m1.N0) obj;
                O1.a aVar = (O1.a) obj2;
                return ((InterfaceC5434a0) obj4).h(n10, n10.S(Unit.f62964a, new H0.h(-431986394, new C2091t((H0.h) obj3, new C2097w(n10, aVar.f14391a)), true)), aVar.f14391a);
            default:
                ((Integer) obj2).getClass();
                int i10 = LibraryComposeContentFragment.f44381U;
                ((LibraryComposeContentFragment) obj4).v1((List) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ r(InterfaceC5434a0 interfaceC5434a0, H0.h hVar) {
        this.f18840b = interfaceC5434a0;
        this.f18841c = hVar;
    }
}
