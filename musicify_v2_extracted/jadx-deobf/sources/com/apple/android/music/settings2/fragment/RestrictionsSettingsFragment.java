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
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.settings2.model.RestrictionsSettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p295O1.C4303q;
import p377S.C5591g0;
import p389Sb.C6111o2;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RestrictionsSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f50837e = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50838a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f50839b;

    /* JADX INFO: renamed from: c */
    public final C0319i f50840c;

    /* JADX INFO: renamed from: d */
    public final C5591g0 f50841d;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14920a extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C14920a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return RestrictionsSettingsFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14921b extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C14921b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return RestrictionsSettingsFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14922c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C14922c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = RestrictionsSettingsFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14923d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14923d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return RestrictionsSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14924e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14923d f50846a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14924e(C14923d c14923d) {
            super(0);
            this.f50846a = c14923d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50846a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14925f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50847a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14925f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50847a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50847a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14926g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50848a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14926g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50848a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50848a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14927h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50850b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14927h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50850b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50850b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = RestrictionsSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public RestrictionsSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14924e(new C14923d()));
        C19966H c19966h = C19965G.f64588a;
        this.f50838a = C9009a0.m12306a(this, c19966h.mo26494b(RestrictionsSettingsViewModel.class), new C14925f(interfaceC8534kM11030a), new C14926g(interfaceC8534kM11030a), new C14927h(interfaceC8534kM11030a));
        this.f50839b = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C14920a(), new C14921b(), new C14922c());
        this.f50840c = new C0319i(this, 5);
        this.f50841d = new C5591g0(this, 4);
    }

    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1848892784);
        C9163d0 c9163d0 = this.f50838a;
        RestrictionsSettingsViewModel.C15065e c15065e = (RestrictionsSettingsViewModel.C15065e) C21844b.m28510c(((RestrictionsSettingsViewModel) c9163d0.getValue()).getState(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(1444737963);
        boolean zMo31809O = interfaceC25604n.mo31809O(c15065e);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = ((RestrictionsSettingsViewModel) c9163d0.getValue()).getPreferenceItems(this.f50840c, this.f50841d);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, ((RestrictionsSettingsViewModel) c9163d0.getValue()).getSettingsManager(), null, null, C4303q.m6520s(interfaceC25604n, R.string.settings_content_restrictions), 0.0f, null, null, null, interfaceC25604n, 0, 492);
        interfaceC25604n.mo31804J();
    }
}
