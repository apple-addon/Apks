package com.apple.android.music.settings2.fragment;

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
import com.apple.android.music.settings2.model.CrossfadeSettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p389Sb.C6111o2;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CrossfadeSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50715a;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CrossfadeSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14865a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14865a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return CrossfadeSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CrossfadeSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14866b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14865a f50717a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14866b(C14865a c14865a) {
            super(0);
            this.f50717a = c14865a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50717a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CrossfadeSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14867c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50718a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14867c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50718a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50718a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CrossfadeSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14868d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50719a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14868d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50719a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50719a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CrossfadeSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14869e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50721b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14869e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50721b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50721b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = CrossfadeSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public CrossfadeSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14866b(new C14865a()));
        this.f50715a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(CrossfadeSettingsViewModel.class), new C14867c(interfaceC8534kM11030a), new C14868d(interfaceC8534kM11030a), new C14869e(interfaceC8534kM11030a));
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1477637082);
        C9163d0 c9163d0 = this.f50715a;
        CrossfadeSettingsViewModel.C15027a c15027a = (CrossfadeSettingsViewModel.C15027a) C21844b.m28510c(((CrossfadeSettingsViewModel) c9163d0.getValue()).getState(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(302260423);
        boolean zMo31809O = interfaceC25604n.mo31809O(c15027a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = ((CrossfadeSettingsViewModel) c9163d0.getValue()).getPreferenceItems();
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, ((CrossfadeSettingsViewModel) c9163d0.getValue()).getSettingsManager(), null, null, C4303q.m6520s(interfaceC25604n, R.string.setting_enable_crossfade_title), 0.0f, null, null, null, interfaceC25604n, 0, 492);
        interfaceC25604n.mo31804J();
    }
}
