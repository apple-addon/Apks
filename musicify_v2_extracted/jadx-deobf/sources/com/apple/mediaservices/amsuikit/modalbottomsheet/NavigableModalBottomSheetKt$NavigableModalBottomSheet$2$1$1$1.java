package com.apple.mediaservices.amsuikit.modalbottomsheet;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2096b0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1", m24904f = "NavigableModalBottomSheet.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModalBottomSheetState.Modal<PageState, R> $modal;
    final /* synthetic */ InterfaceC21222a<Unit> $onClose;
    final /* synthetic */ C2096b0<Boolean> $sheetState;
    final /* synthetic */ ModalBottomSheetState<PageState, R> $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(ModalBottomSheetState.Modal<PageState, R> modal, C2096b0<Boolean> c2096b0, ModalBottomSheetState<PageState, R> modalBottomSheetState, InterfaceC21222a<Unit> interfaceC21222a, Continuation<? super NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1> continuation) {
        super(2, continuation);
        this.$modal = modal;
        this.$sheetState = c2096b0;
        this.$state = modalBottomSheetState;
        this.$onClose = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(this.$modal, this.$sheetState, this.$state, this.$onClose, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        if (this.$modal.isClosing$AMSUIKit_release().getValue().booleanValue() && !((Boolean) this.$sheetState.f6777b.getValue()).booleanValue() && !((Boolean) this.$sheetState.f6778c.getValue()).booleanValue() && this.$state.remove$AMSUIKit_release(this.$modal)) {
            this.$onClose.invoke();
        }
        return Unit.f64582a;
    }
}
