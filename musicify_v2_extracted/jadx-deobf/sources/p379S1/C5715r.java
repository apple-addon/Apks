package p379S1;

import android.view.MotionEvent;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p358R1.C4940s;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5715r extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19321a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f19322b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5715r(ViewGroup viewGroup, int i10) {
        super(1);
        this.f19321a = i10;
        this.f19322b = viewGroup;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean zDispatchTouchEvent;
        switch (this.f19321a) {
            case 0:
                InterfaceC20458A interfaceC20458AMo26992E = ((InterfaceC20458A) obj).mo26992E();
                C19981l.m26522d(interfaceC20458AMo26992E);
                ((C5688L) this.f19322b).m8284n(interfaceC20458AMo26992E);
                return Unit.f64582a;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                C4940s c4940s = (C4940s) this.f19322b;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = c4940s.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = c4940s.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
