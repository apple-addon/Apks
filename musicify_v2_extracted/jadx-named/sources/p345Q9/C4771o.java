package p345Q9;

import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.radio3.InterfaceC14297e;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Q9.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4771o implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15968a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15969b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15970c;

    public /* synthetic */ C4771o(int i10, int i11, Object obj, Object obj2) {
        this.f15968a = i11;
        this.f15969b = obj;
        this.f15970c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f15970c;
        Object obj4 = this.f15969b;
        switch (this.f15968a) {
            case 0:
                ((Integer) obj2).getClass();
                C4773q.m7046b(C13017o.m16738m(1), (InterfaceC4280i) obj3, (List) obj4, (InterfaceC25604n) obj);
                break;
            case 1:
                FullWidthAlphaGradientFlexboxLayout.C12077a[] maskSet = (FullWidthAlphaGradientFlexboxLayout.C12077a[]) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                C19981l.m26525g(maskSet, "maskSet");
                for (FullWidthAlphaGradientFlexboxLayout.C12077a c12077a : maskSet) {
                    int i10 = c12077a.f43529c;
                    Integer num = (Integer) obj4;
                    if (num == null || i10 != num.intValue()) {
                        c12077a.m16140b((int[]) obj3, null, Float.valueOf(zBooleanValue ? 1.0f : 0.0f));
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int i11 = RadioScheduleFragment.f49582d;
                ((RadioScheduleFragment) obj4).m17706t1((InterfaceC14297e) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C4771o(Integer num, int[] iArr) {
        this.f15968a = 1;
        this.f15969b = num;
        this.f15970c = iArr;
    }
}
