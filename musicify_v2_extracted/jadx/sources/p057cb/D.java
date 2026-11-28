package p057cb;

import O0.i;
import V0.C2558y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.model.SocialProfileStatus;
import kotlin.Unit;
import p308oi.a;
import p308oi.p;
import p383sc.y;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class D implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36683a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36686d;

    public /* synthetic */ D(int i10, C2558y c2558y, i iVar, int i11) {
        this.f36685c = i10;
        this.f36686d = c2558y;
        this.f36684b = iVar;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f36683a) {
            case 0:
                num.intValue();
                L.c((SocialProfileStatus) this.f36686d, (a) this.f36684b, interfaceC6988n, o.m(this.f36685c | 1));
                break;
            case 1:
                num.getClass();
                C3194w0.c(o.m(this.f36685c | 1), (i) this.f36686d, (a) this.f36684b, interfaceC6988n);
                break;
            default:
                num.getClass();
                int iM = o.m(7);
                y.e(this.f36685c, (C2558y) this.f36686d, (i) this.f36684b, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ D(SocialProfileStatus socialProfileStatus, a aVar, int i10) {
        this.f36686d = socialProfileStatus;
        this.f36684b = aVar;
        this.f36685c = i10;
    }

    public /* synthetic */ D(a aVar, i iVar, int i10) {
        this.f36684b = aVar;
        this.f36686d = iVar;
        this.f36685c = i10;
    }
}
