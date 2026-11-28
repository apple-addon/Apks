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
import com.apple.android.music.settings2.model.CellularDataSettingsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CellularDataSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50708a;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14860a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14860a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return CellularDataSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14861b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14860a f50710a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14861b(C14860a c14860a) {
            super(0);
            this.f50710a = c14860a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50710a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14862c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50711a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14862c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50711a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50711a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14863d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50712a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14863d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50712a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50712a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14864e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50714b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14864e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50714b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50714b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = CellularDataSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public CellularDataSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14861b(new C14860a()));
        this.f50708a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(CellularDataSettingsViewModel.class), new C14862c(interfaceC8534kM11030a), new C14863d(interfaceC8534kM11030a), new C14864e(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(2134922704);
        C9163d0 c9163d0 = this.f50708a;
        CellularDataSettingsViewModel.C15023b c15023b = (CellularDataSettingsViewModel.C15023b) C21844b.m28510c(((CellularDataSettingsViewModel) c9163d0.getValue()).getState(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(-411803354);
        if (c15023b == null) {
            C5852E1.m8326b(null, interfaceC25604n, 0, 1);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-411793838);
        boolean zMo31809O = interfaceC25604n.mo31809O(c15023b);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = ((CellularDataSettingsViewModel) c9163d0.getValue()).getPreferenceItems(c15023b);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, ((CellularDataSettingsViewModel) c9163d0.getValue()).getSettingsManager(), null, null, C4303q.m6520s(interfaceC25604n, R.string.setting_cellular_data), 0.0f, null, null, null, interfaceC25604n, 0, 492);
        interfaceC25604n.mo31804J();
    }
}
