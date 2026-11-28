package Ba;

import Sa.C2149x;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p446w0.F0;
import p446w0.U0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1065d;

    public /* synthetic */ Y(int i10, int i11, Object obj, Object obj2) {
        this.f1062a = i11;
        this.f1064c = obj;
        this.f1065d = obj2;
        this.f1063b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f1065d;
        Object obj4 = this.f1064c;
        int i10 = this.f1063b;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        Integer num = (Integer) obj2;
        switch (this.f1062a) {
            case 0:
                num.getClass();
                ((j0) obj4).f(i10, com.apple.android.music.library3.librarypin.o.m(385), (U.L) obj3, interfaceC6988n);
                break;
            case 1:
                num.intValue();
                int i11 = InternalDebugSettingsFragment.f49374l0;
                ((InternalDebugSettingsFragment) obj4).s1((C2149x) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                break;
            default:
                num.intValue();
                U0.g((F0) obj4, (p466x0.M) obj3, interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ Y(j0 j0Var, U.L l, int i10, int i11) {
        this.f1062a = 0;
        this.f1064c = j0Var;
        this.f1065d = l;
        this.f1063b = i10;
    }
}
