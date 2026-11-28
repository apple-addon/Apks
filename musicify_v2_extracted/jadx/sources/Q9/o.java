package Q9;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15774c;

    public /* synthetic */ o(int i10, int i11, Object obj, Object obj2) {
        this.f15772a = i11;
        this.f15773b = obj;
        this.f15774c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f15774c;
        Object obj4 = this.f15773b;
        switch (this.f15772a) {
            case 0:
                ((Integer) obj2).getClass();
                q.b(com.apple.android.music.library3.librarypin.o.m(1), (O0.i) obj3, (List) obj4, (InterfaceC6988n) obj);
                break;
            case 1:
                FullWidthAlphaGradientFlexboxLayout.a[] maskSet = (FullWidthAlphaGradientFlexboxLayout.a[]) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                kotlin.jvm.internal.l.g(maskSet, "maskSet");
                for (FullWidthAlphaGradientFlexboxLayout.a aVar : maskSet) {
                    int i10 = aVar.f42331c;
                    Integer num = (Integer) obj4;
                    if (num == null || i10 != num.intValue()) {
                        aVar.b((int[]) obj3, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int i11 = RadioScheduleFragment.f48281d;
                ((RadioScheduleFragment) obj4).t1((com.apple.android.music.radio3.e) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ o(Integer num, int[] iArr) {
        this.f15772a = 1;
        this.f15773b = num;
        this.f15774c = iArr;
    }
}
