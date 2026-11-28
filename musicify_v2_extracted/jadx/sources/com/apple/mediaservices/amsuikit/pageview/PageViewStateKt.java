package com.apple.mediaservices.amsuikit.pageview;

import Gj.C1149a;
import K.Z0;
import Nj.G;
import Nj.S;
import Nj.S0;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import android.app.Activity;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amsuikit.utils.ContextUtilsKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fH\u0081@¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015*$\b\u0000\u0010\u0018\"\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u00162\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00060\u0016¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "createUIDialog", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Landroid/app/Activity;", "awaitActivity", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "LHj/a;", "ACTIVITY_CONTEXT_TIMEOUT", "J", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "PageViewModalState", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PageViewStateKt {
    private static final long ACTIVITY_CONTEXT_TIMEOUT;
    private static final String TAG = "PageViewState";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Landroid/app/Activity;", "<anonymous>", "(LNj/G;)Landroid/app/Activity;"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2", f = "PageViewState.kt", l = {336}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<G, Continuation<? super Activity>, Object> {
        final /* synthetic */ PageViewState $this_awaitActivity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PageViewState pageViewState, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_awaitActivity = pageViewState;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_awaitActivity, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Activity> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            p020ai.r.b(obj);
            final j0<WeakReference<Context>> activityContextHint = this.$this_awaitActivity.getPageViewContext().getActivityContextHint();
            InterfaceC1832g<Activity> interfaceC1832g = new InterfaceC1832g<Activity>() { // from class: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements InterfaceC1833h {
                    final /* synthetic */ InterfaceC1833h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.PageViewStateKt$awaitActivity$2$invokeSuspend$$inlined$mapNotNull$1$2", f = "PageViewState.kt", l = {52}, m = "emit")
                    public static final class AnonymousClass1 extends p150gi.c {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // p150gi.a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC1833h interfaceC1833h) {
                        this.$this_unsafeFlow = interfaceC1833h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // Qj.InterfaceC1833h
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
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            p020ai.r.b(obj2);
                            InterfaceC1833h interfaceC1833h = this.$this_unsafeFlow;
                            Activity activityAwaitActivity$liveActivity = PageViewStateKt.awaitActivity$liveActivity((WeakReference) obj);
                            if (activityAwaitActivity$liveActivity != null) {
                                anonymousClass1.label = 1;
                                if (interfaceC1833h.emit(activityAwaitActivity$liveActivity, anonymousClass1) == aVar) {
                                    return aVar;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj2);
                        }
                        return Unit.f62964a;
                    }
                }

                @Override // Qj.InterfaceC1832g
                public Object collect(InterfaceC1833h<? super Activity> interfaceC1833h, Continuation continuation) {
                    Object objCollect = activityContextHint.collect(new AnonymousClass2(interfaceC1833h), continuation);
                    return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
                }
            };
            this.label = 1;
            Object objV = Q0.v(interfaceC1832g, this);
            return objV == aVar ? aVar : objV;
        }
    }

    static {
        int i10 = Hj.a.f6551d;
        ACTIVITY_CONTEXT_TIMEOUT = C1149a.u(2, Hj.c.SECONDS);
    }

    public static final Object awaitActivity(PageViewState pageViewState, Continuation<? super Activity> continuation) {
        Activity activityAwaitActivity$liveActivity = awaitActivity$liveActivity(pageViewState.getPageViewContext().getActivityContextHint().getValue());
        if (activityAwaitActivity$liveActivity != null) {
            return activityAwaitActivity$liveActivity;
        }
        long j10 = ACTIVITY_CONTEXT_TIMEOUT;
        return S0.d(S.e(j10), new AnonymousClass2(pageViewState, null), continuation);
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
    public static final PageViewState.Dialog createUIDialog(final DialogRequest dialogRequest, boolean z10, boolean z11, final p308oi.l<? super PageViewResult, Unit> lVar) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        return new PageViewState.Dialog(dialogRequest, z10, z11, new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.r
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                return PageViewStateKt.createUIDialog$lambda$2(atomicBoolean, lVar, dialogRequest, (Expected) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createUIDialog$lambda$2(AtomicBoolean atomicBoolean, p308oi.l lVar, DialogRequest dialogRequest, Expected dialogResult) {
        Object error;
        kotlin.jvm.internal.l.g(dialogResult, "dialogResult");
        if (atomicBoolean.getAndSet(true)) {
            return Unit.f62964a;
        }
        Expected map = ExpectedKt.map(dialogResult, new Z0(4));
        if (map instanceof Expected.Success) {
            error = ((Expected.Success) map).getValue();
        } else {
            if (!(map instanceof Expected.Failure)) {
                throw new p020ai.n();
            }
            ((Expected.Failure) map).getException();
            error = new PageViewResult.Error(new IllegalArgumentException("Dialog closed without valid action:  " + dialogRequest));
        }
        lVar.invoke((PageViewResult) error);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PageViewResult.DialogResult createUIDialog$lambda$2$lambda$0(DialogResult it) {
        kotlin.jvm.internal.l.g(it, "it");
        return new PageViewResult.DialogResult(it);
    }
}
