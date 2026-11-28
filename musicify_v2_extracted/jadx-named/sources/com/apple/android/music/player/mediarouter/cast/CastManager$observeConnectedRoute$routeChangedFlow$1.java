package com.apple.android.music.player.mediarouter.cast;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p190Ij.C2430b;
import p278N4.C3832m;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LPj/t;", "", "<anonymous>", "(LPj/t;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1", m24904f = "CastManager.kt", m24905l = {C13449BR.lineSpacing}, m24906m = "invokeSuspend")
public final class CastManager$observeConnectedRoute$routeChangedFlow$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super Unit>, Continuation<? super Unit>, Object> {
    final /* synthetic */ C3832m $mediaRouter;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CastManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastManager$observeConnectedRoute$routeChangedFlow$1(C3832m c3832m, CastManager castManager, Continuation<? super CastManager$observeConnectedRoute$routeChangedFlow$1> continuation) {
        super(2, continuation);
        this.$mediaRouter = c3832m;
        this.this$0 = castManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(C3832m c3832m, CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1 castManager$observeConnectedRoute$routeChangedFlow$1$callback$1) {
        c3832m.m5890j(castManager$observeConnectedRoute$routeChangedFlow$1$callback$1);
        return Unit.f64582a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CastManager$observeConnectedRoute$routeChangedFlow$1 castManager$observeConnectedRoute$routeChangedFlow$1 = new CastManager$observeConnectedRoute$routeChangedFlow$1(this.$mediaRouter, this.this$0, continuation);
        castManager$observeConnectedRoute$routeChangedFlow$1.L$0 = obj;
        return castManager$observeConnectedRoute$routeChangedFlow$1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super Unit> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((CastManager$observeConnectedRoute$routeChangedFlow$1) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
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
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            final InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.L$0;
            final ?? r10 = new C3832m.a() { // from class: com.apple.android.music.player.mediarouter.cast.CastManager$observeConnectedRoute$routeChangedFlow$1$callback$1
                @Override // p278N4.C3832m.a
                public void onRouteChanged(C3832m router, C3832m.g route) {
                    C19981l.m26525g(router, "router");
                    C19981l.m26525g(route, "route");
                    C2430b.m3835i(interfaceC4694t, Unit.f64582a);
                }
            };
            this.$mediaRouter.m5889a(this.this$0.mediaRouteSelector, r10, 4);
            final C3832m c3832m = this.$mediaRouter;
            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.player.mediarouter.cast.c
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return CastManager$observeConnectedRoute$routeChangedFlow$1.invokeSuspend$lambda$0(c3832m, r10);
                }
            };
            this.label = 1;
            if (C4692r.m6982a(interfaceC4694t, interfaceC21222a, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
