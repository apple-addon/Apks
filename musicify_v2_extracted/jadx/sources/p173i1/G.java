package p173i1;

import S1.r;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends n implements l<MotionEvent, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f59434a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(F f10) {
        super(1);
        this.f59434a = f10;
    }

    @Override // p308oi.l
    public final Unit invoke(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = motionEvent;
        r rVar = this.f59434a.f59424a;
        if (rVar != null) {
            rVar.invoke(motionEvent2);
            return Unit.f62964a;
        }
        kotlin.jvm.internal.l.m("onTouchEvent");
        throw null;
    }
}
