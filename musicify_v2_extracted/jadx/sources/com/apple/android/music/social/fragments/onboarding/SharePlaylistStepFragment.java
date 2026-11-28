package com.apple.android.music.social.fragments.onboarding;

import C3.C0993k;
import E1.M;
import I.C1260q0;
import android.os.Bundle;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.navigation.deeplink.C3833b;
import com.apple.android.music.social.viewmodel.SocialSharePlaylistViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p042bi.x;
import p042bi.z;
import p057cb.d1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\n@\nX\u008a\u008e\u0002²\u0006 \u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b \t*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;", "LYb/e;", "<init>", "()V", "", "Lab/b;", "playlists", "", "", "kotlin.jvm.PlatformType", "selectedIds", "", "isLoading", "showError", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlaylistStepFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f50156e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public a() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return SharePlaylistStepFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f50158a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar) {
            super(0);
            this.f50158a = aVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f50158a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50159a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f50159a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f50159a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f50160a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p020ai.k kVar) {
            super(0);
            this.f50160a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f50160a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f50162b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f50162b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f50162b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = SharePlaylistStepFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public SharePlaylistStepFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new b(new a()));
        this.f50156e = a0.a(this, G.f62970a.b(SocialSharePlaylistViewModel.class), new c(kVarA), new d(kVarA), new e(kVarA));
    }

    public static final void g1(InterfaceC7000t0<Boolean> interfaceC7000t0, boolean z10) {
        interfaceC7000t0.setValue(Boolean.valueOf(z10));
    }

    public static final void h1(SharePlaylistStepFragment sharePlaylistStepFragment, String str) {
        if (sharePlaylistStepFragment.isAdded()) {
            Bundle bundle = new Bundle();
            if (str != null) {
                bundle.putString("key_profile_id", str);
            }
            M9.p.f12363f.e(new C3833b(R.id.action_social_profile, bundle, null, null, false, 28));
            M.g(sharePlaylistStepFragment).e(R.id.action_pop_to_music_content, null, null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.e
    public final void d1(InterfaceC6988n interfaceC6988n) {
        int i10;
        int i11;
        interfaceC6988n.P(-397194192);
        C c10 = (C) interfaceC6988n.y(p333q3.c.f69365a);
        interfaceC6988n.P(254882887);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            objA = C4.f.h(x.f36258a);
            interfaceC6988n.t(objA);
        }
        final InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        interfaceC6988n.J();
        final InterfaceC7000t0 interfaceC7000t0F = com.apple.android.music.library3.librarypin.j.f(i1().getSelectedPlaylistIds(), z.f36260a, interfaceC6988n, 48);
        interfaceC6988n.P(254888301);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objA2);
        }
        final InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA2;
        Object objC = A.b.c(interfaceC6988n, 254890221);
        if (objC == obj) {
            objC = C4.f.h(Boolean.FALSE);
            interfaceC6988n.t(objC);
        }
        final InterfaceC7000t0 interfaceC7000t2 = (InterfaceC7000t0) objC;
        interfaceC6988n.J();
        final boolean z10 = !((List) interfaceC7000t0.getValue()).isEmpty() && ((Set) interfaceC7000t0F.getValue()).size() == ((List) interfaceC7000t0.getValue()).size();
        Unit unit = Unit.f62964a;
        interfaceC6988n.P(254898518);
        boolean zC = interfaceC6988n.C(this) | interfaceC6988n.C(c10);
        Object objA3 = interfaceC6988n.A();
        if (zC || objA3 == obj) {
            Object wVar = new w(this, c10, interfaceC7000t1, interfaceC7000t0, interfaceC7000t2, null);
            interfaceC6988n.t(wVar);
            objA3 = wVar;
        }
        interfaceC6988n.J();
        V.g(unit, (p308oi.p) objA3, interfaceC6988n);
        if (z10) {
            i10 = 255009807;
            i11 = R.string.uncheck_all;
        } else {
            i10 = 255011789;
            i11 = R.string.check_all;
        }
        String strB = C0993k.b(interfaceC6988n, i10, i11, interfaceC6988n);
        List list = (List) interfaceC7000t0.getValue();
        Set set = (Set) interfaceC7000t0F.getValue();
        kotlin.jvm.internal.l.f(set, "SheetContent$lambda$3(...)");
        boolean zBooleanValue = ((Boolean) interfaceC7000t1.getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC7000t2.getValue()).booleanValue();
        interfaceC6988n.P(255020879);
        boolean zC2 = interfaceC6988n.C(this);
        Object objA4 = interfaceC6988n.A();
        if (zC2 || objA4 == obj) {
            objA4 = new C1260q0(this, 6);
            interfaceC6988n.t(objA4);
        }
        p308oi.a aVar = (p308oi.a) objA4;
        interfaceC6988n.J();
        interfaceC6988n.P(255023202);
        boolean zC3 = interfaceC6988n.C(this) | interfaceC6988n.c(z10);
        Object objA5 = interfaceC6988n.A();
        if (zC3 || objA5 == obj) {
            objA5 = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.q
                @Override // p308oi.a
                public final Object invoke() {
                    Set<String> setR0;
                    MutableLiveData<Set<String>> selectedPlaylistIds = this.f50238a.i1().getSelectedPlaylistIds();
                    if (z10) {
                        setR0 = z.f36260a;
                    } else {
                        List list2 = (List) interfaceC7000t0.getValue();
                        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((p013ab.b) it.next()).f28939a);
                        }
                        setR0 = p042bi.v.R0(arrayList);
                    }
                    selectedPlaylistIds.setValue(setR0);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA5);
        }
        p308oi.a aVar2 = (p308oi.a) objA5;
        interfaceC6988n.J();
        interfaceC6988n.P(255029103);
        boolean zC4 = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t0F);
        Object objA6 = interfaceC6988n.A();
        if (zC4 || objA6 == obj) {
            objA6 = new r(this, 0, interfaceC7000t0F);
            interfaceC6988n.t(objA6);
        }
        p308oi.l lVar = (p308oi.l) objA6;
        interfaceC6988n.J();
        interfaceC6988n.P(255035184);
        boolean zC5 = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t0F);
        Object objA7 = interfaceC6988n.A();
        if (zC5 || objA7 == obj) {
            objA7 = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.s
                @Override // p308oi.a
                public final Object invoke() {
                    interfaceC7000t1.setValue(Boolean.TRUE);
                    SocialSharePlaylistViewModel socialSharePlaylistViewModelI1 = this.f50244a.i1();
                    Set<String> set2 = (Set) interfaceC7000t0F.getValue();
                    kotlin.jvm.internal.l.f(set2, "SheetContent$lambda$3(...)");
                    socialSharePlaylistViewModelI1.postPlaylists(set2);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA7);
        }
        p308oi.a aVar3 = (p308oi.a) objA7;
        interfaceC6988n.J();
        interfaceC6988n.P(255039160);
        boolean zC6 = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t0F);
        Object objA8 = interfaceC6988n.A();
        if (zC6 || objA8 == obj) {
            objA8 = new p308oi.a() { // from class: com.apple.android.music.social.fragments.onboarding.t
                @Override // p308oi.a
                public final Object invoke() {
                    interfaceC7000t2.setValue(Boolean.FALSE);
                    interfaceC7000t1.setValue(Boolean.TRUE);
                    SocialSharePlaylistViewModel socialSharePlaylistViewModelI1 = this.f50247a.i1();
                    Set<String> set2 = (Set) interfaceC7000t0F.getValue();
                    kotlin.jvm.internal.l.f(set2, "SheetContent$lambda$3(...)");
                    socialSharePlaylistViewModelI1.postPlaylists(set2);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA8);
        }
        interfaceC6988n.J();
        d1.c(list, set, strB, zBooleanValue, zBooleanValue2, aVar, aVar2, lVar, aVar3, (p308oi.a) objA8, interfaceC6988n, 0);
        interfaceC6988n.J();
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageId() {
        return "socialOnboardingSharePlaylists";
    }

    @Override // Yb.e, N8.q
    public final String getMetricPageType() {
        return "Picker";
    }

    public final SocialSharePlaylistViewModel i1() {
        return (SocialSharePlaylistViewModel) this.f50156e.getValue();
    }
}
