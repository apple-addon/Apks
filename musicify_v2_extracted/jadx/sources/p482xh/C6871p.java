package p482xh;

import O.C1743c0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.q;

/* JADX INFO: renamed from: xh.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$draggableState$1$drag$2", f = "AnchoredDraggable.kt", l = {BR.menuAction}, m = "invokeSuspend")
public final class C6871p extends i implements q<InterfaceC6857b, Y<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6870o.c f84087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1743c0 f84088c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6871p(C6870o.c cVar, C1743c0 c1743c0, Continuation continuation) {
        super(3, continuation);
        this.f84087b = cVar;
        this.f84088c = c1743c0;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC6857b interfaceC6857b, Y<Object> y10, Continuation<? super Unit> continuation) {
        C1743c0 c1743c0 = this.f84088c;
        return new C6871p(this.f84087b, c1743c0, continuation).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f84086a;
        if (i10 == 0) {
            r.b(obj);
            C6870o.c.a aVar2 = this.f84087b.f84081a;
            this.f84086a = 1;
            if (this.f84088c.invoke(aVar2, this) == aVar) {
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
