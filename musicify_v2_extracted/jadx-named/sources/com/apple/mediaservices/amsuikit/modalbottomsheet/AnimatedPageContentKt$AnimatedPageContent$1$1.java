package com.apple.mediaservices.amsuikit.modalbottomsheet;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2046C0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt$AnimatedPageContent$1$1", m24904f = "AnimatedPageContent.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class AnimatedPageContentKt$AnimatedPageContent$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC21233l<PageState, Unit> $onCurrentStateChange;
    final /* synthetic */ C2046C0<PageState> $transition;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnimatedPageContentKt$AnimatedPageContent$1$1(InterfaceC21233l<? super PageState, Unit> interfaceC21233l, C2046C0<PageState> c2046c0, Continuation<? super AnimatedPageContentKt$AnimatedPageContent$1$1> continuation) {
        super(2, continuation);
        this.$onCurrentStateChange = interfaceC21233l;
        this.$transition = c2046c0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnimatedPageContentKt$AnimatedPageContent$1$1(this.$onCurrentStateChange, this.$transition, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((AnimatedPageContentKt$AnimatedPageContent$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        this.$onCurrentStateChange.invoke(this.$transition.f6622a.f6777b.getValue());
        return Unit.f64582a;
    }
}
