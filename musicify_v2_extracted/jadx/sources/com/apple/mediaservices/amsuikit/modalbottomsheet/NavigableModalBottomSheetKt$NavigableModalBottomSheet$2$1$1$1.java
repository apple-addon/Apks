package com.apple.mediaservices.amsuikit.modalbottomsheet;

import I.C1230b0;
import Nj.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.modalbottomsheet.NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1", f = "NavigableModalBottomSheet.kt", l = {}, m = "invokeSuspend")
public final class NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1 extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
    final /* synthetic */ ModalBottomSheetState.Modal<PageState, R> $modal;
    final /* synthetic */ p308oi.a<Unit> $onClose;
    final /* synthetic */ C1230b0<Boolean> $sheetState;
    final /* synthetic */ ModalBottomSheetState<PageState, R> $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(ModalBottomSheetState.Modal<PageState, R> modal, C1230b0<Boolean> c1230b0, ModalBottomSheetState<PageState, R> modalBottomSheetState, p308oi.a<Unit> aVar, Continuation<? super NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1> continuation) {
        super(2, continuation);
        this.$modal = modal;
        this.$sheetState = c1230b0;
        this.$state = modalBottomSheetState;
        this.$onClose = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1(this.$modal, this.$sheetState, this.$state, this.$onClose, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((NavigableModalBottomSheetKt$NavigableModalBottomSheet$2$1$1$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        if (this.$modal.isClosing$AMSUIKit_release().getValue().booleanValue() && !((Boolean) this.$sheetState.f6712b.getValue()).booleanValue() && !((Boolean) this.$sheetState.f6713c.getValue()).booleanValue() && this.$state.remove$AMSUIKit_release(this.$modal)) {
            this.$onClose.invoke();
        }
        return Unit.f62964a;
    }
}
