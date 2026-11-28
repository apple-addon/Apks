package p172i0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2", f = "BasicTextContextMenuProvider.kt", l = {130}, m = "invokeSuspend", v = 1)
public final class d extends i implements l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f59399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.a f59400c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, c.a aVar, Continuation<? super d> continuation) {
        super(1, continuation);
        this.f59399b = cVar;
        this.f59400c = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new d(this.f59399b, this.f59400c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((d) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        c.a aVar = this.f59400c;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i10 = this.f59398a;
        c cVar = this.f59399b;
        try {
            if (i10 == 0) {
                r.b(obj);
                cVar.f59395c.setValue(aVar);
                this.f59398a = 1;
                Object objF = aVar.f59397b.F(this);
                if (objF != aVar2) {
                    objF = Unit.f62964a;
                }
                if (objF == aVar2) {
                    return aVar2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            cVar.f59395c.setValue(null);
            return Unit.f62964a;
        } catch (Throwable th2) {
            cVar.f59395c.setValue(null);
            throw th2;
        }
    }
}
