package com.apple.android.music.player.mediarouter.cast;

import N4.m;
import Pj.t;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LPj/t;", "", "<anonymous>", "(LPj/t;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1", f = "CastManager.kt", l = {BR.lineSpacing}, m = "invokeSuspend")
public final class CastManager$observeConnectedRoute$routeChangedFlow$1 extends p150gi.i implements p<t<? super Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ m $mediaRouter;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CastManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastManager$observeConnectedRoute$routeChangedFlow$1(m mVar, CastManager castManager, Continuation<? super CastManager$observeConnectedRoute$routeChangedFlow$1> continuation) {
        super(2, continuation);
        this.$mediaRouter = mVar;
        this.this$0 = castManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(m mVar, CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1 castManager$observeConnectedRoute$routeChangedFlow$1$callback$1) {
        mVar.j(castManager$observeConnectedRoute$routeChangedFlow$1$callback$1);
        return Unit.f62964a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CastManager$observeConnectedRoute$routeChangedFlow$1 castManager$observeConnectedRoute$routeChangedFlow$1 = new CastManager$observeConnectedRoute$routeChangedFlow$1(this.$mediaRouter, this.this$0, continuation);
        castManager$observeConnectedRoute$routeChangedFlow$1.L$0 = obj;
        return castManager$observeConnectedRoute$routeChangedFlow$1;
    }

    @Override // p308oi.p
    public final Object invoke(t<? super Unit> tVar, Continuation<? super Unit> continuation) {
        return ((CastManager$observeConnectedRoute$routeChangedFlow$1) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [N4.m$a, com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            r.b(obj);
            final t tVar = (t) this.L$0;
            final ?? r10 = new m.a() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1
                @Override // N4.m.a
                public void onRouteChanged(m router, m.g route) {
                    l.g(router, "router");
                    l.g(route, "route");
                    Ij.b.i(tVar, Unit.f62964a);
                }
            };
            this.$mediaRouter.a(this.this$0.mediaRouteSelector, r10, 4);
            final m mVar = this.$mediaRouter;
            p308oi.a aVar2 = new p308oi.a() { // from class: com.apple.android.music.player.mediarouter.cast.c
                @Override // p308oi.a
                public final Object invoke() {
                    return CastManager$observeConnectedRoute$routeChangedFlow$1.invokeSuspend$lambda$0(mVar, r10);
                }
            };
            this.label = 1;
            if (Pj.r.a(tVar, aVar2, this) == aVar) {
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
