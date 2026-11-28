package p508Yb;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.p586ui.fragment.ComposeHostViewModel;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.player.C13653e;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p087E.C0911a;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4869i0;
import p368Rb.C5066l;
import p368Rb.C5068n;
import p505Y7.C7943b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Yb.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001;B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0010H'¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010(\u001a\u00020\u00102\b\b\u0001\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b*\u0010+R \u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001b\u00106\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006?²\u0006\f\u0010=\u001a\u00020<8\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, m26487d2 = {"LYb/f;", "Lcom/apple/android/music/common/BaseActivityFragment;", "", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lcom/apple/android/music/ui/modal/O0;", "values", "", "showModalBottomSheet", "(Lcom/apple/android/music/ui/modal/O0;)V", "Lkotlin/Function0;", "onDismiss", "dismissModalBottomSheet", "(Loi/a;)V", "Lcom/apple/android/music/ui/modal/a;", "showAlertDialog", "(Lcom/apple/android/music/ui/modal/a;)V", "dismissAlertDialog", "PageContent", "(Lz0/n;I)V", "", "isDarkTheme", "(Lz0/n;I)Z", "scrollToTop", "Lcom/apple/android/music/common/I0$b;", "getCallback", "()Lcom/apple/android/music/common/I0$b;", "", "targetViewId", "", "percentage", "onTitleViewScrolled", "(IF)V", "showModalSheet", "()Lcom/apple/android/music/ui/modal/O0;", "LQj/i0;", "scrollToTopSignal", "LQj/i0;", "getScrollToTopSignal", "()LQj/i0;", "Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "fragmentViewModel$delegate", "Lai/k;", "getFragmentViewModel", "()Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;", "fragmentViewModel", "LY7/b;", "motionManagerRegistry", "LY7/b;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "Lcom/apple/android/music/player/a;", "playbackState", "composeBannerEnabled", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC7972f extends BaseActivityFragment {
    public static final int $stable = 8;
    private static final String TAG = "f";

    /* JADX INFO: renamed from: fragmentViewModel$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k fragmentViewModel;
    private final C7943b motionManagerRegistry;
    private final InterfaceC4869i0<Unit> scrollToTopSignal = C4885q0.m7125b(0, 0, null, 7);

    /* JADX INFO: renamed from: Yb.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(C13653e.f47636g, interfaceC25604n2);
                C25519E1 c25519e1 = C5068n.f17228g;
                AbstractC7972f abstractC7972f = AbstractC7972f.this;
                C25520F.m31682b(new C25545P0[]{c25519e1.mo31680b(abstractC7972f), C5068n.f17230i.mo31680b(abstractC7972f), C5068n.f17231j.mo31680b(abstractC7972f.motionManagerRegistry), C5068n.f17234m.mo31680b(abstractC7972f.m32315getScrollToTopSignal()), C5068n.f17232k.mo31680b((C13641a) interfaceC25623t0M28510c.getValue())}, C1853i.m3073c(-762104583, true, new C7974h(abstractC7972f), interfaceC25604n2), interfaceC25604n2, 56);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Yb.f$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.fragment.ComposeHostFragment$scrollToTop$1", m24904f = "ComposeHostFragment.kt", m24905l = {C13449BR.isLaunchAsLibraryItem}, m24906m = "invokeSuspend")
    public static final class c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f27296a;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC7972f.this.new c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f27296a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4869i0<Unit> interfaceC4869i0M32315getScrollToTopSignal = AbstractC7972f.this.m32315getScrollToTopSignal();
                Unit unit = Unit.f64582a;
                this.f27296a = 1;
                if (interfaceC4869i0M32315getScrollToTopSignal.emit(unit, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: Yb.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AbstractC7972f.this;
        }
    }

    /* JADX INFO: renamed from: Yb.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f27299a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f27299a = dVar;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f27299a.invoke();
        }
    }

    /* JADX INFO: renamed from: Yb.f$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f27300a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f27300a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f27300a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: Yb.f$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f27301a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f27301a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f27301a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: Yb.f$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f27303b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f27303b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f27303b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AbstractC7972f.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AbstractC7972f() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new e(new d()));
        this.fragmentViewModel = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ComposeHostViewModel.class), new f(interfaceC8534kM11030a), new g(interfaceC8534kM11030a), new h(interfaceC8534kM11030a));
        this.motionManagerRegistry = new C7943b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void dismissModalBottomSheet$default(AbstractC7972f abstractC7972f, InterfaceC21222a interfaceC21222a, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissModalBottomSheet");
        }
        if ((i10 & 1) != 0) {
            interfaceC21222a = new C5066l(3);
        }
        abstractC7972f.dismissModalBottomSheet(interfaceC21222a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ComposeHostViewModel getFragmentViewModel() {
        return (ComposeHostViewModel) this.fragmentViewModel.getValue();
    }

    public abstract void PageContent(InterfaceC25604n interfaceC25604n, int i10);

    public final void dismissAlertDialog() {
        getFragmentViewModel().setShowAlertDialog(null);
    }

    public final void dismissModalBottomSheet(InterfaceC21222a<Unit> onDismiss) {
        C19981l.m26525g(onDismiss, "onDismiss");
        getFragmentViewModel().setShowBottomSheet(null);
        onDismiss.invoke();
    }

    public boolean isDarkTheme(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1371289234);
        boolean zM492m = C0236h.m492m(interfaceC25604n);
        interfaceC25604n.mo31804J();
        return zM492m;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(1721913785, new b(), true));
        return composeView;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public void scrollToTop() {
        C4101g.m6221c(C0911a.m1575g(this), null, null, new c(null), 3);
    }

    public final void showAlertDialog(C15412a values) {
        getFragmentViewModel().setShowAlertDialog(values);
    }

    public final void showModalBottomSheet(C15390O0 values) {
        getFragmentViewModel().setShowBottomSheet(values);
    }

    public final C15390O0 showModalSheet() {
        return getFragmentViewModel().getShowBottomSheet();
    }

    /* JADX INFO: renamed from: getScrollToTopSignal, reason: merged with bridge method [inline-methods] */
    public InterfaceC4869i0<Unit> m32315getScrollToTopSignal() {
        return this.scrollToTopSignal;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public C11507I0.b getCallback() {
        return this;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.C11507I0.b
    public void onTitleViewScrolled(int targetViewId, float percentage) {
    }
}
