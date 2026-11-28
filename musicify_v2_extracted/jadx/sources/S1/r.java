package S1;

import android.view.MotionEvent;
import android.view.ViewGroup;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f19077b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(ViewGroup viewGroup, int i10) {
        super(1);
        this.f19076a = i10;
        this.f19077b = viewGroup;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.f19076a) {
            case 0:
                p252m1.A aE = ((p252m1.A) obj).E();
                kotlin.jvm.internal.l.d(aE);
                ((L) this.f19077b).n(aE);
                return Unit.f62964a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                R1.s sVar = (R1.s) this.f19077b;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = sVar.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = sVar.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
