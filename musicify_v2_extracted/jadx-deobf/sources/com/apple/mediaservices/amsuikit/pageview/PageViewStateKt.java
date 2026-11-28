package com.apple.mediaservices.amsuikit.pageview;

import ai.C8537n;
import ai.C8541r;
import android.app.Activity;
import android.content.Context;
import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amsuikit.utils.ContextUtilsKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;
import p169Hj.EnumC2037c;
import p212K.C2991Z0;
import p292Nj.C4075S;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0081@¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015*$\b\u0000\u0010\u0018\"\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00162\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0016¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "createUIDialog", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Landroid/app/Activity;", "awaitActivity", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "LHj/a;", "ACTIVITY_CONTEXT_TIMEOUT", "J", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "PageViewModalState", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageViewStateKt {
    private static final long ACTIVITY_CONTEXT_TIMEOUT;
    private static final String TAG = "PageViewState";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Landroid/app/Activity;", "<anonymous>", "(LNj/G;)Landroid/app/Activity;"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2", m24904f = "PageViewState.kt", m24905l = {336}, m24906m = "invokeSuspend")
    public static final class C159952 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Activity>, Object> {
        final /* synthetic */ PageViewState $this_awaitActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C159952(PageViewState pageViewState, Continuation<? super C159952> continuation) {
            super(2, continuation);
            this.$this_awaitActivity = pageViewState;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C159952(this.$this_awaitActivity, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Activity> continuation) {
            return ((C159952) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            C8541r.m11034b(obj);
            final InterfaceC4871j0<WeakReference<Context>> activityContextHint = this.$this_awaitActivity.getPageViewContext().getActivityContextHint();
            InterfaceC4864g<Activity> interfaceC4864g = new InterfaceC4864g<Activity>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                public static final class AnonymousClass2<T> implements InterfaceC4866h {
                    final /* synthetic */ InterfaceC4866h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1$2", m24904f = "PageViewState.kt", m24905l = {52}, m24906m = "emit")
                    public static final class AnonymousClass1 extends AbstractC18775c {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // gi.AbstractC18773a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4866h interfaceC4866h) {
                        this.$this_unsafeFlow = interfaceC4866h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p355Qj.InterfaceC4866h
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i10 = anonymousClass1.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            C8541r.m11034b(obj2);
                            InterfaceC4866h interfaceC4866h = this.$this_unsafeFlow;
                            Activity activityAwaitActivity$liveActivity = PageViewStateKt.awaitActivity$liveActivity((WeakReference) obj);
                            if (activityAwaitActivity$liveActivity != null) {
                                anonymousClass1.label = 1;
                                if (interfaceC4866h.emit(activityAwaitActivity$liveActivity, anonymousClass1) == enumC18475a) {
                                    return enumC18475a;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj2);
                        }
                        return Unit.f64582a;
                    }
                }

                @Override // p355Qj.InterfaceC4864g
                public Object collect(InterfaceC4866h<? super Activity> interfaceC4866h, Continuation continuation) {
                    Object objCollect = activityContextHint.collect(new AnonymousClass2(interfaceC4866h), continuation);
                    return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
                }
            };
            this.label = 1;
            Object objM16692v = C12947Q0.m16692v(interfaceC4864g, this);
            return objM16692v == enumC18475a ? enumC18475a : objM16692v;
        }
    }

    static {
        int i10 = C2035a.f6615d;
        ACTIVITY_CONTEXT_TIMEOUT = C1710a.m2907u(2, EnumC2037c.SECONDS);
    }

    public static final Object awaitActivity(PageViewState pageViewState, Continuation<? super Activity> continuation) {
        Activity activityAwaitActivity$liveActivity = awaitActivity$liveActivity(pageViewState.getPageViewContext().getActivityContextHint().getValue());
        if (activityAwaitActivity$liveActivity != null) {
            return activityAwaitActivity$liveActivity;
        }
        long j10 = ACTIVITY_CONTEXT_TIMEOUT;
        return C4076S0.m6185d(C4075S.m6181e(j10), new C159952(pageViewState, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Activity awaitActivity$liveActivity(WeakReference<Context> weakReference) {
        Activity activityFindActivity;
        Context context = weakReference.get();
        if (context == null || (activityFindActivity = ContextUtilsKt.findActivity(context)) == null || activityFindActivity.isDestroyed() || activityFindActivity.isFinishing()) {
            return null;
        }
        return activityFindActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PageViewState.Dialog createUIDialog(final DialogRequest dialogRequest, boolean z10, boolean z11, final InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        return new PageViewState.Dialog(dialogRequest, z10, z11, new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.r
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                return PageViewStateKt.createUIDialog$lambda$2(atomicBoolean, interfaceC21233l, dialogRequest, (Expected) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createUIDialog$lambda$2(AtomicBoolean atomicBoolean, InterfaceC21233l interfaceC21233l, DialogRequest dialogRequest, Expected dialogResult) {
        Object error;
        C19981l.m26525g(dialogResult, "dialogResult");
        if (atomicBoolean.getAndSet(true)) {
            return Unit.f64582a;
        }
        Expected map = ExpectedKt.map(dialogResult, new C2991Z0(4));
        if (map instanceof Expected.Success) {
            error = ((Expected.Success) map).getValue();
        } else {
            if (!(map instanceof Expected.Failure)) {
                throw new C8537n();
            }
            ((Expected.Failure) map).getException();
            error = new PageViewResult.Error(new IllegalArgumentException("Dialog closed without valid action:  " + dialogRequest));
        }
        interfaceC21233l.invoke((PageViewResult) error);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PageViewResult.DialogResult createUIDialog$lambda$2$lambda$0(DialogResult it) {
        C19981l.m26525g(it, "it");
        return new PageViewResult.DialogResult(it);
    }
}
