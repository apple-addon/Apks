package N;

import Sb.B3;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import p057cb.Y0;
import p221k8.C5231u1;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12602c;

    public /* synthetic */ e(int i10, int i11, Object obj, Object obj2) {
        this.f12600a = i11;
        this.f12601b = obj;
        this.f12602c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f12600a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((g) this.f12601b).a((d) this.f12602c, interfaceC6988n, o.m(1));
                break;
            case 1:
                Y0.c((String) this.f12601b, (String) this.f12602c, interfaceC6988n, o.m(1));
                break;
            default:
                int iM = o.m(7);
                C5231u1.a((p308oi.l) this.f12601b, (B3) this.f12602c, interfaceC6988n, iM);
                break;
        }
        return Unit.f62964a;
    }
}
