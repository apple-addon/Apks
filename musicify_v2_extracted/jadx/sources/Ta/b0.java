package Ta;

import com.apple.android.music.library3.i1;
import kotlin.Unit;
import p057cb.C3181p0;
import p268mh.C5525w;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21274c;

    public /* synthetic */ b0(int i10, int i11, Object obj, Object obj2) {
        this.f21272a = i11;
        this.f21273b = obj;
        this.f21274c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f21273b;
        Object obj4 = this.f21274c;
        int i10 = this.f21272a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                j0.d((p308oi.a) obj3, (p308oi.a) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 1:
                C3181p0.a((String) obj3, (String) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 2:
                i1.a((C5525w) obj4, (p308oi.a) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            default:
                com.apple.android.music.widget.charts.a aVar = (com.apple.android.music.widget.charts.a) obj3;
                aVar.f1((String) obj4, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ b0(C5525w c5525w, p308oi.a aVar, int i10) {
        this.f21272a = 2;
        this.f21274c = c5525w;
        this.f21273b = aVar;
    }
}
