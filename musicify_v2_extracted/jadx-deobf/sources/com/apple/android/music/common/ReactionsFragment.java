package com.apple.android.music.common;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.databinding.C8878g;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.ViewOnClickListenerC11398t;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.views.C12120Z;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.bottomsheet.C17563c;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0304a0;
import p032Ba.C0308c0;
import p064Ck.C0660H;
import p149Gj.C1721l;
import p196J4.C2756o3;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22460i5;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/common/ReactionsFragment;", "Lcom/google/android/material/bottomsheet/c;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReactionsFragment extends C17563c {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f41814g = 0;

    /* JADX INFO: renamed from: a */
    public AbstractC22460i5 f41815a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f41816b;

    /* JADX INFO: renamed from: c */
    public final C9163d0 f41817c;

    /* JADX INFO: renamed from: d */
    public MediaControllerCompat f41818d;

    /* JADX INFO: renamed from: e */
    public final C11572a f41819e;

    /* JADX INFO: renamed from: f */
    public boolean f41820f;

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C11572a extends MediaControllerCompat.AbstractC8568a {
        public C11572a() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.AbstractC8568a
        /* JADX INFO: renamed from: a */
        public final void mo11099a(MediaMetadataCompat mediaMetadataCompat) {
            Long lValueOf = mediaMetadataCompat != null ? Long.valueOf(mediaMetadataCompat.f29615a.getLong(MediaSessionConstants.METADATA_KEY_PLAYLIST_ITEM_PERSISTENT_ID, 0L)) : null;
            if (lValueOf != null) {
                ReactionsFragment reactionsFragment = ReactionsFragment.this;
                if (lValueOf.longValue() != reactionsFragment.m15853d1().getTrackPlaylistItemPid()) {
                    reactionsFragment.m15853d1().getTrackPlaylistItemPid();
                    reactionsFragment.f41820f = false;
                    ExtensionsKt.m19317w(reactionsFragment);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11573b extends ViewPager2.AbstractC9533g {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewPager2 f41822a;

        public C11573b(ViewPager2 viewPager2) {
            this.f41822a = viewPager2;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC9533g
        /* JADX INFO: renamed from: b */
        public final void mo13909b(float f10, int i10, int i11) {
            if (i10 > 0 && f10 == 0.0f && i11 == 0) {
                ViewPager2 viewPager2 = this.f41822a;
                viewPager2.getLayoutParams().height = viewPager2.getChildAt(0).getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11574c extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41824b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11574c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41824b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41824b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ReactionsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11575d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11575d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReactionsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11576e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11575d f41826a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11576e(C11575d c11575d) {
            super(0);
            this.f41826a = c11575d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41826a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11577f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41827a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11577f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41827a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41827a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11578g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41828a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11578g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41828a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41828a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11579h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f41830b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11579h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41830b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41830b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ReactionsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11580i extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11580i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReactionsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11581j extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11580i f41832a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11581j(C11580i c11580i) {
            super(0);
            this.f41832a = c11580i;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f41832a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11582k extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41833a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11582k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41833a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f41833a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.ReactionsFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11583l extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f41834a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11583l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f41834a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f41834a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ReactionsFragment() {
        C11575d c11575d = new C11575d();
        EnumC8536m enumC8536m = EnumC8536m.NONE;
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(enumC8536m, new C11576e(c11575d));
        C19966H c19966h = C19965G.f64588a;
        this.f41816b = C9009a0.m12306a(this, c19966h.mo26494b(ReactionsViewModel.class), new C11577f(interfaceC8534kM11030a), new C11578g(interfaceC8534kM11030a), new C11579h(interfaceC8534kM11030a));
        InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(enumC8536m, new C11581j(new C11580i()));
        this.f41817c = C9009a0.m12306a(this, c19966h.mo26494b(EmojiKeyboardViewModel.class), new C11582k(interfaceC8534kM11030a2), new C11583l(interfaceC8534kM11030a2), new C11574c(interfaceC8534kM11030a2));
        this.f41819e = new C11572a();
        this.f41820f = true;
    }

    /* JADX INFO: renamed from: d1 */
    public final ReactionsViewModel m15853d1() {
        return (ReactionsViewModel) this.f41816b.getValue();
    }

    /* JADX INFO: renamed from: e1 */
    public final void m15854e1(List<String> list) {
        AbstractC22460i5 abstractC22460i5 = this.f41815a;
        if (abstractC22460i5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        int right = abstractC22460i5.f74292X.getRight();
        AbstractC22460i5 abstractC22460i6 = this.f41815a;
        if (abstractC22460i6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        int width = right - (abstractC22460i6.f74292X.getWidth() / 2);
        AbstractC22460i5 abstractC22460i7 = this.f41815a;
        if (abstractC22460i7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        EmojiModel emojiModel = new EmojiModel(list, ((int) C15557f1.m19399c(width, getContext())) - (getResources().getInteger(R.integer.playlist_reactions_emojis_box_size) / 2), (int) C15557f1.m19399c((abstractC22460i7.f74292X.getTop() - C15557f1.m19405i(getContext())) - getResources().getDimensionPixelSize(R.dimen.default_padding), getContext()));
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        C12120Z c12120z = new C12120Z(contextRequireContext, emojiModel, new C0308c0(this, 5));
        AbstractC22460i5 abstractC22460i8 = this.f41815a;
        if (abstractC22460i8 != null) {
            abstractC22460i8.f74293Y.addView(c12120z);
        } else {
            C19981l.m26531m("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.BottomSheetDialogTheme;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC11724v dialogC11724v = new DialogC11724v(requireContext(), R.style.BottomSheetDialogTheme);
        Window window = dialogC11724v.getWindow();
        if (window != null) {
            window.setNavigationBarColor(window.getContext().getColor(R.color.background_color_layer1));
        }
        return dialogC11724v;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        AbstractC22460i5 abstractC22460i5 = (AbstractC22460i5) C8878g.m11715d(inflater, R.layout.fragment_reactions_viewpager, viewGroup, true, C8878g.f31039b);
        this.f41815a = abstractC22460i5;
        if (abstractC22460i5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        TabLayout tabLayout = abstractC22460i5.f74295a0;
        C19981l.m26524f(tabLayout, "tabLayout");
        AbstractC22460i5 abstractC22460i6 = this.f41815a;
        if (abstractC22460i6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ViewPager2 pager = abstractC22460i6.f74294Z;
        C19981l.m26524f(pager, "pager");
        AbstractC22460i5 abstractC22460i7 = this.f41815a;
        if (abstractC22460i7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        ConstraintLayout layoutReactionsBaseLayout = abstractC22460i7.f74293Y;
        C19981l.m26524f(layoutReactionsBaseLayout, "layoutReactionsBaseLayout");
        layoutReactionsBaseLayout.setOnClickListener(new ViewOnClickListenerC11398t(this, 1));
        m15853d1().parseArguments(getArguments());
        pager.setAdapter(new C12180z0(this, m15853d1()));
        pager.m13904b(new C11573b(pager));
        new C17681c(tabLayout, pager, true, new C2756o3(this, 2)).m22534a();
        m15853d1().getCurrentUsersReactionLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new C1721l(this, 4)));
        AbstractC22460i5 abstractC22460i8 = this.f41815a;
        if (abstractC22460i8 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC22460i8.f74292X.getOnEmojiBarEmojiSelectedLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.common.A0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                Attributes attributes;
                String str = (String) obj;
                boolean zEquals = str.equals("MORE_EMOJIS_ICON");
                ReactionsFragment reactionsFragment = this.f41509a;
                if (zEquals) {
                    ((EmojiKeyboardViewModel) reactionsFragment.f41817c.getValue()).getOnEmojiKeySelectedLiveData().observe(reactionsFragment.getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new C0660H(reactionsFragment, 4)));
                    ReactionsViewModel reactionsViewModelM15853d1 = reactionsFragment.m15853d1();
                    AbstractC8989G childFragmentManager = reactionsFragment.getChildFragmentManager();
                    C19981l.m26524f(childFragmentManager, "getChildFragmentManager(...)");
                    reactionsViewModelM15853d1.showEmojiKeyboard(childFragmentManager);
                } else {
                    MediaEntity currentUsersReaction = reactionsFragment.m15853d1().getCurrentUsersReaction();
                    if (str.equals((currentUsersReaction == null || (attributes = currentUsersReaction.getAttributes()) == null) ? null : attributes.getReaction())) {
                        AbstractC22460i5 abstractC22460i9 = reactionsFragment.f41815a;
                        if (abstractC22460i9 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        abstractC22460i9.f74292X.setSelectedEmoji(null);
                        reactionsFragment.m15853d1().updateReaction(null);
                    } else {
                        AbstractC22460i5 abstractC22460i10 = reactionsFragment.f41815a;
                        if (abstractC22460i10 == null) {
                            C19981l.m26531m("binding");
                            throw null;
                        }
                        abstractC22460i10.f74292X.setSelectedEmoji(str);
                        reactionsFragment.m15854e1(reactionsFragment.m15853d1().getMostRecentReactions(1, str));
                        reactionsFragment.m15853d1().updateReaction(str);
                    }
                }
                return Unit.f64582a;
            }
        }));
        m15853d1().getCollabPageLiveData().observe(getViewLifecycleOwner(), new ReactionsFragment$sam$androidx_lifecycle_Observer$0(new C0304a0(pager, 6)));
        AbstractC22460i5 abstractC22460i9 = this.f41815a;
        if (abstractC22460i9 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC22460i9.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        Attributes attributes;
        Attributes attributes2;
        super.onDestroy();
        if (this.f41820f) {
            Bundle bundle = new Bundle();
            MediaEntity latestReaction = m15853d1().getLatestReaction();
            if (latestReaction != null && (attributes2 = latestReaction.getAttributes()) != null) {
                attributes2.getReaction();
            }
            MediaEntity latestReaction2 = m15853d1().getLatestReaction();
            bundle.putString("reaction_fragment_latest", (latestReaction2 == null || (attributes = latestReaction2.getAttributes()) == null) ? null : attributes.getReaction());
            Unit unit = Unit.f64582a;
            C19754V.m26291d(bundle, this, "reaction_fragment");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        if (this.f41818d == null) {
            ActivityC9033t activity = getActivity();
            this.f41818d = activity != null ? MediaControllerCompat.m11086a(activity) : null;
        }
        MediaControllerCompat mediaControllerCompat = this.f41818d;
        C11572a c11572a = this.f41819e;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.m11090e(c11572a);
        }
        MediaControllerCompat mediaControllerCompat2 = this.f41818d;
        if (mediaControllerCompat2 != null) {
            mediaControllerCompat2.m11089d(c11572a, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        MediaControllerCompat mediaControllerCompat = this.f41818d;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.m11090e(this.f41819e);
        }
    }
}
