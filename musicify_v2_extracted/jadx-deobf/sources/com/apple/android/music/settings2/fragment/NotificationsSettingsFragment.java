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
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p116F7.C1327j;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p389Sb.C6111o2;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;", "notificationsState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationsSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f50828c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50829a;

    /* JADX INFO: renamed from: b */
    public final C1327j f50830b;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.NotificationsSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14915a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14915a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return NotificationsSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.NotificationsSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14916b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14915a f50832a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14916b(C14915a c14915a) {
            super(0);
            this.f50832a = c14915a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50832a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.NotificationsSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14917c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50833a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14917c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50833a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50833a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.NotificationsSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14918d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50834a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14918d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50834a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50834a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.NotificationsSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14919e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50836b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14919e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50836b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50836b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = NotificationsSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public NotificationsSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14916b(new C14915a()));
        this.f50829a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(NotificationsSettingsViewModel.class), new C14917c(interfaceC8534kM11030a), new C14918d(interfaceC8534kM11030a), new C14919e(interfaceC8534kM11030a));
        this.f50830b = new C1327j(this, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-260281522);
        C9163d0 c9163d0 = this.f50829a;
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(((NotificationsSettingsViewModel) c9163d0.getValue()).getPreferencesStateFlow(), interfaceC25604n);
        NotificationsSettingsViewModel.C15051d c15051d = (NotificationsSettingsViewModel.C15051d) C21844b.m28510c(((NotificationsSettingsViewModel) c9163d0.getValue()).getState(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(-1921393002);
        boolean zMo31809O = interfaceC25604n.mo31809O(c15051d);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = ((NotificationsSettingsViewModel) c9163d0.getValue()).getPreferenceItems(this.f50830b);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, ((NotificationsSettingsViewModel) c9163d0.getValue()).getSettingsManager(), null, (AbstractC4310e) interfaceC25623t0M28510c.getValue(), C4303q.m6520s(interfaceC25604n, R.string.account_settings_category_notifications), 0.0f, null, null, null, interfaceC25604n, 0, 484);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        ((NotificationsSettingsViewModel) this.f50829a.getValue()).loadOnStart();
    }
}
