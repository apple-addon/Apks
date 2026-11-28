package com.apple.android.music.settings2.fragment;

import ac.C8475b;
import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p295O1.C4303q;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DownloadLocationSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f50722b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50723a;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14871a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((DownloadLocationSettingsViewModel) this.receiver).onDownloadInProgressDialogDismissed();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14872b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14872b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.ok);
                int i10 = DownloadLocationSettingsFragment.f50722b;
                DownloadLocationSettingsViewModel downloadLocationSettingsViewModel = (DownloadLocationSettingsViewModel) DownloadLocationSettingsFragment.this.f50723a.getValue();
                interfaceC25604n2.mo31810P(-834037617);
                boolean zMo31797C = interfaceC25604n2.mo31797C(downloadLocationSettingsViewModel);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C14975w c14975w = new C14975w(0, downloadLocationSettingsViewModel, DownloadLocationSettingsViewModel.class, "onDownloadInProgressDialogDismissed", "onDownloadInProgressDialogDismissed()V", 0);
                    interfaceC25604n2.mo31830t(c14975w);
                    objMo31795A = c14975w;
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14873c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14873c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return DownloadLocationSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14874d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14873c f50726a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14874d(C14873c c14873c) {
            super(0);
            this.f50726a = c14873c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50726a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14875e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50727a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14875e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50727a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50727a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14876f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50728a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14876f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50728a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50728a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14877g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50730b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14877g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50730b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50730b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = DownloadLocationSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public DownloadLocationSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14874d(new C14873c()));
        this.f50723a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(DownloadLocationSettingsViewModel.class), new C14875e(interfaceC8534kM11030a), new C14876f(interfaceC8534kM11030a), new C14877g(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-947827536);
        C9163d0 c9163d0 = this.f50723a;
        DownloadLocationSettingsViewModel.C15030b c15030b = (DownloadLocationSettingsViewModel.C15030b) C21844b.m28510c(((DownloadLocationSettingsViewModel) c9163d0.getValue()).getState(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(-2061595665);
        if (c15030b == null) {
            C5852E1.m8326b(null, interfaceC25604n, 0, 1);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-2061586149);
        boolean zMo31809O = interfaceC25604n.mo31809O(c15030b);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = ((DownloadLocationSettingsViewModel) c9163d0.getValue()).getPreferenceItems(c15030b);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, ((DownloadLocationSettingsViewModel) c9163d0.getValue()).getSettingsManager(), null, null, C4303q.m6520s(interfaceC25604n, R.string.downloads), 0.0f, null, null, null, interfaceC25604n, 0, 492);
        if (c15030b.f51079d) {
            Object obj2 = (DownloadLocationSettingsViewModel) c9163d0.getValue();
            interfaceC25604n.mo31810P(-2061571504);
            boolean zMo31797C = interfaceC25604n.mo31797C(obj2);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A2 == obj) {
                Object c14871a = new C14871a(0, obj2, DownloadLocationSettingsViewModel.class, "onDownloadInProgressDialogDismissed", "onDownloadInProgressDialogDismissed()V", 0);
                interfaceC25604n.mo31830t(c14871a);
                objMo31795A2 = c14871a;
            }
            interfaceC25604n.mo31804J();
            C15457p.m19259a((InterfaceC21222a) ((InterfaceC23818g) objMo31795A2), C1853i.m3073c(291655878, true, new C14872b(), interfaceC25604n), null, null, C14970r.f50938a, C14970r.f50939b, interfaceC25604n, 221232, 12);
        }
        interfaceC25604n.mo31804J();
    }
}
