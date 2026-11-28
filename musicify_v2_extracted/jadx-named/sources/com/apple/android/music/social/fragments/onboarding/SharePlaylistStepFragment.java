package com.apple.android.music.social.fragments.onboarding;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.navigation.deeplink.C13394b;
import com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0532k;
import p048C4.C0558f;
import p089E1.C0953M;
import p170I.C2141q0;
import p262M9.C3671p;
import p508Yb.AbstractC7971e;
import p550ab.C8468b;
import p581cb.C10229d1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21845c;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\n@\nX\u008a\u008e\u0002²\u0006 \u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b \t*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;", "LYb/e;", "<init>", "()V", "", "Lab/b;", "playlists", "", "", "kotlin.jvm.PlatformType", "selectedIds", "", "isLoading", "showError", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SharePlaylistStepFragment extends AbstractC7971e {

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51527e;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15181a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15181a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SharePlaylistStepFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15182b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15181a f51529a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15182b(C15181a c15181a) {
            super(0);
            this.f51529a = c15181a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51529a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15183c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51530a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15183c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51530a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51530a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15184d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51531a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15184d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51531a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51531a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15185e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f51533b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15185e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51533b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51533b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = SharePlaylistStepFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SharePlaylistStepFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15182b(new C15181a()));
        this.f51527e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialSharePlaylistViewModel.class), new C15183c(interfaceC8534kM11030a), new C15184d(interfaceC8534kM11030a), new C15185e(interfaceC8534kM11030a));
    }

    /* JADX INFO: renamed from: g1 */
    public static final void m19152g1(InterfaceC25623t0<Boolean> interfaceC25623t0, boolean z10) {
        interfaceC25623t0.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: h1 */
    public static final void m19153h1(SharePlaylistStepFragment sharePlaylistStepFragment, String str) {
        if (sharePlaylistStepFragment.isAdded()) {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString("key_profile_id", str);
            }
            C3671p.f12515f.mo6950e(new C13394b(R.id.action_social_profile, bundle, null, null, false, 28));
            C0953M.m1666g(sharePlaylistStepFragment).m6720e(R.id.action_pop_to_music_content, null, null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7971e
    /* JADX INFO: renamed from: d1 */
    public final void mo10418d1(InterfaceC25604n interfaceC25604n) {
        int i10;
        int i11;
        interfaceC25604n.mo31810P(-397194192);
        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) interfaceC25604n.mo31835y(C21845c.f71070a);
        interfaceC25604n.mo31810P(254882887);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = C0558f.m1093h(C10085x.f36819a);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        final InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        interfaceC25604n.mo31804J();
        final InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(m19154i1().getSelectedPlaylistIds(), C10087z.f36821a, interfaceC25604n, 48);
        interfaceC25604n.mo31810P(254888301);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj) {
            objMo31795A2 = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        final InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A2;
        Object objM3c = C0001b.m3c(interfaceC25604n, 254890221);
        if (objM3c == obj) {
            objM3c = C0558f.m1093h(Boolean.FALSE);
            interfaceC25604n.mo31830t(objM3c);
        }
        final InterfaceC25623t0 interfaceC25623t2 = (InterfaceC25623t0) objM3c;
        interfaceC25604n.mo31804J();
        final boolean z10 = !((List) interfaceC25623t0.getValue()).isEmpty() && ((Set) interfaceC25623t0M16721f.getValue()).size() == ((List) interfaceC25623t0.getValue()).size();
        Unit unit = Unit.f64582a;
        interfaceC25604n.mo31810P(254898518);
        boolean zMo31797C = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31797C(interfaceC9131C);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A3 == obj) {
            Object c15208w = new C15208w(this, interfaceC9131C, interfaceC25623t1, interfaceC25623t0, interfaceC25623t2, null);
            interfaceC25604n.mo31830t(c15208w);
            objMo31795A3 = c15208w;
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        if (z10) {
            i10 = 255009807;
            i11 = R.string.uncheck_all;
        } else {
            i10 = 255011789;
            i11 = R.string.check_all;
        }
        String strM1026b = C0532k.m1026b(interfaceC25604n, i10, i11, interfaceC25604n);
        List list = (List) interfaceC25623t0.getValue();
        Set set = (Set) interfaceC25623t0M16721f.getValue();
        C19981l.m26524f(set, "SheetContent$lambda$3(...)");
        boolean zBooleanValue = ((Boolean) interfaceC25623t1.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC25623t2.getValue()).booleanValue();
        interfaceC25604n.mo31810P(255020879);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A4 == obj) {
            objMo31795A4 = new C2141q0(this, 6);
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(255023202);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31813c(z10);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C3 || objMo31795A5 == obj) {
            objMo31795A5 = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.q
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    Set<String> setM14433R0;
                    MutableLiveData<Set<String>> selectedPlaylistIds = this.f51609a.m19154i1().getSelectedPlaylistIds();
                    if (z10) {
                        setM14433R0 = C10087z.f36821a;
                    } else {
                        List list2 = (List) interfaceC25623t0.getValue();
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C8468b) it.next()).f29350a);
                        }
                        setM14433R0 = C10083v.m14433R0(arrayList);
                    }
                    selectedPlaylistIds.setValue(setM14433R0);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A5;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(255029103);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t0M16721f);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A6 == obj) {
            objMo31795A6 = new C15203r(this, 0, interfaceC25623t0M16721f);
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A6;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(255035184);
        boolean zMo31797C5 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t0M16721f);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31797C5 || objMo31795A7 == obj) {
            objMo31795A7 = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.s
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC25623t1.setValue(Boolean.TRUE);
                    SocialSharePlaylistViewModel socialSharePlaylistViewModelM19154i1 = this.f51615a.m19154i1();
                    Set<String> set2 = (Set) interfaceC25623t0M16721f.getValue();
                    C19981l.m26524f(set2, "SheetContent$lambda$3(...)");
                    socialSharePlaylistViewModelM19154i1.postPlaylists(set2);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A7);
        }
        InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A7;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(255039160);
        boolean zMo31797C6 = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t0M16721f);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31797C6 || objMo31795A8 == obj) {
            objMo31795A8 = new InterfaceC21222a() { // from class: com.apple.android.music.social.fragments.onboarding.t
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC25623t2.setValue(Boolean.FALSE);
                    interfaceC25623t1.setValue(Boolean.TRUE);
                    SocialSharePlaylistViewModel socialSharePlaylistViewModelM19154i1 = this.f51618a.m19154i1();
                    Set<String> set2 = (Set) interfaceC25623t0M16721f.getValue();
                    C19981l.m26524f(set2, "SheetContent$lambda$3(...)");
                    socialSharePlaylistViewModelM19154i1.postPlaylists(set2);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A8);
        }
        interfaceC25604n.mo31804J();
        C10229d1.m14735c(list, set, strM1026b, zBooleanValue, zBooleanValue2, interfaceC21222a, interfaceC21222a2, interfaceC21233l, interfaceC21222a3, (InterfaceC21222a) objMo31795A8, interfaceC25604n, 0);
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "socialOnboardingSharePlaylists";
    }

    @Override // p508Yb.AbstractC7971e, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Picker";
    }

    /* JADX INFO: renamed from: i1 */
    public final SocialSharePlaylistViewModel m19154i1() {
        return (SocialSharePlaylistViewModel) this.f51527e.getValue();
    }
}
