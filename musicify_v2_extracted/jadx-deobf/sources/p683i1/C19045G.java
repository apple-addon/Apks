package p683i1;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p379S1.C5715r;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: i1.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19045G extends AbstractC19983n implements InterfaceC21233l<MotionEvent, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19044F f60996a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19045G(C19044F c19044f) {
        super(1);
        this.f60996a = c19044f;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        C5715r c5715r = this.f60996a.f60986a;
        if (c5715r != null) {
            c5715r.invoke(motionEvent2);
            return Unit.f64582a;
        }
        C19981l.m26531m("onTouchEvent");
        throw null;
    }
}
