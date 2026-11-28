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
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p035Bd.C0354c;
import p116F7.C1329l;
import p116F7.C1330m;
import p295O1.C4303q;
import p387S9.C5762e;
import p389Sb.C5852E1;
import p389Sb.C5997Z0;
import p389Sb.C6111o2;
import p438V0.C7017y;
import p508Yb.AbstractC7972f;
import p712ja.C19374E0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SDKLinkedAppsSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f50851b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50852a;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14928a extends C19980k implements InterfaceC21237p<String, Boolean, Unit> {
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(String str, Boolean bool) {
            String p8 = str;
            boolean zBooleanValue = bool.booleanValue();
            C19981l.m26525g(p8, "p0");
            ((SDKLinkedAppsSettingsViewModel) this.receiver).setSelection(p8, zBooleanValue);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14929b extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14929b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SDKLinkedAppsSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14930c extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14929b f50854a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14930c(C14929b c14929b) {
            super(0);
            this.f50854a = c14929b;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50854a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14931d extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50855a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14931d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50855a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50855a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14932e extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50856a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14932e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50856a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50856a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14933f extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50858b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14933f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50858b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50858b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SDKLinkedAppsSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SDKLinkedAppsSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14930c(new C14929b()));
        this.f50852a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SDKLinkedAppsSettingsViewModel.class), new C14931d(interfaceC8534kM11030a), new C14932e(interfaceC8534kM11030a), new C14933f(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        List listM568l;
        interfaceC25604n.mo31810P(385580052);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m19004s1().getState(), interfaceC25604n);
        List<C5762e> list = ((SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue()).f51224a;
        if (((SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue()).f51224a == null) {
            interfaceC25604n.mo31810P(-1454971156);
            C5852E1.m8326b(null, interfaceC25604n, 0, 1);
            interfaceC25604n.mo31804J();
        } else {
            List<C5762e> list2 = list;
            if (list2 == null || list2.isEmpty()) {
                interfaceC25604n.mo31810P(-1454969407);
                C5997Z0.m8384b(0, 14, null, C4303q.m6520s(interfaceC25604n, R.string.sdk_linked_apps_empty), null, interfaceC25604n);
                interfaceC25604n.mo31804J();
            } else {
                interfaceC25604n.mo31810P(2140732977);
                boolean z10 = ((SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue()).f51225b;
                Set<String> set = ((SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue()).f51226c;
                interfaceC25604n.mo31810P(-1454959212);
                boolean zMo31813c = interfaceC25604n.mo31813c(z10) | interfaceC25604n.mo31809O(list) | interfaceC25604n.mo31809O(set);
                Object objMo31795A = interfaceC25604n.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31813c || objMo31795A == c26305a) {
                    objMo31795A = m19004s1().getPreferenceItems(list, ((SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue()).f51225b, ((SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue()).f51226c, new C14928a(2, m19004s1(), SDKLinkedAppsSettingsViewModel.class, "setSelection", "setSelection(Ljava/lang/String;Z)V", 0));
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                List list3 = (List) objMo31795A;
                interfaceC25604n.mo31804J();
                C19374E0 settingsManager = m19004s1().getSettingsManager();
                String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.account_settings_sdk_apps_title);
                SDKLinkedAppsSettingsViewModel.C15071b c15071b = (SDKLinkedAppsSettingsViewModel.C15071b) interfaceC25623t0M28510c.getValue();
                interfaceC25604n.mo31810P(-1585397531);
                interfaceC25604n.mo31810P(1678682918);
                if (c15071b.f51225b) {
                    interfaceC25604n.mo31804J();
                    String strM6520s2 = C4303q.m6520s(interfaceC25604n, R.string.playlist_menu_delete);
                    interfaceC25604n.mo31810P(1678700979);
                    boolean zMo31797C = interfaceC25604n.mo31797C(this);
                    Object objMo31795A2 = interfaceC25604n.mo31795A();
                    if (zMo31797C || objMo31795A2 == c26305a) {
                        C14870D c14870d = new C14870D(0, this, SDKLinkedAppsSettingsFragment.class, "revokeSelectedApps", "revokeSelectedApps()V", 0);
                        interfaceC25604n.mo31830t(c14870d);
                        objMo31795A2 = c14870d;
                    }
                    interfaceC25604n.mo31804J();
                    C0280C.d dVar = new C0280C.d(strM6520s2, R.drawable.ic_swipe_delete, null, null, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A2), 12);
                    String strM6520s3 = C4303q.m6520s(interfaceC25604n, R.string.done);
                    C7017y c7017y = new C7017y(C7017y.f23612i);
                    interfaceC25604n.mo31810P(1678710047);
                    boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
                    Object objMo31795A3 = interfaceC25604n.mo31795A();
                    if (zMo31797C2 || objMo31795A3 == c26305a) {
                        objMo31795A3 = new C1330m(this, 8);
                        interfaceC25604n.mo31830t(objMo31795A3);
                    }
                    interfaceC25604n.mo31804J();
                    C0280C.d dVar2 = new C0280C.d(strM6520s3, R.drawable.ic_checkmark_circle_fill, c7017y, null, (InterfaceC21222a) objMo31795A3, 8);
                    listM568l = (c15071b.f51226c.isEmpty() || c15071b.f51227d) ? C0354c.m568l(dVar2) : C10076o.m14390t(dVar, dVar2);
                    interfaceC25604n.mo31804J();
                } else {
                    String strM6520s4 = C4303q.m6520s(interfaceC25604n, R.string.playlist_menu_edit);
                    interfaceC25604n.mo31810P(1678691678);
                    boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
                    Object objMo31795A4 = interfaceC25604n.mo31795A();
                    if (zMo31797C3 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C1329l(this, 9);
                        interfaceC25604n.mo31830t(objMo31795A4);
                    }
                    interfaceC25604n.mo31804J();
                    listM568l = C0354c.m568l(new C0280C.d(strM6520s4, R.drawable.playlist_button_pencil, null, null, (InterfaceC21222a) objMo31795A4, 12));
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31804J();
                }
                C6111o2.m8434a(list3, settingsManager, null, null, strM6520s, 0.0f, listM568l, null, null, interfaceC25604n, 0, C13449BR.symbolImageRes);
                interfaceC25604n.mo31804J();
            }
        }
        interfaceC25604n.mo31804J();
    }

    /* JADX INFO: renamed from: s1 */
    public final SDKLinkedAppsSettingsViewModel m19004s1() {
        return (SDKLinkedAppsSettingsViewModel) this.f50852a.getValue();
    }
}
