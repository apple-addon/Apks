package p331q0;

import O.C1743c0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.q;

/* JADX INFO: renamed from: q0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {BR.maskCornerRadiusTop}, m = "invokeSuspend", v = 1)
public final class C5761h extends i implements q<InterfaceC5749b, J<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5763i f69178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1743c0 f69179c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5761h(C5763i c5763i, C1743c0 c1743c0, Continuation continuation) {
        super(3, continuation);
        this.f69178b = c5763i;
        this.f69179c = c1743c0;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC5749b interfaceC5749b, J<Object> j10, Continuation<? super Unit> continuation) {
        C1743c0 c1743c0 = this.f69179c;
        return new C5761h(this.f69178b, c1743c0, continuation).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f69177a;
        if (i10 == 0) {
            r.b(obj);
            C5763i.a aVar2 = this.f69178b.f69193a;
            this.f69177a = 1;
            if (this.f69179c.invoke(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
