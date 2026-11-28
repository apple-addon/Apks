package F7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$3", f = "CollectionLibraryStateMachine.kt", l = {}, m = "invokeSuspend")
public final class F extends p150gi.i implements p308oi.p<LibraryAttributes, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f3973a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(x xVar, Continuation<? super F> continuation) {
        super(2, continuation);
        this.f3973a = xVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F(this.f3973a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(LibraryAttributes libraryAttributes, Continuation<? super Unit> continuation) {
        return ((F) create(libraryAttributes, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean zC;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        D7.d dVar = ((B7.i) this.f3973a.f4033h.getValue()).f962d;
        if (!this.f3973a.l && dVar == null) {
            x xVar = this.f3973a;
            E7.g gVar = xVar.f4028c;
            MediaEntity mediaEntityCurrentContainer = xVar.f4027b.currentContainer();
            int iLaunchMode = this.f3973a.f4027b.launchMode();
            gVar.getClass();
            xVar.h(E7.g.c(mediaEntityCurrentContainer, iLaunchMode));
        }
        this.f3973a.e();
        if (dVar != null) {
            x xVar2 = this.f3973a;
            B7.h hVar = ((B7.i) xVar2.f4033h.getValue()).f960b;
            if (dVar.equals(D7.d.a.f2681a)) {
                if (kotlin.jvm.internal.l.c(hVar, B7.h.e.f958a)) {
                    zC = false;
                } else {
                    zC = true;
                }
            } else if (dVar.equals(D7.d.C0028d.f2684a)) {
                zC = kotlin.jvm.internal.l.c(hVar, B7.h.e.f958a);
            } else if (dVar.equals(D7.d.b.f2682a)) {
                if (kotlin.jvm.internal.l.c(hVar, B7.h.b.f955a) || kotlin.jvm.internal.l.c(hVar, B7.h.a.f954a)) {
                    zC = true;
                } else {
                    zC = false;
                }
            } else {
                if (!dVar.equals(D7.d.c.f2683a)) {
                    throw new p020ai.n();
                }
                zC = kotlin.jvm.internal.l.c(hVar, B7.h.c.f956a);
            }
            if (zC) {
                xVar2.g(dVar);
                xVar2.e();
            }
        }
        return Unit.f62964a;
    }
}
