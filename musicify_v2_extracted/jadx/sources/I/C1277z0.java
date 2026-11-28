package I;

import com.apple.android.music.connect.fragments.ReportConcernFragment;
import kotlin.Unit;
import p493y7.C6918o;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: I.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1277z0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6946d;

    public /* synthetic */ C1277z0(int i10, int i11, Object obj, Object obj2) {
        this.f6943a = i11;
        this.f6945c = obj;
        this.f6946d = obj2;
        this.f6944b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f6946d;
        Object obj4 = this.f6945c;
        int i10 = this.f6944b;
        int i11 = this.f6943a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).intValue();
        switch (i11) {
            case 0:
                ((C0) obj4).a(obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                break;
            case 1:
                int i12 = ReportConcernFragment.f42932c;
                ((ReportConcernFragment) obj4).s1((p240l8.b) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                break;
            default:
                C6918o.a((U.L) obj4, (Wb.s) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                break;
        }
        return Unit.f62964a;
    }
}
