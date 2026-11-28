package Yb;

import Nj.C1699g;
import Nj.G;
import Qj.i0;
import Qj.q0;
import Rb.n;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.ui.fragment.ComposeHostViewModel;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.ui.modal.O0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.m;
import p020ai.r;
import p308oi.p;
import p312p1.i1;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0010H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010(\u001a\u00020\u00102\b\b\u0001\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b*\u0010+R \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006?²\u0006\f\u0010=\u001a\u00020<8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, d2 = {"LYb/f;", "Lcom/apple/android/music/common/BaseActivityFragment;", "", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/apple/android/music/ui/modal/O0;", "values", "", "showModalBottomSheet", "(Lcom/apple/android/music/ui/modal/O0;)V", "Lkotlin/Function0;", "onDismiss", "dismissModalBottomSheet", "(Loi/a;)V", "Lcom/apple/android/music/ui/modal/a;", "showAlertDialog", "(Lcom/apple/android/music/ui/modal/a;)V", "dismissAlertDialog", "PageContent", "(Lz0/n;I)V", "", "isDarkTheme", "(Lz0/n;I)Z", "scrollToTop", "Lcom/apple/android/music/common/I0$b;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "", "targetViewId", "", "percentage", "onTitleViewScrolled", "(IF)V", "showModalSheet", "()Lcom/apple/android/music/ui/modal/O0;", "LQj/i0;", "scrollToTopSignal", "LQj/i0;", "getScrollToTopSignal", "()LQj/i0;", "Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "fragmentViewModel$delegate", "Lai/k;", "getFragmentViewModel", "()Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "fragmentViewModel", "LY7/b;", "motionManagerRegistry", "LY7/b;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/player/a;", "playbackState", "composeBannerEnabled", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class f extends BaseActivityFragment {
    public static final int $stable = 8;
    private static final String TAG = "f";

    /* JADX INFO: renamed from: fragmentViewModel$delegate, reason: from kotlin metadata */
    private final k fragmentViewModel;
    private final Y7.b motionManagerRegistry;
    private final i0<Unit> scrollToTopSignal = q0.b(0, 0, null, 7);

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(C3890e.f46365g, interfaceC6988n2);
                E1 e10 = n.f17012g;
                f fVar = f.this;
                F.b(new P0[]{e10.b(fVar), n.f17014i.b(fVar), n.f17015j.b(fVar.motionManagerRegistry), n.f17017m.b(fVar.m10getScrollToTopSignal()), n.f17016k.b((C3882a) interfaceC7000t0C.getValue())}, H0.i.c(-762104583, true, new Yb.h(fVar), interfaceC6988n2), interfaceC6988n2, 56);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.fragment.ComposeHostFragment$scrollToTop$1", f = "ComposeHostFragment.kt", l = {BR.isLaunchAsLibraryItem}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26930a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f26930a;
            if (i10 == 0) {
                r.b(obj);
                i0<Unit> i0VarM10getScrollToTopSignal = f.this.m10getScrollToTopSignal();
                Unit unit = Unit.f62964a;
                this.f26930a = 1;
                if (i0VarM10getScrollToTopSignal.emit(unit, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return f.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f26933a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f26933a = dVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f26933a.invoke();
        }
    }

    /* JADX INFO: renamed from: Yb.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0297f extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f26934a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0297f(k kVar) {
            super(0);
            this.f26934a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f26934a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f26935a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.f26935a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f26935a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f26937b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f26937b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f26937b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = f.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public f() {
        k kVarA = p020ai.l.a(m.NONE, new e(new d()));
        this.fragmentViewModel = a0.a(this, kotlin.jvm.internal.G.f62970a.b(ComposeHostViewModel.class), new C0297f(kVarA), new g(kVarA), new h(kVarA));
        this.motionManagerRegistry = new Y7.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void dismissModalBottomSheet$default(f fVar, p308oi.a aVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissModalBottomSheet");
        }
        if ((i10 & 1) != 0) {
            aVar = new Rb.l(3);
        }
        fVar.dismissModalBottomSheet(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeHostViewModel getFragmentViewModel() {
        return (ComposeHostViewModel) this.fragmentViewModel.getValue();
    }

    public abstract void PageContent(InterfaceC6988n interfaceC6988n, int i10);

    public final void dismissAlertDialog() {
        getFragmentViewModel().setShowAlertDialog(null);
    }

    public final void dismissModalBottomSheet(p308oi.a<Unit> onDismiss) {
        l.g(onDismiss, "onDismiss");
        getFragmentViewModel().setShowBottomSheet(null);
        onDismiss.invoke();
    }

    public boolean isDarkTheme(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1371289234);
        boolean zM = B3.h.m(interfaceC6988n);
        interfaceC6988n.J();
        return zM;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        Context contextRequireContext = requireContext();
        l.f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(new H0.h(1721913785, new b(), true));
        return composeView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public void scrollToTop() {
        C1699g.c(E.a.g(this), null, null, new c(null), 3);
    }

    public final void showAlertDialog(C4086a values) {
        getFragmentViewModel().setShowAlertDialog(values);
    }

    public final void showModalBottomSheet(O0 values) {
        getFragmentViewModel().setShowBottomSheet(values);
    }

    public final O0 showModalSheet() {
        return getFragmentViewModel().getShowBottomSheet();
    }

    /* JADX INFO: renamed from: getScrollToTopSignal, reason: merged with bridge method [inline-methods] */
    public i0<Unit> m10getScrollToTopSignal() {
        return this.scrollToTopSignal;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public I0.b getCallback() {
        return this;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.I0.b
    public void onTitleViewScrolled(int targetViewId, float percentage) {
    }
}
