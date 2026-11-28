package p429v1;

import J3.C1336f;
import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p447w1.C6561p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", f = "ComposeScrollCaptureCallback.android.kt", l = {90}, m = "invokeSuspend", v = 1)
public final class d extends i implements p<Float, Continuation<? super Float>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ float f77171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f77172c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f77172c = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        d dVar = new d(this.f77172c, continuation);
        dVar.f77171b = ((Number) obj).floatValue();
        return dVar;
    }

    @Override // p308oi.p
    public final Object invoke(Float f10, Continuation<? super Float> continuation) {
        return ((d) create(Float.valueOf(f10.floatValue()), continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f77170a;
        if (i10 == 0) {
            r.b(obj);
            float f10 = this.f77171b;
            a aVar2 = this.f77172c;
            p pVar = (p) p447w1.r.a(aVar2.f77148a.f80189d, C6561p.f80157e);
            if (pVar == null) {
                throw C1336f.a("Required value was null.");
            }
            c cVar = new c((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
            this.f77170a = 1;
            obj = pVar.invoke(cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return new Float(Float.intBitsToFloat((int) (((c) obj).f21743a & 4294967295L)));
    }
}
