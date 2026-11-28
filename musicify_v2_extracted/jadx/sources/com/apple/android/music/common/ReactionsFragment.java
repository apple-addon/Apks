package com.apple.android.music.common;

import J4.C1443o3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.InterfaceC2919q;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC3385t;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.f1;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p338q8.AbstractC5940i5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/ReactionsFragment;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactionsFragment extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f40627g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5940i5 f40628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public MediaControllerCompat f40631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f40632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40633f;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends MediaControllerCompat.a {
        public a() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.a
        public final void a(MediaMetadataCompat mediaMetadataCompat) {
            Long lValueOf = mediaMetadataCompat != null ? Long.valueOf(mediaMetadataCompat.f29199a.getLong(MediaSessionConstants.METADATA_KEY_PLAYLIST_ITEM_PERSISTENT_ID, 0L)) : null;
            if (lValueOf != null) {
                ReactionsFragment reactionsFragment = ReactionsFragment.this;
                if (lValueOf.longValue() != reactionsFragment.d1().getTrackPlaylistItemPid()) {
                    reactionsFragment.d1().getTrackPlaylistItemPid();
                    reactionsFragment.f40633f = false;
                    ExtensionsKt.w(reactionsFragment);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ViewPager2.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewPager2 f40635a;

        public b(ViewPager2 viewPager2) {
            this.f40635a = viewPager2;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.g
        public final void b(float f10, int i10, int i11) {
            if (i10 > 0 && f10 == 0.0f && i11 == 0) {
                ViewPager2 viewPager2 = this.f40635a;
                viewPager2.getLayoutParams().height = viewPager2.getChildAt(0).getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40637b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p020ai.k kVar) {
            super(0);
            this.f40637b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40637b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = ReactionsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReactionsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f40639a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(0);
            this.f40639a = dVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f40639a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40640a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f40640a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f40640a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40641a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f40641a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40641a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40643b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p020ai.k kVar) {
            super(0);
            this.f40643b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory;
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40643b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = ReactionsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ReactionsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f40645a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(i iVar) {
            super(0);
            this.f40645a = iVar;
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
            return (androidx.lifecycle.g0) this.f40645a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40646a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p020ai.k kVar) {
            super(0);
            this.f40646a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return ((androidx.lifecycle.g0) this.f40646a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f40647a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f40647a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            androidx.lifecycle.g0 g0Var = (androidx.lifecycle.g0) this.f40647a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ReactionsFragment() {
        d dVar = new d();
        p020ai.m mVar = p020ai.m.NONE;
        p020ai.k kVarA = p020ai.l.a(mVar, new e(dVar));
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f40629b = androidx.fragment.app.a0.a(this, h3.b(ReactionsViewModel.class), new f(kVarA), new g(kVarA), new h(kVarA));
        p020ai.k kVarA2 = p020ai.l.a(mVar, new j(new i()));
        this.f40630c = androidx.fragment.app.a0.a(this, h3.b(EmojiKeyboardViewModel.class), new k(kVarA2), new l(kVarA2), new c(kVarA2));
        this.f40632e = new a();
        this.f40633f = true;
    }

    public final ReactionsViewModel d1() {
        return (ReactionsViewModel) this.f40629b.getValue();
    }

    public final void e1(List<String> list) {
        AbstractC5940i5 abstractC5940i5 = this.f40628a;
        if (abstractC5940i5 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        int right = abstractC5940i5.f72584X.getRight();
        AbstractC5940i5 abstractC5940i6 = this.f40628a;
        if (abstractC5940i6 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        int width = right - (abstractC5940i6.f72584X.getWidth() / 2);
        AbstractC5940i5 abstractC5940i7 = this.f40628a;
        if (abstractC5940i7 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        EmojiModel emojiModel = new EmojiModel(list, ((int) f1.c(width, getContext())) - (getResources().getInteger(R.integer.playlist_reactions_emojis_box_size) / 2), (int) f1.c((abstractC5940i7.f72584X.getTop() - f1.i(getContext())) - getResources().getDimensionPixelSize(R.dimen.default_padding), getContext()));
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        com.apple.android.music.common.views.Z z10 = new com.apple.android.music.common.views.Z(contextRequireContext, emojiModel, new Ba.c0(this, 5));
        AbstractC5940i5 abstractC5940i8 = this.f40628a;
        if (abstractC5940i8 != null) {
            abstractC5940i8.f72585Y.addView(z10);
        } else {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC3430v dialogC3430v = new DialogC3430v(requireContext(), R.style.BottomSheetDialogTheme);
        Window window = dialogC3430v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(window.getContext().getColor(R.color.background_color_layer1));
        }
        return dialogC3430v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        AbstractC5940i5 abstractC5940i5 = (AbstractC5940i5) androidx.databinding.g.d(inflater, R.layout.fragment_reactions_viewpager, viewGroup, true, androidx.databinding.g.f30585b);
        this.f40628a = abstractC5940i5;
        if (abstractC5940i5 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        TabLayout tabLayout = abstractC5940i5.f72587a0;
        kotlin.jvm.internal.l.f(tabLayout, "tabLayout");
        AbstractC5940i5 abstractC5940i6 = this.f40628a;
        if (abstractC5940i6 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ViewPager2 pager = abstractC5940i6.f72586Z;
        kotlin.jvm.internal.l.f(pager, "pager");
        AbstractC5940i5 abstractC5940i7 = this.f40628a;
        if (abstractC5940i7 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ConstraintLayout layoutReactionsBaseLayout = abstractC5940i7.f72585Y;
        kotlin.jvm.internal.l.f(layoutReactionsBaseLayout, "layoutReactionsBaseLayout");
        layoutReactionsBaseLayout.setOnClickListener(new ViewOnClickListenerC3385t(this, 1));
        d1().parseArguments(getArguments());
        pager.setAdapter(new z0(this, d1()));
        pager.b(new b(pager));
        new com.google.android.material.tabs.c(tabLayout, pager, true, new C1443o3(this, 2)).a();
        d1().getCurrentUsersReactionLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new Gj.l(this, 4)));
        AbstractC5940i5 abstractC5940i8 = this.f40628a;
        if (abstractC5940i8 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        abstractC5940i8.f72584X.getOnEmojiBarEmojiSelectedLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.common.A0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                Attributes attributes;
                String str = (String) obj;
                boolean zEquals = str.equals("MORE_EMOJIS_ICON");
                ReactionsFragment reactionsFragment = this.f40326a;
                if (zEquals) {
                    ((EmojiKeyboardViewModel) reactionsFragment.f40630c.getValue()).getOnEmojiKeySelectedLiveData().observe(reactionsFragment.getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new Ck.H(reactionsFragment, 4)));
                    ReactionsViewModel reactionsViewModelD1 = reactionsFragment.d1();
                    androidx.fragment.app.G childFragmentManager = reactionsFragment.getChildFragmentManager();
                    kotlin.jvm.internal.l.f(childFragmentManager, "getChildFragmentManager(...)");
                    reactionsViewModelD1.showEmojiKeyboard(childFragmentManager);
                } else {
                    MediaEntity currentUsersReaction = reactionsFragment.d1().getCurrentUsersReaction();
                    if (str.equals((currentUsersReaction == null || (attributes = currentUsersReaction.getAttributes()) == null) ? null : attributes.getReaction())) {
                        AbstractC5940i5 abstractC5940i9 = reactionsFragment.f40628a;
                        if (abstractC5940i9 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        abstractC5940i9.f72584X.setSelectedEmoji(null);
                        reactionsFragment.d1().updateReaction(null);
                    } else {
                        AbstractC5940i5 abstractC5940i10 = reactionsFragment.f40628a;
                        if (abstractC5940i10 == null) {
                            kotlin.jvm.internal.l.m("binding");
                            throw null;
                        }
                        abstractC5940i10.f72584X.setSelectedEmoji(str);
                        reactionsFragment.e1(reactionsFragment.d1().getMostRecentReactions(1, str));
                        reactionsFragment.d1().updateReaction(str);
                    }
                }
                return Unit.f62964a;
            }
        }));
        d1().getCollabPageLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new Ba.a0(pager, 6)));
        AbstractC5940i5 abstractC5940i9 = this.f40628a;
        if (abstractC5940i9 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = abstractC5940i9.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        Attributes attributes;
        Attributes attributes2;
        super.onDestroy();
        if (this.f40633f) {
            Bundle bundle = new Bundle();
            MediaEntity latestReaction = d1().getLatestReaction();
            if (latestReaction != null && (attributes2 = latestReaction.getAttributes()) != null) {
                attributes2.getReaction();
            }
            MediaEntity latestReaction2 = d1().getLatestReaction();
            bundle.putString("reaction_fragment_latest", (latestReaction2 == null || (attributes = latestReaction2.getAttributes()) == null) ? null : attributes.getReaction());
            Unit unit = Unit.f62964a;
            p221k8.V.d(bundle, this, "reaction_fragment");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        if (this.f40631d == null) {
            ActivityC2871t activity = getActivity();
            this.f40631d = activity != null ? MediaControllerCompat.a(activity) : null;
        }
        MediaControllerCompat mediaControllerCompat = this.f40631d;
        a aVar = this.f40632e;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.e(aVar);
        }
        MediaControllerCompat mediaControllerCompat2 = this.f40631d;
        if (mediaControllerCompat2 != null) {
            mediaControllerCompat2.d(aVar, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        MediaControllerCompat mediaControllerCompat = this.f40631d;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.e(this.f40632e);
        }
    }
}
