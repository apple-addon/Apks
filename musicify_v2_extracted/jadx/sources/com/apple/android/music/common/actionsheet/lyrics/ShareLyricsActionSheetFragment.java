package com.apple.android.music.common.actionsheet.lyrics;

import G4.M;
import Gj.A;
import H.C1151a;
import K.n1;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import O4.C1812w;
import S.M0;
import Sb.C2216j0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Property;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.C2925x;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.Carousel;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.DialogC3430v;
import com.apple.android.music.common.actionsheet.SharePlatformEpoxyController;
import com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController;
import com.apple.android.music.common.actionsheet.V;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.SortedSet;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.F;
import p042bi.L;
import p338q8.AbstractC6176w5;
import p338q8.AbstractC6200xc;
import p338q8.AbstractC6234zc;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "e", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "fragmentLyricsViewModel", "activityLyricsViewModel", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareLyricsActionSheetFragment extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f40971b0 = ShareLyricsActionSheetFragment.class + ".BUNDLE_IS_ORIENTATION_CHANGE";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final C3421a f40972c0 = new C3421a(PointF.class, "position");

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final d f40973d0 = new d(Size.class, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final c f40974e0 = new c();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final b f40975f0 = new b(Float.TYPE, "scaleXY");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final String f40976H = LocaleUtil.getSystemLyricsLanguage();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public CollectionItemView f40977L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public AbstractC6176w5 f40978M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public PlayerLyricsViewModel f40979Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final d0 f40980T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final d0 f40981U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ShareLyricsEpoxyController f40982V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f40983W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f40984X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Boolean f40985Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.apple.android.music.ttml.g f40986Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final MutableLiveData<DialogC3430v> f40987a0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f40989b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public A(p020ai.k kVar) {
            super(0);
            this.f40989b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f40989b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ShareLyricsActionSheetFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3421a extends Property<View, PointF> {
        @Override // android.util.Property
        public final PointF get(View view) {
            View view2 = view;
            kotlin.jvm.internal.l.g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF topLeft = pointF;
            kotlin.jvm.internal.l.g(view2, "view");
            kotlin.jvm.internal.l.g(topLeft, "topLeft");
            int iB = p347qi.a.b(topLeft.x);
            view2.setTop(p347qi.a.b(topLeft.y));
            view2.setLeft(iB);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            View view2 = view;
            kotlin.jvm.internal.l.g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            float fFloatValue = f10.floatValue();
            kotlin.jvm.internal.l.g(view2, "view");
            view2.setScaleX(fFloatValue);
            view2.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements TypeEvaluator<Size> {
        @Override // android.animation.TypeEvaluator
        public final Size evaluate(float f10, Size size, Size size2) {
            Size startValue = size;
            Size endValue = size2;
            kotlin.jvm.internal.l.g(startValue, "startValue");
            kotlin.jvm.internal.l.g(endValue, "endValue");
            return new Size(p347qi.a.b(((endValue.getWidth() - startValue.getWidth()) * f10) + startValue.getWidth()), p347qi.a.b((f10 * (endValue.getHeight() - startValue.getHeight())) + startValue.getHeight()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends Property<View, Size> {
        @Override // android.util.Property
        public final Size get(View view) {
            View view2 = view;
            kotlin.jvm.internal.l.g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Size size) {
            View view2 = view;
            Size dimen = size;
            kotlin.jvm.internal.l.g(view2, "view");
            kotlin.jvm.internal.l.g(dimen, "dimen");
            view2.measure(View.MeasureSpec.makeMeasureSpec(dimen.getWidth(), C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(dimen.getHeight(), C.BUFFER_FLAG_ENCRYPTED));
            view2.layout(view2.getLeft(), view2.getTop(), dimen.getWidth() + view2.getLeft(), dimen.getHeight() + view2.getTop());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class e extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public static final /* synthetic */ int f40990W = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final CollectionItemView f40991T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final String f40992U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ ShareLyricsActionSheetFragment f40993V;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Dh.e {
            public a() {
            }

            @Override // Dh.e
            public final void accept(Object obj) {
                Intent shareIntent = (Intent) obj;
                kotlin.jvm.internal.l.g(shareIntent, "shareIntent");
                e eVar = e.this;
                Intent intentCreateChooser = Intent.createChooser(shareIntent, eVar.f40992U);
                intentCreateChooser.addFlags(268435456);
                if (shareIntent.resolveActivity(eVar.K().getPackageManager()) != null) {
                    com.apple.android.music.metrics.b.M(eVar.K());
                    eVar.K().startActivity(intentCreateChooser);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, CollectionItemView itemToShare, String str) {
            super(shareLyricsActionSheetFragment.requireContext(), null);
            kotlin.jvm.internal.l.g(itemToShare, "itemToShare");
            this.f40993V = shareLyricsActionSheetFragment;
            this.f40991T = itemToShare;
            this.f40992U = str;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00e2 A[RETURN] */
        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int i10, View view, CollectionItemView shareOptionItem) {
            int i11;
            Object objJ;
            int i12 = 3;
            kotlin.jvm.internal.l.g(shareOptionItem, "shareOptionItem");
            kotlin.jvm.internal.l.g(view, "view");
            String str = ShareLyricsActionSheetFragment.f40971b0;
            ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f40993V;
            SortedSet<Integer> selectedLyricLines = shareLyricsActionSheetFragment.h1().getSelectedLyricLines();
            if (selectedLyricLines.isEmpty()) {
                androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(K());
                aVar.a(R.string.no_lyrics_selected_to_share);
                aVar.setPositiveButton(R.string.ok, null).d();
                return;
            }
            SongInfo.SongInfoPtr value = shareLyricsActionSheetFragment.h1().getSongInfoLiveResult().getValue();
            if (value != null) {
                i11 = R.string.ok;
                SongInfo.SongInfoNative songInfoNative = value.get();
                if (songInfoNative != null) {
                    String id2 = shareOptionItem.getId();
                    boolean zC = kotlin.jvm.internal.l.c(id2, "moreOptions");
                    CollectionItemView collectionItemView = this.f40991T;
                    if (zC) {
                        objJ = com.apple.android.music.common.r.J(collectionItemView).j(new a(), Fh.a.f4432e);
                    } else {
                        if (kotlin.jvm.internal.l.c(id2, "reportConcern")) {
                            Bundle bundle = new Bundle();
                            DialogHostFragmentKt.b(bundle);
                            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, p240l8.a.CONCERN_TYPE_LYRICS.toString());
                            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
                            bundle.putString(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER, songInfoNative.getLyricsId());
                            bundle.putString(ReportConcernViewModel.REQUEST_PARAM_LINE_ID, p042bi.v.j0(selectedLyricLines, ",", null, null, null, 62));
                            M9.p.f12358a.getClass();
                            C1812w c1812wF = M9.p.f(view, true);
                            if (c1812wF != null) {
                                M9.p.p(c1812wF, R.id.report_concern_fragment, bundle, null, null, 12);
                                objJ = Unit.f62964a;
                            } else {
                                objJ = null;
                            }
                        } else {
                            androidx.lifecycle.C viewLifecycleOwner = shareLyricsActionSheetFragment.getViewLifecycleOwner();
                            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                            C1699g.c(E.a.g(viewLifecycleOwner), null, null, new com.apple.android.music.common.actionsheet.lyrics.e(songInfoNative, this, selectedLyricLines, shareOptionItem, shareLyricsActionSheetFragment, value, null), 3).G(new C2216j0(this, i12));
                            objJ = Unit.f62964a;
                        }
                        if (objJ != null) {
                            return;
                        }
                    }
                    if (objJ != null) {
                        return;
                    }
                } else {
                    i11 = i11;
                }
            } else {
                i11 = R.string.ok;
            }
            new IllegalStateException("SongInfo is null in ShareLyricsLineStateViewModel.");
            androidx.appcompat.app.d.a aVar2 = new androidx.appcompat.app.d.a(K());
            aVar2.a(R.string.share_lyrics_general_error);
            aVar2.setPositiveButton(i11, null).d();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40995a;

        static {
            int[] iArr = new int[Dk.a.values().length];
            try {
                iArr[Dk.a.Line.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Dk.a.Word.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40995a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ShareLyricsActionSheetFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f41000a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(j jVar) {
            super(0);
            this.f41000a = jVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f41000a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f41001a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f41001a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f41001a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f41002a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f41002a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f41002a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f41004b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f41004b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f41004b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = ShareLyricsActionSheetFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$onViewCreated$1$1$1", f = "ShareLyricsActionSheetFragment.kt", l = {BR.spotlightTitle, BR.useBigFont, 470, 492, 1399, 595, 595, 617}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f41005H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public int f41006L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public /* synthetic */ Object f41007M;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final /* synthetic */ F<DialogC3430v> f41009T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ F<BottomSheetBehavior.c> f41010U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ int f41011V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ F<View> f41012W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ F<View> f41013X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ View f41014Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ Pj.c f41015Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f41016a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public final /* synthetic */ B f41017a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f41018b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public final /* synthetic */ q f41019b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f41020c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f41021d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f41022e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Object f41023f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public F f41024g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ObjectAnimator f41025h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Pj.v f41026j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Pj.j f41027k;
        public int l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f41028x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f41029y;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends RecyclerView.s {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ G f41030a;

            public a(G g10) {
                this.f41030a = g10;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.s
            public final void a(RecyclerView recyclerView, int i10) {
                if (i10 == 1) {
                    recyclerView.l0(this);
                    G g10 = this.f41030a;
                    if (H.g(g10)) {
                        String str = ShareLyricsActionSheetFragment.f40971b0;
                        H.d(g10, new CancellationException("User is scrolling the RecyclerView. Cancel transition animations if not already complete."));
                    }
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends BottomSheetBehavior.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ShareLyricsActionSheetFragment f41031a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Pj.c f41032b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ B f41033c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ F<DialogC3430v> f41034d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ G f41035e;

            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$onViewCreated$1$1$1$2$onSlide$1", f = "ShareLyricsActionSheetFragment.kt", l = {BR.statusBarHeight}, m = "invokeSuspend")
            public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f41036a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Pj.c f41037b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f41038c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Pj.c cVar, float f10, Continuation continuation) {
                    super(2, continuation);
                    this.f41037b = cVar;
                    this.f41038c = f10;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f41037b, this.f41038c, continuation);
                }

                @Override // p308oi.p
                public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                    return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i10 = this.f41036a;
                    if (i10 == 0) {
                        p020ai.r.b(obj);
                        Pj.c cVar = this.f41037b;
                        if (!cVar.J()) {
                            Float f10 = new Float(this.f41038c);
                            this.f41036a = 1;
                            if (cVar.I(f10, this) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p020ai.r.b(obj);
                    }
                    return Unit.f62964a;
                }
            }

            public b(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, Pj.c cVar, B b10, F f10, G g10) {
                this.f41031a = shareLyricsActionSheetFragment;
                this.f41032b = cVar;
                this.f41033c = b10;
                this.f41034d = f10;
                this.f41035e = g10;
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void b(View view, float f10) {
                androidx.lifecycle.C viewLifecycleOwner = this.f41031a.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new a(this.f41032b, f10, null), 3);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
            public final void c(View view, int i10) {
                BottomSheetBehavior<View> bottomSheetBehavior;
                if (i10 == 1) {
                    DialogC3430v dialogC3430v = this.f41034d.f62969a;
                    if (dialogC3430v != null && (bottomSheetBehavior = dialogC3430v.f41127U) != null) {
                        bottomSheetBehavior.I(this);
                    }
                    G g10 = this.f41035e;
                    if (H.g(g10)) {
                        String str = ShareLyricsActionSheetFragment.f40971b0;
                        H.d(g10, new CancellationException("User is dragging the bottomsheet. Cancel transition animations if not already complete."));
                        return;
                    }
                    return;
                }
                if (i10 != 3) {
                    return;
                }
                this.f41032b.H(null);
                String str2 = ShareLyricsActionSheetFragment.f40971b0;
                PlayerLyricsViewModel playerLyricsViewModel = this.f41031a.f40979Q;
                if (playerLyricsViewModel == null) {
                    kotlin.jvm.internal.l.m("mLyricsViewModel");
                    throw null;
                }
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.d.VISIBLE);
                this.f41033c.f62965a = true;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ImageView f41039a;

            public c(ImageView imageView) {
                this.f41039a = imageView;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                kotlin.jvm.internal.l.g(animation, "animation");
                f1.e(this.f41039a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(F f10, F f11, int i10, F f12, F f13, View view, Pj.c cVar, B b10, q qVar, Continuation continuation) {
            super(2, continuation);
            this.f41009T = f10;
            this.f41010U = f11;
            this.f41011V = i10;
            this.f41012W = f12;
            this.f41013X = f13;
            this.f41014Y = view;
            this.f41015Z = cVar;
            this.f41017a0 = b10;
            this.f41019b0 = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            B b10 = this.f41017a0;
            q qVar = this.f41019b0;
            o oVar = ShareLyricsActionSheetFragment.this.new o(this.f41009T, this.f41010U, this.f41011V, this.f41012W, this.f41013X, this.f41014Y, this.f41015Z, b10, qVar, continuation);
            oVar.f41007M = obj;
            return oVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:143:0x04f1  */
        /* JADX WARN: Code duplicated, block: B:146:0x050a A[Catch: all -> 0x0541, TryCatch #0 {all -> 0x0541, blocks: (B:144:0x0502, B:146:0x050a, B:150:0x0537, B:155:0x055e), top: B:216:0x0502 }] */
        /* JADX WARN: Code duplicated, block: B:148:0x0531  */
        /* JADX WARN: Code duplicated, block: B:232:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v45, types: [T, com.apple.android.music.common.actionsheet.lyrics.l] */
        /* JADX WARN: Type inference failed for: r2v11 */
        /* JADX WARN: Type inference failed for: r2v26, types: [T, androidx.cardview.widget.CardView] */
        /* JADX WARN: Type inference failed for: r2v55 */
        /* JADX WARN: Type inference failed for: r2v6, types: [T] */
        /* JADX WARN: Type inference failed for: r3v31, types: [android.animation.TypeConverter] */
        /* JADX WARN: Type inference failed for: r7v1, types: [T, androidx.cardview.widget.CardView] */
        /* JADX WARN: Type inference failed for: r8v0, types: [T, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b, com.google.android.material.bottomsheet.BottomSheetBehavior$c] */
        /* JADX WARN: Type inference failed for: r8v17 */
        /* JADX WARN: Type inference failed for: r8v18, types: [androidx.recyclerview.widget.LinearLayoutManager] */
        /* JADX WARN: Type inference failed for: r8v40 */
        /* JADX WARN: Type inference failed for: r8v41 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7, types: [T] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:143:0x04f1 -> B:216:0x0502). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            /*
                Method dump skipped, instruction units count: 1758
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p implements p308oi.l<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F<View> f41041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<DialogC3430v> f41042c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ q f41043d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ F<BottomSheetBehavior.c> f41044e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ F<View> f41045f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ B f41046g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ View f41047h;

        public p(F f10, F f11, q qVar, F f12, F f13, B b10, View view) {
            this.f41041b = f10;
            this.f41042c = f11;
            this.f41043d = qVar;
            this.f41044e = f12;
            this.f41045f = f13;
            this.f41046g = b10;
            this.f41047h = view;
        }

        @Override // p308oi.l
        public final Unit invoke(Throwable th2) {
            ViewGroupOverlay overlay;
            BottomSheetBehavior<View> bottomSheetBehavior;
            BottomSheetBehavior<View> bottomSheetBehavior2;
            Throwable th3 = th2;
            String str = ShareLyricsActionSheetFragment.f40971b0;
            Objects.toString(th3);
            F<DialogC3430v> f10 = this.f41042c;
            ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = ShareLyricsActionSheetFragment.this;
            if (th3 != null) {
                AbstractC6176w5 abstractC6176w5 = shareLyricsActionSheetFragment.f40978M;
                if (abstractC6176w5 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6176w5.f73757m0.setVisibility(8);
                View view = this.f41041b.f62969a;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                DialogC3430v dialogC3430v = f10.f62969a;
                if (dialogC3430v != null && (bottomSheetBehavior2 = dialogC3430v.f41127U) != null && bottomSheetBehavior2.f54409n0 == 4) {
                    this.f41043d.invoke();
                }
            }
            BottomSheetBehavior.c cVar = this.f41044e.f62969a;
            if (cVar != null) {
                cVar.toString();
                DialogC3430v dialogC3430v2 = f10.f62969a;
                if (dialogC3430v2 != null && (bottomSheetBehavior = dialogC3430v2.f41127U) != null) {
                    bottomSheetBehavior.I(cVar);
                }
            }
            View view2 = this.f41045f.f62969a;
            if (view2 != null) {
                View view3 = this.f41047h;
                ViewGroup viewGroup = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
                if (viewGroup != null && (overlay = viewGroup.getOverlay()) != null) {
                    overlay.remove(view2);
                }
            }
            if (!this.f41046g.f62965a) {
                PlayerLyricsViewModel playerLyricsViewModel = shareLyricsActionSheetFragment.f40979Q;
                if (playerLyricsViewModel == null) {
                    kotlin.jvm.internal.l.m("mLyricsViewModel");
                    throw null;
                }
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.d.VISIBLE);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F<DialogC3430v> f41048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ShareLyricsActionSheetFragment f41049b;

        public q(F<DialogC3430v> f10, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
            this.f41048a = f10;
            this.f41049b = shareLyricsActionSheetFragment;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            BottomSheetBehavior<View> bottomSheetBehavior;
            Window window;
            F<DialogC3430v> f10 = this.f41048a;
            DialogC3430v dialogC3430v = f10.f62969a;
            if (dialogC3430v != null && (window = dialogC3430v.getWindow()) != null) {
                window.setNavigationBarColor(this.f41049b.requireContext().getColor(R.color.background_color_layer1));
            }
            DialogC3430v dialogC3430v2 = f10.f62969a;
            if (dialogC3430v2 != null && (bottomSheetBehavior = dialogC3430v2.f41127U) != null) {
                bottomSheetBehavior.M(3);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f41050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ShareLyricsActionSheetFragment f41051b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f41052c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ View f41053d;

        public r(View view, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, int i10, View view2) {
            this.f41050a = view;
            this.f41051b = shareLyricsActionSheetFragment;
            this.f41052c = i10;
            this.f41053d = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            B b10 = new B();
            Pj.c cVarA = Pj.k.a(0, 7, null);
            F f10 = new F();
            F f11 = new F();
            F f12 = new F();
            F f13 = new F();
            ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f41051b;
            q qVar = new q(f12, shareLyricsActionSheetFragment);
            androidx.lifecycle.C viewLifecycleOwner = shareLyricsActionSheetFragment.getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C2925x c2925xG = E.a.g(viewLifecycleOwner);
            View view = this.f41053d;
            C1699g.c(c2925xG, null, null, shareLyricsActionSheetFragment.new o(f12, f13, this.f41052c, f11, f10, view, cVarA, b10, qVar, null), 3).G(shareLyricsActionSheetFragment.new p(f11, f12, qVar, f13, f10, b10, view));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s implements DialogInterface.OnShowListener {
        public s() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            ExtensionsKt.w(ShareLyricsActionSheetFragment.this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public t() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public u() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public v() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public w() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return ShareLyricsActionSheetFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f41059a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(w wVar) {
            super(0);
            this.f41059a = wVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f41059a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f41060a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(p020ai.k kVar) {
            super(0);
            this.f41060a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f41060a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f41061a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(p020ai.k kVar) {
            super(0);
            this.f41061a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f41061a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    public ShareLyricsActionSheetFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f40980T = a0.a(this, h3.b(PlayerCoverArtViewModel.class), new t(), new u(), new v());
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new x(new w()));
        this.f40981U = a0.a(this, h3.b(ShareLyricsLineStateViewModel.class), new y(kVarA), new z(kVarA), new A(kVarA));
        this.f40983W = -1;
        this.f40985Y = Boolean.FALSE;
        this.f40987a0 = new MutableLiveData<>();
    }

    public static final CardView e1(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, Bundle bundle, View view, View view2) {
        AbstractC6200xc abstractC6200xc;
        int i10 = 0;
        if (!bundle.getBoolean(com.apple.android.music.utils.G.f51118p)) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                AbstractC6234zc abstractC6234zc = (AbstractC6234zc) androidx.databinding.g.d(shareLyricsActionSheetFragment.getLayoutInflater(), R.layout.share_lyrics_line_overlay, viewGroup, false, androidx.databinding.g.f30585b);
                int i11 = bundle.getInt(com.apple.android.music.utils.G.f51119q);
                int iIntValue = bundle.getInt(com.apple.android.music.utils.G.f51120r);
                int i12 = bundle.getInt(com.apple.android.music.utils.G.f51121s);
                int i13 = bundle.getInt(com.apple.android.music.utils.G.f51122t);
                byte[] byteArray = bundle.getByteArray(com.apple.android.music.utils.G.f51124v);
                Bitmap bitmapDecodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length) : null;
                byte[] byteArray2 = bundle.getByteArray(com.apple.android.music.utils.G.f51123u);
                Bitmap bitmapDecodeByteArray2 = byteArray2 != null ? BitmapFactory.decodeByteArray(byteArray2, 0, byteArray2.length) : null;
                if (Build.VERSION.SDK_INT < 35) {
                    Integer value = ((MainActivityViewModel) a0.a(shareLyricsActionSheetFragment, kotlin.jvm.internal.G.f62970a.b(MainActivityViewModel.class), new com.apple.android.music.common.actionsheet.lyrics.i(shareLyricsActionSheetFragment, i10), new com.apple.android.music.common.actionsheet.lyrics.j(shareLyricsActionSheetFragment, i10), new com.apple.android.music.common.actionsheet.lyrics.k(shareLyricsActionSheetFragment)).getValue()).getLiveStatusBarHeight().getValue();
                    iIntValue -= value != null ? value.intValue() : 0;
                }
                abstractC6234zc.f74086Z.setLeft(i11);
                CardView cardView = abstractC6234zc.f74086Z;
                cardView.setTop(iIntValue);
                CustomTextView customTextView = abstractC6234zc.f74085Y;
                if (view2 != null && (abstractC6200xc = (AbstractC6200xc) androidx.databinding.g.c(view2)) != null) {
                    int width = abstractC6200xc.f73860b0.getWidth();
                    ViewGroup.LayoutParams layoutParams = customTextView.getLayoutParams();
                    layoutParams.width = width;
                    customTextView.setLayoutParams(layoutParams);
                    abstractC6234zc.o0(abstractC6200xc.f73864f0);
                }
                customTextView.setSelected(true);
                if (bitmapDecodeByteArray != null) {
                    Resources resources = viewGroup.getResources();
                    kotlin.jvm.internal.l.f(resources, "getResources(...)");
                    abstractC6234zc.f74084X.setImageDrawable(new BitmapDrawable(resources, bitmapDecodeByteArray));
                }
                ImageView imageView = abstractC6234zc.f74087a0;
                if (bitmapDecodeByteArray2 != null) {
                    Resources resources2 = viewGroup.getResources();
                    kotlin.jvm.internal.l.f(resources2, "getResources(...)");
                    imageView.setImageDrawable(new BitmapDrawable(resources2, bitmapDecodeByteArray2));
                }
                PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                f1.k(imageView);
                if (abstractC6234zc.v()) {
                    abstractC6234zc.n();
                }
                cardView.measure(View.MeasureSpec.makeMeasureSpec(i12, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(i13, C.BUFFER_FLAG_ENCRYPTED));
                cardView.layout(i11, iIntValue, i12 + i11, i13 + iIntValue);
                viewGroup.getOverlay().add(cardView);
                return cardView;
            }
        }
        return null;
    }

    public static final com.apple.android.music.common.actionsheet.lyrics.l f1(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, int i10) {
        AbstractC6200xc abstractC6200xc;
        float f10;
        AbstractC6176w5 abstractC6176w5 = shareLyricsActionSheetFragment.f40978M;
        if (abstractC6176w5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        RecyclerView.n layoutManager = abstractC6176w5.f73751g0.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iE1 = linearLayoutManager.e1();
            int iF1 = linearLayoutManager.f1();
            ArrayList arrayList = new ArrayList();
            if (iE1 <= iF1) {
                while (true) {
                    if (iE1 != i10) {
                        View viewE = linearLayoutManager.E(iE1);
                        if (viewE != null && (abstractC6200xc = (AbstractC6200xc) androidx.databinding.g.c(viewE)) != null) {
                            if (iE1 < i10) {
                                f10 = -150.0f;
                            } else {
                                f10 = iE1 > i10 ? 150.0f : 0.0f;
                            }
                            long jAbs = ((long) Math.abs(iE1 - i10)) * 40;
                            FrameLayout frameLayout = abstractC6200xc.f73857Y;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.TRANSLATION_Y, f10, 0.0f);
                            objectAnimatorOfFloat.setStartDelay(jAbs);
                            objectAnimatorOfFloat.setDuration(500L);
                            objectAnimatorOfFloat.setInterpolator(iE1 < i10 ? new DecelerateInterpolator() : new OvershootInterpolator());
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.ALPHA, 1.0f);
                            objectAnimatorOfFloat2.setStartDelay(jAbs);
                            objectAnimatorOfFloat2.setDuration(250L);
                            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
                            arrayList.add(objectAnimatorOfFloat);
                            arrayList.add(objectAnimatorOfFloat2);
                        }
                    }
                    if (iE1 == iF1) {
                        break;
                    }
                    iE1++;
                }
            }
            if (!arrayList.isEmpty()) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.start();
                return new com.apple.android.music.common.actionsheet.lyrics.l(animatorSet, null);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, com.google.android.material.bottomsheet.c, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        com.apple.android.music.ttml.g gVar;
        super.dismiss();
        if (!kotlin.jvm.internal.l.c(this.f40985Y, Boolean.TRUE) || (gVar = this.f40986Z) == null) {
            return;
        }
        gVar.a(0L, true);
    }

    public final Integer g1() {
        int i10 = this.f40983W;
        if (i10 != -1) {
            return Integer.valueOf(i10);
        }
        if (!kotlin.jvm.internal.l.c(this.f40985Y, Boolean.TRUE)) {
            PlayerLyricsViewModel playerLyricsViewModel = this.f40979Q;
            if (playerLyricsViewModel == null) {
                kotlin.jvm.internal.l.m("mLyricsViewModel");
                throw null;
            }
            if (playerLyricsViewModel.getCurrentHighlightedLine() != -1) {
                PlayerLyricsViewModel playerLyricsViewModel2 = this.f40979Q;
                if (playerLyricsViewModel2 != null) {
                    return Integer.valueOf(playerLyricsViewModel2.getCurrentHighlightedLine());
                }
                kotlin.jvm.internal.l.m("mLyricsViewModel");
                throw null;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return !getResources().getBoolean(R.bool.draws_under_system_bars) ? R.style.ShareLyricsBottomSheetDialogTheme_LightStatus : R.style.ShareLyricsBottomSheetDialogTheme;
    }

    public final ShareLyricsLineStateViewModel h1() {
        return (ShareLyricsLineStateViewModel) this.f40981U.getValue();
    }

    public final void i1() {
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(context);
        aVar.a(R.string.unable_to_share_lyrics);
        androidx.appcompat.app.d dVarCreate = aVar.setPositiveButton(R.string.ok, null).create();
        dVarCreate.setOnShowListener(new s());
        dVarCreate.show();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        com.apple.android.music.ttml.g gVar;
        kotlin.jvm.internal.l.g(dialog, "dialog");
        super.onCancel(dialog);
        if (!kotlin.jvm.internal.l.c(this.f40985Y, Boolean.TRUE) || (gVar = this.f40986Z) == null) {
            return;
        }
        gVar.a(0L, true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("BUNDLE_KEY_ITEM") : null;
        CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
        if (collectionItemView == null) {
            throw new IllegalArgumentException("You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!");
        }
        this.f40977L = collectionItemView;
        Bundle arguments2 = getArguments();
        this.f40983W = arguments2 != null ? arguments2.getInt("BUNDLE_INITIAL_SELECTED_LINE", -1) : -1;
        this.f40984X = bundle != null ? bundle.getBoolean(f40971b0, false) : false;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            boolean z10 = arguments3.getBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", false);
            if (z10) {
                p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new k(new j()));
                this.f40979Q = (PlayerLyricsViewModel) a0.a(this, kotlin.jvm.internal.G.f62970a.b(PlayerLyricsViewModel.class), new l(kVarA), new m(kVarA), new n(kVarA)).getValue();
            } else {
                this.f40979Q = (PlayerLyricsViewModel) a0.a(this, kotlin.jvm.internal.G.f62970a.b(PlayerLyricsViewModel.class), new g(), new h(), new i()).getValue();
            }
            PlayerLyricsViewModel playerLyricsViewModel = this.f40979Q;
            if (playerLyricsViewModel == null) {
                kotlin.jvm.internal.l.m("mLyricsViewModel");
                throw null;
            }
            String currentLyricsAdamId = playerLyricsViewModel.getCurrentLyricsAdamId();
            CollectionItemView collectionItemView2 = this.f40977L;
            if (collectionItemView2 == null) {
                kotlin.jvm.internal.l.m("mItemToShare");
                throw null;
            }
            boolean zC = kotlin.jvm.internal.l.c(currentLyricsAdamId, collectionItemView2.getId());
            if (!z10 || this.f40984X || zC) {
                return;
            }
            CollectionItemView collectionItemView3 = this.f40977L;
            if (collectionItemView3 == null) {
                kotlin.jvm.internal.l.m("mItemToShare");
                throw null;
            }
            if (collectionItemView3 instanceof PlaybackItem) {
                PlayerLyricsViewModel playerLyricsViewModel2 = this.f40979Q;
                if (playerLyricsViewModel2 != null) {
                    playerLyricsViewModel2.loadLyrics((PlaybackItem) collectionItemView3);
                } else {
                    kotlin.jvm.internal.l.m("mLyricsViewModel");
                    throw null;
                }
            }
        }
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC3430v dialogC3430v = new DialogC3430v(requireContext(), getTheme());
        dialogC3430v.f41125Q = 0;
        dialogC3430v.f41126T = 5;
        this.f40987a0.setValue(dialogC3430v);
        return dialogC3430v;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Carousel.b bVar;
        PlayerCoverArtViewModel.b value;
        Bitmap bitmap;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Bundle arguments = getArguments();
        this.f40985Y = arguments != null ? Boolean.valueOf(arguments.getBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", false)) : null;
        HashSet hashSetP = L.p(com.apple.android.music.utils.G.f51104a, "com.google.android.apps.messaging", "com.whatsapp", "com.facebook.katana", "com.instagram.android");
        HashSet hashSetP2 = L.p("com.apple.android.music.report.concern");
        V v9 = new V(getContext(), null, hashSetP);
        ArrayList arrayList = v9.f40897a;
        float size = 4.5f;
        if (arrayList.size() < ((float) Math.floor(4.5f))) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.app_name_margin_horiz);
            bVar = new Carousel.b(dimensionPixelSize, 0, dimensionPixelSize, 0, dimensionPixelSize);
            size = arrayList.size();
        } else {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.app_grid_end_spacing);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.smaller_margin_8);
            bVar = new Carousel.b(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize2, !hashSetP2.isEmpty() ? 0 : dimensionPixelSize3, dimensionPixelSize3);
        }
        CollectionItemView collectionItemView = this.f40977L;
        if (collectionItemView == null) {
            kotlin.jvm.internal.l.m("mItemToShare");
            throw null;
        }
        String string = getString(R.string.share_lyrics);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        e eVar = new e(this, collectionItemView, string);
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        SimpleShareDestinationEpoxyController simpleShareDestinationEpoxyController = new SimpleShareDestinationEpoxyController(activityC2871tRequireActivity, eVar, false);
        simpleShareDestinationEpoxyController.setData(v9);
        AbstractC6176w5 abstractC6176w5 = (AbstractC6176w5) androidx.databinding.g.d(inflater, R.layout.fragment_share_lyrics_action_sheet, viewGroup, false, androidx.databinding.g.f30585b);
        this.f40978M = abstractC6176w5;
        if (abstractC6176w5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w5.f73754j0.setNumViewsToShowOnScreen(size);
        AbstractC6176w5 abstractC6176w6 = this.f40978M;
        if (abstractC6176w6 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w6.f73754j0.setPadding(bVar);
        AbstractC6176w5 abstractC6176w7 = this.f40978M;
        if (abstractC6176w7 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        getActivity();
        abstractC6176w7.f73754j0.setLayoutManager(new LinearLayoutManager(0));
        AbstractC6176w5 abstractC6176w8 = this.f40978M;
        if (abstractC6176w8 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w8.f73754j0.setController(simpleShareDestinationEpoxyController);
        AbstractC6176w5 abstractC6176w9 = this.f40978M;
        if (abstractC6176w9 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w9.f73749e0.setVisibility(arrayList.size() != 0 ? 8 : 0);
        V v10 = new V(getContext(), null, hashSetP2);
        ActivityC2871t activityC2871tRequireActivity2 = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity2, "requireActivity(...)");
        SharePlatformEpoxyController sharePlatformEpoxyController = new SharePlatformEpoxyController(activityC2871tRequireActivity2, eVar);
        sharePlatformEpoxyController.setData(v10);
        AbstractC6176w5 abstractC6176w10 = this.f40978M;
        if (abstractC6176w10 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        getActivity();
        abstractC6176w10.f73755k0.setLayoutManager(new LinearLayoutManager(1));
        AbstractC6176w5 abstractC6176w11 = this.f40978M;
        if (abstractC6176w11 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w11.f73755k0.setController(sharePlatformEpoxyController);
        AbstractC6176w5 abstractC6176w12 = this.f40978M;
        if (abstractC6176w12 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        CollectionItemView collectionItemView2 = this.f40977L;
        if (collectionItemView2 == null) {
            kotlin.jvm.internal.l.m("mItemToShare");
            throw null;
        }
        abstractC6176w12.p0(collectionItemView2);
        AbstractC6176w5 abstractC6176w13 = this.f40978M;
        if (abstractC6176w13 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        BagConfig bagConfigB = C1151a.b();
        abstractC6176w13.r0(bagConfigB != null ? bagConfigB.getLyricsShareCharLimit() : BR.frequencyTxt);
        ShareLyricsLineStateViewModel shareLyricsLineStateViewModelH1 = h1();
        ActivityC2871t activityC2871tRequireActivity3 = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity3, "requireActivity(...)");
        ShareLyricsEpoxyController shareLyricsEpoxyController = new ShareLyricsEpoxyController(shareLyricsLineStateViewModelH1, activityC2871tRequireActivity3, eVar);
        AbstractC6176w5 abstractC6176w14 = this.f40978M;
        if (abstractC6176w14 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w14.f73751g0.setController(shareLyricsEpoxyController);
        this.f40982V = shareLyricsEpoxyController;
        if (!this.f40984X) {
            if (this.f40983W == -1) {
                PlayerLyricsViewModel playerLyricsViewModel = this.f40979Q;
                if (playerLyricsViewModel == null) {
                    kotlin.jvm.internal.l.m("mLyricsViewModel");
                    throw null;
                }
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.d.REQUEST_TRANSITION_PROPERTIES);
            }
            PlayerLyricsViewModel playerLyricsViewModel2 = this.f40979Q;
            if (playerLyricsViewModel2 == null) {
                kotlin.jvm.internal.l.m("mLyricsViewModel");
                throw null;
            }
            playerLyricsViewModel2.getLyricsResult().observe(getViewLifecycleOwner(), new K<Pair<? extends SongInfo.SongInfoPtr, ? extends Exception>>() { // from class: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$setupListeners$1
                /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
                @Override // androidx.lifecycle.K
                public void onChanged(Pair<? extends SongInfo.SongInfoPtr, ? extends Exception> lyricsResult) {
                    SongInfo.SongInfoNative songInfoNative;
                    String str = ShareLyricsActionSheetFragment.f40971b0;
                    Objects.toString(lyricsResult);
                    if (lyricsResult == null) {
                        return;
                    }
                    ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.this$0;
                    SongInfo.SongInfoPtr first = lyricsResult.getFirst();
                    long j10 = -1;
                    long adamId = (first == null || (songInfoNative = first.get()) == null) ? -1L : songInfoNative.getAdamId();
                    try {
                        CollectionItemView collectionItemView3 = shareLyricsActionSheetFragment.f40977L;
                        if (collectionItemView3 == null) {
                            kotlin.jvm.internal.l.m("mItemToShare");
                            throw null;
                        }
                        String id2 = collectionItemView3.getId();
                        kotlin.jvm.internal.l.f(id2, "getId(...)");
                        j10 = Long.parseLong(id2);
                        if (kotlin.jvm.internal.l.c(shareLyricsActionSheetFragment.f40985Y, Boolean.TRUE) && adamId != j10) {
                            if (adamId != j10) {
                                String str2 = ShareLyricsActionSheetFragment.f40971b0;
                                return;
                            }
                            return;
                        }
                        SongInfo.SongInfoPtr first2 = lyricsResult.getFirst();
                        if (first2 == null) {
                            String str3 = ShareLyricsActionSheetFragment.f40971b0;
                            return;
                        }
                        shareLyricsActionSheetFragment.h1().setSongInfo(first2);
                        String script = first2.get().getScript();
                        kotlin.jvm.internal.l.f(script, "getScript(...)");
                        boolean zQ = A.Q(script);
                        String query = shareLyricsActionSheetFragment.f40976H;
                        if (zQ) {
                            StringVector.StringVectorNative scriptLanguages = first2.get().getScriptLanguages();
                            kotlin.jvm.internal.l.f(scriptLanguages, "getScriptLanguages(...)");
                            kotlin.jvm.internal.l.g(query, "query");
                            long size2 = scriptLanguages.size();
                            long j11 = 0;
                            while (true) {
                                if (j11 < size2) {
                                    if (!kotlin.jvm.internal.l.c(scriptLanguages.get(j11), query)) {
                                        j11++;
                                    } else if (!kotlin.jvm.internal.l.c(first2.get().getScript(), query)) {
                                        return;
                                    }
                                }
                            }
                        } else if (!kotlin.jvm.internal.l.c(first2.get().getScript(), query)) {
                            return;
                        }
                        String str4 = ShareLyricsActionSheetFragment.f40971b0;
                        PlayerLyricsViewModel playerLyricsViewModel3 = shareLyricsActionSheetFragment.f40979Q;
                        if (playerLyricsViewModel3 != null) {
                            playerLyricsViewModel3.getLyricsResult().removeObserver(this);
                        } else {
                            kotlin.jvm.internal.l.m("mLyricsViewModel");
                            throw null;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            });
        }
        h1().getSongInfoLiveResult().observe(getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.common.actionsheet.lyrics.b
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                SongInfo.SongInfoNative songInfoNative;
                Context context;
                Resources resources;
                SongInfo.SongInfoPtr songInfoPtr = (SongInfo.SongInfoPtr) obj;
                String str = ShareLyricsActionSheetFragment.f40971b0;
                ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f41064a;
                if (songInfoPtr == null || (songInfoNative = songInfoPtr.get()) == null) {
                    shareLyricsActionSheetFragment.i1();
                } else {
                    Dk.a availableTiming = songInfoNative.getAvailableTiming();
                    int i10 = availableTiming == null ? -1 : ShareLyricsActionSheetFragment.f.f40995a[availableTiming.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        Boolean bool = shareLyricsActionSheetFragment.f40985Y;
                        Boolean bool2 = Boolean.TRUE;
                        if (kotlin.jvm.internal.l.c(bool, bool2) || ((context = shareLyricsActionSheetFragment.getContext()) != null && (resources = context.getResources()) != null && !resources.getBoolean(R.bool.share_lyrics_animate_launch))) {
                            shareLyricsActionSheetFragment.f40987a0.observe(shareLyricsActionSheetFragment.getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new n1(shareLyricsActionSheetFragment, 4)));
                        }
                        ShareLyricsEpoxyController shareLyricsEpoxyController2 = shareLyricsActionSheetFragment.f40982V;
                        if (shareLyricsEpoxyController2 != null) {
                            shareLyricsEpoxyController2.setData(songInfoNative, shareLyricsActionSheetFragment.h1().getSelectedLyricLines());
                        }
                        if (!shareLyricsActionSheetFragment.f40984X) {
                            if (kotlin.jvm.internal.l.c(shareLyricsActionSheetFragment.f40985Y, bool2)) {
                                com.apple.android.music.ttml.g gVar = new com.apple.android.music.ttml.g();
                                gVar.b(songInfoPtr, 0L);
                                shareLyricsActionSheetFragment.f40986Z = gVar;
                            }
                            Integer numG1 = shareLyricsActionSheetFragment.g1();
                            shareLyricsActionSheetFragment.h1().buildCharacterCounts(songInfoNative, numG1);
                            if (numG1 != null) {
                                int iIntValue = numG1.intValue();
                                AbstractC6176w5 abstractC6176w15 = shareLyricsActionSheetFragment.f40978M;
                                if (abstractC6176w15 == null) {
                                    kotlin.jvm.internal.l.m("mBinding");
                                    throw null;
                                }
                                RecyclerView.n layoutManager = abstractC6176w15.f73751g0.getLayoutManager();
                                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                                if (linearLayoutManager != null) {
                                    linearLayoutManager.u1(Math.max(iIntValue - 1, 0), 0);
                                }
                            }
                        }
                    } else {
                        shareLyricsActionSheetFragment.i1();
                    }
                }
                return Unit.f62964a;
            }
        }));
        h1().getLiveSelectedLines().observe(getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new Aa.a(this, 8)));
        h1().getInteractionLiveResult().observe(getViewLifecycleOwner(), new ConsumableEventObserver(null, new M0(this, 8), 1, null));
        if (kotlin.jvm.internal.l.c(this.f40985Y, Boolean.TRUE) || (value = ((PlayerCoverArtViewModel) this.f40980T.getValue()).getCoverArtLiveResult().getValue()) == null || (bitmap = value.f47116b) == null || bitmap.isRecycled()) {
            AbstractC6176w5 abstractC6176w15 = this.f40978M;
            if (abstractC6176w15 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6176w15.f73756l0.setOnResourceAction(new M(this, 3));
        } else {
            AbstractC6176w5 abstractC6176w16 = this.f40978M;
            if (abstractC6176w16 == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            abstractC6176w16.f73745a0.setArtwork(bitmap);
        }
        AbstractC6176w5 abstractC6176w17 = this.f40978M;
        if (abstractC6176w17 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w17.f30564d.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.apple.android.music.common.actionsheet.lyrics.c
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z10) {
                AbstractC6176w5 abstractC6176w18 = this.f41065a.f40978M;
                if (abstractC6176w18 == null) {
                    kotlin.jvm.internal.l.m("mBinding");
                    throw null;
                }
                abstractC6176w18.f73745a0.c(!z10);
            }
        });
        AbstractC6176w5 abstractC6176w18 = this.f40978M;
        if (abstractC6176w18 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        View view = abstractC6176w18.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        if (kotlin.jvm.internal.l.c(this.f40985Y, Boolean.TRUE)) {
            return;
        }
        f1.g(getActivity(), PlayerMainFragment.l.LYRICS);
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC6176w5 abstractC6176w5 = this.f40978M;
        if (abstractC6176w5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w5.f73751g0.z0();
        AbstractC6176w5 abstractC6176w6 = this.f40978M;
        if (abstractC6176w6 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6176w6.f73754j0.z0();
        AbstractC6176w5 abstractC6176w7 = this.f40978M;
        if (abstractC6176w7 != null) {
            abstractC6176w7.f73755k0.z0();
        } else {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC2871t activity = getActivity();
        outState.putBoolean(f40971b0, activity != null ? activity.isChangingConfigurations() : false);
        ShareLyricsEpoxyController shareLyricsEpoxyController = this.f40982V;
        if (shareLyricsEpoxyController != null) {
            shareLyricsEpoxyController.onSaveInstanceState(outState);
        }
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() instanceof PlayerActivity) {
            ActivityC2871t activity = getActivity();
            kotlin.jvm.internal.l.e(activity, "null cannot be cast to non-null type com.apple.android.music.common.activity.PlayerActivity");
            N8.e eVarD1 = ((PlayerActivity) activity).d1();
            if (eVarD1 != null) {
                CollectionItemView collectionItemView = this.f40977L;
                if (collectionItemView == null) {
                    kotlin.jvm.internal.l.m("mItemToShare");
                    throw null;
                }
                N8.s sVar = new N8.s(eVarD1, collectionItemView);
                com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                com.apple.android.music.metrics.c.i(sVar, null);
            }
        }
        if (kotlin.jvm.internal.l.c(this.f40985Y, Boolean.TRUE)) {
            return;
        }
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || resources.getBoolean(R.bool.share_lyrics_animate_launch)) {
            Integer numG1 = g1();
            if (numG1 != null) {
                ViewTreeObserverOnPreDrawListenerC6775t.a(view, new r(view, this, numG1.intValue(), view));
            } else {
                this.f40987a0.observe(getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new n1(this, 4)));
                Unit unit = Unit.f62964a;
            }
        }
    }
}
