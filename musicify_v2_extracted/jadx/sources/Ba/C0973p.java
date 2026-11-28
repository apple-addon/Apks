package Ba;

import java.time.LocalDateTime;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Ba.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0973p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1179d;

    public /* synthetic */ C0973p(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f1176a = i11;
        this.f1177b = obj;
        this.f1178c = obj2;
        this.f1179d = obj3;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f1176a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM = com.apple.android.music.library3.librarypin.o.m(385);
                ((C) this.f1177b).n((String) this.f1178c, (p507z1.X) this.f1179d, interfaceC6988n, iM);
                break;
            default:
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                Sb.U.b((O0.i) this.f1177b, (Sb.V.a) this.f1178c, (LocalDateTime) this.f1179d, interfaceC6988n, iM2);
                break;
        }
        return Unit.f62964a;
    }
}
