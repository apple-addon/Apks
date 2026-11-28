package com.apple.android.music.common.actionsheet.lyrics;

import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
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
import androidx.appcompat.app.DialogInterfaceC8598d;
import androidx.cardview.widget.CardView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9190x;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10060L;
import bi.C10083v;
import com.airbnb.epoxy.Carousel;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.common.actionsheet.ActionSheetDialogFragment;
import com.apple.android.music.common.actionsheet.C11650V;
import com.apple.android.music.common.actionsheet.DialogC11724v;
import com.apple.android.music.common.actionsheet.SharePlatformEpoxyController;
import com.apple.android.music.common.actionsheet.SimpleShareDestinationEpoxyController;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.C15350g;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0095a;
import p083Dh.InterfaceC0873e;
import p086Dk.EnumC0910a;
import p087E.C0911a;
import p126Fh.C1434a;
import p134G4.C1517M;
import p149Gj.C1708A;
import p150H.C1787a;
import p212K.C3033n1;
import p262M9.C3671p;
import p282N8.C3933e;
import p282N8.C3947s;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4390w;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p334Pj.InterfaceC4684j;
import p334Pj.InterfaceC4696v;
import p377S.C5546M0;
import p389Sb.C6074j0;
import p748l8.EnumC20133a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22701w5;
import p829q8.AbstractC22725xc;
import p829q8.AbstractC22759zc;
import p837qi.C22829a;
import p865s3.AbstractC23015a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\n²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "e", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "fragmentLyricsViewModel", "activityLyricsViewModel", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ShareLyricsActionSheetFragment extends ActionSheetDialogFragment {

    /* JADX INFO: renamed from: b0 */
    public static final String f42162b0 = ShareLyricsActionSheetFragment.class + ".BUNDLE_IS_ORIENTATION_CHANGE";

    /* JADX INFO: renamed from: c0 */
    public static final C11672a f42163c0 = new C11672a(PointF.class, "position");

    /* JADX INFO: renamed from: d0 */
    public static final C11675d f42164d0 = new C11675d(Size.class, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);

    /* JADX INFO: renamed from: e0 */
    public static final C11674c f42165e0 = new C11674c();

    /* JADX INFO: renamed from: f0 */
    public static final C11673b f42166f0 = new C11673b(Float.TYPE, "scaleXY");

    /* JADX INFO: renamed from: H */
    public final String f42167H = LocaleUtil.getSystemLyricsLanguage();

    /* JADX INFO: renamed from: L */
    public CollectionItemView f42168L;

    /* JADX INFO: renamed from: M */
    public AbstractC22701w5 f42169M;

    /* JADX INFO: renamed from: Q */
    public PlayerLyricsViewModel f42170Q;

    /* JADX INFO: renamed from: T */
    public final C9163d0 f42171T;

    /* JADX INFO: renamed from: U */
    public final C9163d0 f42172U;

    /* JADX INFO: renamed from: V */
    public ShareLyricsEpoxyController f42173V;

    /* JADX INFO: renamed from: W */
    public int f42174W;

    /* JADX INFO: renamed from: X */
    public boolean f42175X;

    /* JADX INFO: renamed from: Y */
    public Boolean f42176Y;

    /* JADX INFO: renamed from: Z */
    public C15350g f42177Z;

    /* JADX INFO: renamed from: a0 */
    public final MutableLiveData<DialogC11724v> f42178a0;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$A */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11671A extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f42180b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11671A(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42180b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42180b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ShareLyricsActionSheetFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11672a extends Property<View, PointF> {
        @Override // android.util.Property
        public final PointF get(View view) {
            View view2 = view;
            C19981l.m26525g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF topLeft = pointF;
            C19981l.m26525g(view2, "view");
            C19981l.m26525g(topLeft, "topLeft");
            int iM29134b = C22829a.m29134b(topLeft.x);
            view2.setTop(C22829a.m29134b(topLeft.y));
            view2.setLeft(iM29134b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11673b extends Property<View, Float> {
        @Override // android.util.Property
        public final Float get(View view) {
            View view2 = view;
            C19981l.m26525g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Float f10) {
            View view2 = view;
            float fFloatValue = f10.floatValue();
            C19981l.m26525g(view2, "view");
            view2.setScaleX(fFloatValue);
            view2.setScaleY(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11674c implements TypeEvaluator<Size> {
        @Override // android.animation.TypeEvaluator
        public final Size evaluate(float f10, Size size, Size size2) {
            Size startValue = size;
            Size endValue = size2;
            C19981l.m26525g(startValue, "startValue");
            C19981l.m26525g(endValue, "endValue");
            return new Size(C22829a.m29134b(((endValue.getWidth() - startValue.getWidth()) * f10) + startValue.getWidth()), C22829a.m29134b((f10 * (endValue.getHeight() - startValue.getHeight())) + startValue.getHeight()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11675d extends Property<View, Size> {
        @Override // android.util.Property
        public final Size get(View view) {
            View view2 = view;
            C19981l.m26525g(view2, "view");
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, Size size) {
            View view2 = view;
            Size dimen = size;
            C19981l.m26525g(view2, "view");
            C19981l.m26525g(dimen, "dimen");
            view2.measure(View.MeasureSpec.makeMeasureSpec(dimen.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(dimen.getHeight(), C16311C.BUFFER_FLAG_ENCRYPTED));
            view2.layout(view2.getLeft(), view2.getTop(), dimen.getWidth() + view2.getLeft(), dimen.getHeight() + view2.getTop());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public final class C11676e extends C11931r {

        /* JADX INFO: renamed from: W */
        public static final /* synthetic */ int f42181W = 0;

        /* JADX INFO: renamed from: T */
        public final CollectionItemView f42182T;

        /* JADX INFO: renamed from: U */
        public final String f42183U;

        /* JADX INFO: renamed from: V */
        public final /* synthetic */ ShareLyricsActionSheetFragment f42184V;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC0873e {
            public a() {
            }

            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                Intent shareIntent = (Intent) obj;
                C19981l.m26525g(shareIntent, "shareIntent");
                C11676e c11676e = C11676e.this;
                Intent intentCreateChooser = Intent.createChooser(shareIntent, c11676e.f42183U);
                intentCreateChooser.addFlags(268435456);
                if (shareIntent.resolveActivity(c11676e.m16067K().getPackageManager()) != null) {
                    EnumC13331b.m16906M(c11676e.m16067K());
                    c11676e.m16067K().startActivity(intentCreateChooser);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11676e(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, CollectionItemView itemToShare, String str) {
            super(shareLyricsActionSheetFragment.requireContext(), null);
            C19981l.m26525g(itemToShare, "itemToShare");
            this.f42184V = shareLyricsActionSheetFragment;
            this.f42182T = itemToShare;
            this.f42183U = str;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00e2 A[RETURN] */
        @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
        /* JADX INFO: renamed from: z */
        public final void mo2737z(int i10, View view, CollectionItemView shareOptionItem) {
            int i11;
            Object objM32279j;
            int i12 = 3;
            C19981l.m26525g(shareOptionItem, "shareOptionItem");
            C19981l.m26525g(view, "view");
            String str = ShareLyricsActionSheetFragment.f42162b0;
            ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f42184V;
            SortedSet<Integer> selectedLyricLines = shareLyricsActionSheetFragment.m15932h1().getSelectedLyricLines();
            if (selectedLyricLines.isEmpty()) {
                DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(m16067K());
                aVar.m11192a(R.string.no_lyrics_selected_to_share);
                aVar.setPositiveButton(R.string.ok, null).m11195d();
                return;
            }
            SongInfo.SongInfoPtr value = shareLyricsActionSheetFragment.m15932h1().getSongInfoLiveResult().getValue();
            if (value != null) {
                i11 = R.string.ok;
                SongInfo.SongInfoNative songInfoNative = value.get();
                if (songInfoNative != null) {
                    String id2 = shareOptionItem.getId();
                    boolean zM26521c = C19981l.m26521c(id2, "moreOptions");
                    CollectionItemView collectionItemView = this.f42182T;
                    if (zM26521c) {
                        objM32279j = C11931r.m16052J(collectionItemView).m32279j(new a(), C1434a.f4452e);
                    } else {
                        if (C19981l.m26521c(id2, "reportConcern")) {
                            Bundle bundle = new Bundle();
                            DialogHostFragmentKt.m15259b(bundle);
                            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE, EnumC20133a.CONCERN_TYPE_LYRICS.toString());
                            bundle.putString(ReportConcernViewModel.BUNDLE_KEY_ID, collectionItemView.getId());
                            bundle.putString(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER, songInfoNative.getLyricsId());
                            bundle.putString(ReportConcernViewModel.REQUEST_PARAM_LINE_ID, C10083v.m14454j0(selectedLyricLines, ",", null, null, null, 62));
                            C3671p.f12510a.getClass();
                            C4390w c4390wM5689f = C3671p.m5689f(view, true);
                            if (c4390wM5689f != null) {
                                C3671p.m5699p(c4390wM5689f, R.id.report_concern_fragment, bundle, null, null, 12);
                                objM32279j = Unit.f64582a;
                            } else {
                                objM32279j = null;
                            }
                        } else {
                            InterfaceC9131C viewLifecycleOwner = shareLyricsActionSheetFragment.getViewLifecycleOwner();
                            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                            C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C11704e(songInfoNative, this, selectedLyricLines, shareOptionItem, shareLyricsActionSheetFragment, value, null), 3).mo6129G(new C6074j0(this, i12));
                            objM32279j = Unit.f64582a;
                        }
                        if (objM32279j != null) {
                            return;
                        }
                    }
                    if (objM32279j != null) {
                        return;
                    }
                } else {
                    i11 = i11;
                }
            } else {
                i11 = R.string.ok;
            }
            new IllegalStateException("SongInfo is null in ShareLyricsLineStateViewModel.");
            DialogInterfaceC8598d.a aVar2 = new DialogInterfaceC8598d.a(m16067K());
            aVar2.m11192a(R.string.share_lyrics_general_error);
            aVar2.setPositiveButton(i11, null).m11195d();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C11677f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42186a;

        static {
            int[] iArr = new int[EnumC0910a.values().length];
            try {
                iArr[EnumC0910a.Line.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0910a.Word.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f42186a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11678g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11678g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11679h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11679h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11680i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11680i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11681j extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11681j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ShareLyricsActionSheetFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11682k extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11681j f42191a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11682k(C11681j c11681j) {
            super(0);
            this.f42191a = c11681j;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f42191a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11683l extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42192a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11683l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42192a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f42192a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11684m extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42193a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11684m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42193a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42193a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11685n extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f42195b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11685n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42195b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42195b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ShareLyricsActionSheetFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$onViewCreated$1$1$1", m24904f = "ShareLyricsActionSheetFragment.kt", m24905l = {C13449BR.spotlightTitle, C13449BR.useBigFont, 470, 492, 1399, 595, 595, 617}, m24906m = "invokeSuspend")
    public static final class C11686o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: H */
        public int f42196H;

        /* JADX INFO: renamed from: L */
        public int f42197L;

        /* JADX INFO: renamed from: M */
        public /* synthetic */ Object f42198M;

        /* JADX INFO: renamed from: T */
        public final /* synthetic */ C19964F<DialogC11724v> f42200T;

        /* JADX INFO: renamed from: U */
        public final /* synthetic */ C19964F<BottomSheetBehavior.AbstractC17558c> f42201U;

        /* JADX INFO: renamed from: V */
        public final /* synthetic */ int f42202V;

        /* JADX INFO: renamed from: W */
        public final /* synthetic */ C19964F<View> f42203W;

        /* JADX INFO: renamed from: X */
        public final /* synthetic */ C19964F<View> f42204X;

        /* JADX INFO: renamed from: Y */
        public final /* synthetic */ View f42205Y;

        /* JADX INFO: renamed from: Z */
        public final /* synthetic */ C4677c f42206Z;

        /* JADX INFO: renamed from: a */
        public Object f42207a;

        /* JADX INFO: renamed from: a0 */
        public final /* synthetic */ C19960B f42208a0;

        /* JADX INFO: renamed from: b */
        public Object f42209b;

        /* JADX INFO: renamed from: b0 */
        public final /* synthetic */ C11688q f42210b0;

        /* JADX INFO: renamed from: c */
        public Object f42211c;

        /* JADX INFO: renamed from: d */
        public Object f42212d;

        /* JADX INFO: renamed from: e */
        public Object f42213e;

        /* JADX INFO: renamed from: f */
        public Object f42214f;

        /* JADX INFO: renamed from: g */
        public C19964F f42215g;

        /* JADX INFO: renamed from: h */
        public ObjectAnimator f42216h;

        /* JADX INFO: renamed from: j */
        public InterfaceC4696v f42217j;

        /* JADX INFO: renamed from: k */
        public InterfaceC4684j f42218k;

        /* JADX INFO: renamed from: l */
        public int f42219l;

        /* JADX INFO: renamed from: x */
        public int f42220x;

        /* JADX INFO: renamed from: y */
        public int f42221y;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends RecyclerView.AbstractC9418s {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4052G f42222a;

            public a(InterfaceC4052G interfaceC4052G) {
                this.f42222a = interfaceC4052G;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
            /* JADX INFO: renamed from: a */
            public final void mo13322a(RecyclerView recyclerView, int i10) {
                if (i10 == 1) {
                    recyclerView.m13482l0(this);
                    InterfaceC4052G interfaceC4052G = this.f42222a;
                    if (C4054H.m6148g(interfaceC4052G)) {
                        String str = ShareLyricsActionSheetFragment.f42162b0;
                        C4054H.m6145d(interfaceC4052G, new CancellationException("User is scrolling the RecyclerView. Cancel transition animations if not already complete."));
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends BottomSheetBehavior.AbstractC17558c {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ShareLyricsActionSheetFragment f42223a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4677c f42224b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ C19960B f42225c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ C19964F<DialogC11724v> f42226d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC4052G f42227e;

            /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$b$a */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$onViewCreated$1$1$1$2$onSlide$1", m24904f = "ShareLyricsActionSheetFragment.kt", m24905l = {C13449BR.statusBarHeight}, m24906m = "invokeSuspend")
            public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public int f42228a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C4677c f42229b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f42230c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C4677c c4677c, float f10, Continuation continuation) {
                    super(2, continuation);
                    this.f42229b = c4677c;
                    this.f42230c = f10;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.f42229b, this.f42230c, continuation);
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i10 = this.f42228a;
                    if (i10 == 0) {
                        C8541r.m11034b(obj);
                        C4677c c4677c = this.f42229b;
                        if (!c4677c.mo6943J()) {
                            Float f10 = new Float(this.f42230c);
                            this.f42228a = 1;
                            if (c4677c.mo6942I(f10, this) == enumC18475a) {
                                return enumC18475a;
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
            }

            public b(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, C4677c c4677c, C19960B c19960b, C19964F c19964f, InterfaceC4052G interfaceC4052G) {
                this.f42223a = shareLyricsActionSheetFragment;
                this.f42224b = c4677c;
                this.f42225c = c19960b;
                this.f42226d = c19964f;
                this.f42227e = interfaceC4052G;
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
            /* JADX INFO: renamed from: b */
            public final void mo15934b(View view, float f10) {
                InterfaceC9131C viewLifecycleOwner = this.f42223a.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new a(this.f42224b, f10, null), 3);
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC17558c
            /* JADX INFO: renamed from: c */
            public final void mo15935c(View view, int i10) {
                BottomSheetBehavior<View> bottomSheetBehavior;
                if (i10 == 1) {
                    DialogC11724v dialogC11724v = this.f42226d.f64587a;
                    if (dialogC11724v != null && (bottomSheetBehavior = dialogC11724v.f42319U) != null) {
                        bottomSheetBehavior.m22235I(this);
                    }
                    InterfaceC4052G interfaceC4052G = this.f42227e;
                    if (C4054H.m6148g(interfaceC4052G)) {
                        String str = ShareLyricsActionSheetFragment.f42162b0;
                        C4054H.m6145d(interfaceC4052G, new CancellationException("User is dragging the bottomsheet. Cancel transition animations if not already complete."));
                        return;
                    }
                    return;
                }
                if (i10 != 3) {
                    return;
                }
                this.f42224b.mo6941H(null);
                String str2 = ShareLyricsActionSheetFragment.f42162b0;
                PlayerLyricsViewModel playerLyricsViewModel = this.f42223a.f42170Q;
                if (playerLyricsViewModel == null) {
                    C19981l.m26531m("mLyricsViewModel");
                    throw null;
                }
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.EnumC13895d.VISIBLE);
                this.f42225c.f64583a = true;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$o$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ImageView f42231a;

            public c(ImageView imageView) {
                this.f42231a = imageView;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                C19981l.m26525g(animation, "animation");
                C13658f1.m17312e(this.f42231a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11686o(C19964F c19964f, C19964F c19964f2, int i10, C19964F c19964f3, C19964F c19964f4, View view, C4677c c4677c, C19960B c19960b, C11688q c11688q, Continuation continuation) {
            super(2, continuation);
            this.f42200T = c19964f;
            this.f42201U = c19964f2;
            this.f42202V = i10;
            this.f42203W = c19964f3;
            this.f42204X = c19964f4;
            this.f42205Y = view;
            this.f42206Z = c4677c;
            this.f42208a0 = c19960b;
            this.f42210b0 = c11688q;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19960B c19960b = this.f42208a0;
            C11688q c11688q = this.f42210b0;
            C11686o c11686o = ShareLyricsActionSheetFragment.this.new C11686o(this.f42200T, this.f42201U, this.f42202V, this.f42203W, this.f42204X, this.f42205Y, this.f42206Z, c19960b, c11688q, continuation);
            c11686o.f42198M = obj;
            return c11686o;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11686o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            /*
                Method dump skipped, instruction units count: 1758
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.C11686o.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11687p implements InterfaceC21233l<Throwable, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19964F<View> f42233b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<DialogC11724v> f42234c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11688q f42235d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19964F<BottomSheetBehavior.AbstractC17558c> f42236e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C19964F<View> f42237f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C19960B f42238g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ View f42239h;

        public C11687p(C19964F c19964f, C19964F c19964f2, C11688q c11688q, C19964F c19964f3, C19964F c19964f4, C19960B c19960b, View view) {
            this.f42233b = c19964f;
            this.f42234c = c19964f2;
            this.f42235d = c11688q;
            this.f42236e = c19964f3;
            this.f42237f = c19964f4;
            this.f42238g = c19960b;
            this.f42239h = view;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Throwable th2) {
            ViewGroupOverlay overlay;
            BottomSheetBehavior<View> bottomSheetBehavior;
            BottomSheetBehavior<View> bottomSheetBehavior2;
            Throwable th3 = th2;
            String str = ShareLyricsActionSheetFragment.f42162b0;
            Objects.toString(th3);
            C19964F<DialogC11724v> c19964f = this.f42234c;
            ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = ShareLyricsActionSheetFragment.this;
            if (th3 != null) {
                AbstractC22701w5 abstractC22701w5 = shareLyricsActionSheetFragment.f42169M;
                if (abstractC22701w5 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22701w5.f75465m0.setVisibility(8);
                View view = this.f42233b.f64587a;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                DialogC11724v dialogC11724v = c19964f.f64587a;
                if (dialogC11724v != null && (bottomSheetBehavior2 = dialogC11724v.f42319U) != null && bottomSheetBehavior2.f55859n0 == 4) {
                    this.f42235d.invoke();
                }
            }
            BottomSheetBehavior.AbstractC17558c abstractC17558c = this.f42236e.f64587a;
            if (abstractC17558c != null) {
                abstractC17558c.toString();
                DialogC11724v dialogC11724v2 = c19964f.f64587a;
                if (dialogC11724v2 != null && (bottomSheetBehavior = dialogC11724v2.f42319U) != null) {
                    bottomSheetBehavior.m22235I(abstractC17558c);
                }
            }
            View view2 = this.f42237f.f64587a;
            if (view2 != null) {
                View view3 = this.f42239h;
                ViewGroup viewGroup = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
                if (viewGroup != null && (overlay = viewGroup.getOverlay()) != null) {
                    overlay.remove(view2);
                }
            }
            if (!this.f42238g.f64583a) {
                PlayerLyricsViewModel playerLyricsViewModel = shareLyricsActionSheetFragment.f42170Q;
                if (playerLyricsViewModel == null) {
                    C19981l.m26531m("mLyricsViewModel");
                    throw null;
                }
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.EnumC13895d.VISIBLE);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11688q implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19964F<DialogC11724v> f42240a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ShareLyricsActionSheetFragment f42241b;

        public C11688q(C19964F<DialogC11724v> c19964f, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment) {
            this.f42240a = c19964f;
            this.f42241b = shareLyricsActionSheetFragment;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            BottomSheetBehavior<View> bottomSheetBehavior;
            Window window;
            C19964F<DialogC11724v> c19964f = this.f42240a;
            DialogC11724v dialogC11724v = c19964f.f64587a;
            if (dialogC11724v != null && (window = dialogC11724v.getWindow()) != null) {
                window.setNavigationBarColor(this.f42241b.requireContext().getColor(R.color.background_color_layer1));
            }
            DialogC11724v dialogC11724v2 = c19964f.f64587a;
            if (dialogC11724v2 != null && (bottomSheetBehavior = dialogC11724v2.f42319U) != null) {
                bottomSheetBehavior.m22239M(3);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class RunnableC11689r implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f42242a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ShareLyricsActionSheetFragment f42243b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f42244c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ View f42245d;

        public RunnableC11689r(View view, ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, int i10, View view2) {
            this.f42242a = view;
            this.f42243b = shareLyricsActionSheetFragment;
            this.f42244c = i10;
            this.f42245d = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C19960B c19960b = new C19960B();
            C4677c c4677cM6971a = C4685k.m6971a(0, 7, null);
            C19964F c19964f = new C19964F();
            C19964F c19964f2 = new C19964F();
            C19964F c19964f3 = new C19964F();
            C19964F c19964f4 = new C19964F();
            ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f42243b;
            C11688q c11688q = new C11688q(c19964f3, shareLyricsActionSheetFragment);
            InterfaceC9131C viewLifecycleOwner = shareLyricsActionSheetFragment.getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C9190x c9190xM1575g = C0911a.m1575g(viewLifecycleOwner);
            View view = this.f42245d;
            C4101g.m6221c(c9190xM1575g, null, null, shareLyricsActionSheetFragment.new C11686o(c19964f3, c19964f4, this.f42244c, c19964f2, c19964f, view, c4677cM6971a, c19960b, c11688q, null), 3).mo6129G(shareLyricsActionSheetFragment.new C11687p(c19964f2, c19964f3, c11688q, c19964f4, c19964f, c19960b, view));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class DialogInterfaceOnShowListenerC11690s implements DialogInterface.OnShowListener {
        public DialogInterfaceOnShowListenerC11690s() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            ExtensionsKt.m19317w(ShareLyricsActionSheetFragment.this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11691t extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C11691t() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$u */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11692u extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C11692u() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$v */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11693v extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C11693v() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = ShareLyricsActionSheetFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$w */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11694w extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C11694w() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ShareLyricsActionSheetFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$x */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11695x extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11694w f42251a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11695x(C11694w c11694w) {
            super(0);
            this.f42251a = c11694w;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f42251a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$y */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11696y extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42252a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11696y(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42252a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f42252a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$z */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11697z extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f42253a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11697z(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f42253a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f42253a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public ShareLyricsActionSheetFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f42171T = C9009a0.m12306a(this, c19966h.mo26494b(PlayerCoverArtViewModel.class), new C11691t(), new C11692u(), new C11693v());
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11695x(new C11694w()));
        this.f42172U = C9009a0.m12306a(this, c19966h.mo26494b(ShareLyricsLineStateViewModel.class), new C11696y(interfaceC8534kM11030a), new C11697z(interfaceC8534kM11030a), new C11671A(interfaceC8534kM11030a));
        this.f42174W = -1;
        this.f42176Y = Boolean.FALSE;
        this.f42178a0 = new MutableLiveData<>();
    }

    /* JADX INFO: renamed from: e1 */
    public static final CardView m15929e1(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, Bundle bundle, View view, View view2) {
        AbstractC22725xc abstractC22725xc;
        int i10 = 0;
        if (!bundle.getBoolean(C15495G.f52497p)) {
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                AbstractC22759zc abstractC22759zc = (AbstractC22759zc) C8878g.m11715d(shareLyricsActionSheetFragment.getLayoutInflater(), R.layout.share_lyrics_line_overlay, viewGroup, false, C8878g.f31039b);
                int i11 = bundle.getInt(C15495G.f52498q);
                int iIntValue = bundle.getInt(C15495G.f52499r);
                int i12 = bundle.getInt(C15495G.f52500s);
                int i13 = bundle.getInt(C15495G.f52501t);
                byte[] byteArray = bundle.getByteArray(C15495G.f52503v);
                Bitmap bitmapDecodeByteArray = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length) : null;
                byte[] byteArray2 = bundle.getByteArray(C15495G.f52502u);
                Bitmap bitmapDecodeByteArray2 = byteArray2 != null ? BitmapFactory.decodeByteArray(byteArray2, 0, byteArray2.length) : null;
                if (Build.VERSION.SDK_INT < 35) {
                    Integer value = ((MainActivityViewModel) C9009a0.m12306a(shareLyricsActionSheetFragment, C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C11708i(shareLyricsActionSheetFragment, i10), new C11709j(shareLyricsActionSheetFragment, i10), new C11710k(shareLyricsActionSheetFragment)).getValue()).getLiveStatusBarHeight().getValue();
                    iIntValue -= value != null ? value.intValue() : 0;
                }
                abstractC22759zc.f75794Z.setLeft(i11);
                CardView cardView = abstractC22759zc.f75794Z;
                cardView.setTop(iIntValue);
                CustomTextView customTextView = abstractC22759zc.f75793Y;
                if (view2 != null && (abstractC22725xc = (AbstractC22725xc) C8878g.m11714c(view2)) != null) {
                    int width = abstractC22725xc.f75568b0.getWidth();
                    ViewGroup.LayoutParams layoutParams = customTextView.getLayoutParams();
                    layoutParams.width = width;
                    customTextView.setLayoutParams(layoutParams);
                    abstractC22759zc.mo28565o0(abstractC22725xc.f75572f0);
                }
                customTextView.setSelected(true);
                if (bitmapDecodeByteArray != null) {
                    Resources resources = viewGroup.getResources();
                    C19981l.m26524f(resources, "getResources(...)");
                    abstractC22759zc.f75792X.setImageDrawable(new BitmapDrawable(resources, bitmapDecodeByteArray));
                }
                ImageView imageView = abstractC22759zc.f75795a0;
                if (bitmapDecodeByteArray2 != null) {
                    Resources resources2 = viewGroup.getResources();
                    C19981l.m26524f(resources2, "getResources(...)");
                    imageView.setImageDrawable(new BitmapDrawable(resources2, bitmapDecodeByteArray2));
                }
                PorterDuff.Mode mode = PorterDuff.Mode.ADD;
                C13658f1.m17318k(imageView);
                if (abstractC22759zc.mo11696v()) {
                    abstractC22759zc.m11694n();
                }
                cardView.measure(View.MeasureSpec.makeMeasureSpec(i12, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(i13, C16311C.BUFFER_FLAG_ENCRYPTED));
                cardView.layout(i11, iIntValue, i12 + i11, i13 + iIntValue);
                viewGroup.getOverlay().add(cardView);
                return cardView;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f1 */
    public static final C11711l m15930f1(ShareLyricsActionSheetFragment shareLyricsActionSheetFragment, int i10) {
        AbstractC22725xc abstractC22725xc;
        float f10;
        AbstractC22701w5 abstractC22701w5 = shareLyricsActionSheetFragment.f42169M;
        if (abstractC22701w5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        RecyclerView.AbstractC9413n layoutManager = abstractC22701w5.f75459g0.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iM13398e1 = linearLayoutManager.m13398e1();
            int iM13400f1 = linearLayoutManager.m13400f1();
            ArrayList arrayList = new ArrayList();
            if (iM13398e1 <= iM13400f1) {
                while (true) {
                    if (iM13398e1 != i10) {
                        View viewMo13383E = linearLayoutManager.mo13383E(iM13398e1);
                        if (viewMo13383E != null && (abstractC22725xc = (AbstractC22725xc) C8878g.m11714c(viewMo13383E)) != null) {
                            if (iM13398e1 < i10) {
                                f10 = -150.0f;
                            } else {
                                f10 = iM13398e1 > i10 ? 150.0f : 0.0f;
                            }
                            long jAbs = ((long) Math.abs(iM13398e1 - i10)) * 40;
                            FrameLayout frameLayout = abstractC22725xc.f75565Y;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.TRANSLATION_Y, f10, 0.0f);
                            objectAnimatorOfFloat.setStartDelay(jAbs);
                            objectAnimatorOfFloat.setDuration(500L);
                            objectAnimatorOfFloat.setInterpolator(iM13398e1 < i10 ? new DecelerateInterpolator() : new OvershootInterpolator());
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) View.ALPHA, 1.0f);
                            objectAnimatorOfFloat2.setStartDelay(jAbs);
                            objectAnimatorOfFloat2.setDuration(250L);
                            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
                            arrayList.add(objectAnimatorOfFloat);
                            arrayList.add(objectAnimatorOfFloat2);
                        }
                    }
                    if (iM13398e1 == iM13400f1) {
                        break;
                    }
                    iM13398e1++;
                }
            }
            if (!arrayList.isEmpty()) {
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.start();
                return new C11711l(animatorSet, null);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, com.google.android.material.bottomsheet.C17563c, androidx.fragment.app.DialogFragment
    public final void dismiss() {
        C15350g c15350g;
        super.dismiss();
        if (!C19981l.m26521c(this.f42176Y, Boolean.TRUE) || (c15350g = this.f42177Z) == null) {
            return;
        }
        c15350g.m19232a(0L, true);
    }

    /* JADX INFO: renamed from: g1 */
    public final Integer m15931g1() {
        int i10 = this.f42174W;
        if (i10 != -1) {
            return Integer.valueOf(i10);
        }
        if (!C19981l.m26521c(this.f42176Y, Boolean.TRUE)) {
            PlayerLyricsViewModel playerLyricsViewModel = this.f42170Q;
            if (playerLyricsViewModel == null) {
                C19981l.m26531m("mLyricsViewModel");
                throw null;
            }
            if (playerLyricsViewModel.getCurrentHighlightedLine() != -1) {
                PlayerLyricsViewModel playerLyricsViewModel2 = this.f42170Q;
                if (playerLyricsViewModel2 != null) {
                    return Integer.valueOf(playerLyricsViewModel2.getCurrentHighlightedLine());
                }
                C19981l.m26531m("mLyricsViewModel");
                throw null;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return !getResources().getBoolean(R.bool.draws_under_system_bars) ? R.style.ShareLyricsBottomSheetDialogTheme_LightStatus : R.style.ShareLyricsBottomSheetDialogTheme;
    }

    /* JADX INFO: renamed from: h1 */
    public final ShareLyricsLineStateViewModel m15932h1() {
        return (ShareLyricsLineStateViewModel) this.f42172U.getValue();
    }

    /* JADX INFO: renamed from: i1 */
    public final void m15933i1() {
        Context context = getContext();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(context);
        aVar.m11192a(R.string.unable_to_share_lyrics);
        DialogInterfaceC8598d dialogInterfaceC8598dCreate = aVar.setPositiveButton(R.string.ok, null).create();
        dialogInterfaceC8598dCreate.setOnShowListener(new DialogInterfaceOnShowListenerC11690s());
        dialogInterfaceC8598dCreate.show();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialog) {
        C15350g c15350g;
        C19981l.m26525g(dialog, "dialog");
        super.onCancel(dialog);
        if (!C19981l.m26521c(this.f42176Y, Boolean.TRUE) || (c15350g = this.f42177Z) == null) {
            return;
        }
        c15350g.m19232a(0L, true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("BUNDLE_KEY_ITEM") : null;
        CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
        if (collectionItemView == null) {
            throw new IllegalArgumentException("You must pass in a CollectionItemView to share through the arguments Bundle of this fragment!");
        }
        this.f42168L = collectionItemView;
        Bundle arguments2 = getArguments();
        this.f42174W = arguments2 != null ? arguments2.getInt("BUNDLE_INITIAL_SELECTED_LINE", -1) : -1;
        this.f42175X = bundle != null ? bundle.getBoolean(f42162b0, false) : false;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            boolean z10 = arguments3.getBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", false);
            if (z10) {
                InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11682k(new C11681j()));
                this.f42170Q = (PlayerLyricsViewModel) C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class), new C11683l(interfaceC8534kM11030a), new C11684m(interfaceC8534kM11030a), new C11685n(interfaceC8534kM11030a)).getValue();
            } else {
                this.f42170Q = (PlayerLyricsViewModel) C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class), new C11678g(), new C11679h(), new C11680i()).getValue();
            }
            PlayerLyricsViewModel playerLyricsViewModel = this.f42170Q;
            if (playerLyricsViewModel == null) {
                C19981l.m26531m("mLyricsViewModel");
                throw null;
            }
            String currentLyricsAdamId = playerLyricsViewModel.getCurrentLyricsAdamId();
            CollectionItemView collectionItemView2 = this.f42168L;
            if (collectionItemView2 == null) {
                C19981l.m26531m("mItemToShare");
                throw null;
            }
            boolean zM26521c = C19981l.m26521c(currentLyricsAdamId, collectionItemView2.getId());
            if (!z10 || this.f42175X || zM26521c) {
                return;
            }
            CollectionItemView collectionItemView3 = this.f42168L;
            if (collectionItemView3 == null) {
                C19981l.m26531m("mItemToShare");
                throw null;
            }
            if (collectionItemView3 instanceof PlaybackItem) {
                PlayerLyricsViewModel playerLyricsViewModel2 = this.f42170Q;
                if (playerLyricsViewModel2 != null) {
                    playerLyricsViewModel2.loadLyrics((PlaybackItem) collectionItemView3);
                } else {
                    C19981l.m26531m("mLyricsViewModel");
                    throw null;
                }
            }
        }
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        DialogC11724v dialogC11724v = new DialogC11724v(requireContext(), getTheme());
        dialogC11724v.f42317Q = 0;
        dialogC11724v.f42318T = 5;
        this.f42178a0.setValue(dialogC11724v);
        return dialogC11724v;
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Carousel.C10380b c10380b;
        PlayerCoverArtViewModel.C13890b value;
        Bitmap bitmap;
        C19981l.m26525g(inflater, "inflater");
        Bundle arguments = getArguments();
        this.f42176Y = arguments != null ? Boolean.valueOf(arguments.getBoolean("BUNDLE_LYRICS_LOAD_REQUESTED", false)) : null;
        HashSet hashSetM14333p = C10060L.m14333p(C15495G.f52482a, "com.google.android.apps.messaging", "com.whatsapp", "com.facebook.katana", "com.instagram.android");
        HashSet hashSetM14333p2 = C10060L.m14333p("com.apple.android.music.report.concern");
        C11650V c11650v = new C11650V(getContext(), null, hashSetM14333p);
        ArrayList arrayList = c11650v.f42088a;
        float size = 4.5f;
        if (arrayList.size() < ((float) Math.floor(4.5f))) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.app_name_margin_horiz);
            c10380b = new Carousel.C10380b(dimensionPixelSize, 0, dimensionPixelSize, 0, dimensionPixelSize);
            size = arrayList.size();
        } else {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.app_grid_end_spacing);
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.smaller_margin_8);
            c10380b = new Carousel.C10380b(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize2, !hashSetM14333p2.isEmpty() ? 0 : dimensionPixelSize3, dimensionPixelSize3);
        }
        CollectionItemView collectionItemView = this.f42168L;
        if (collectionItemView == null) {
            C19981l.m26531m("mItemToShare");
            throw null;
        }
        String string = getString(R.string.share_lyrics);
        C19981l.m26524f(string, "getString(...)");
        C11676e c11676e = new C11676e(this, collectionItemView, string);
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        SimpleShareDestinationEpoxyController simpleShareDestinationEpoxyController = new SimpleShareDestinationEpoxyController(activityC9033tRequireActivity, c11676e, false);
        simpleShareDestinationEpoxyController.setData(c11650v);
        AbstractC22701w5 abstractC22701w5 = (AbstractC22701w5) C8878g.m11715d(inflater, R.layout.fragment_share_lyrics_action_sheet, viewGroup, false, C8878g.f31039b);
        this.f42169M = abstractC22701w5;
        if (abstractC22701w5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w5.f75462j0.setNumViewsToShowOnScreen(size);
        AbstractC22701w5 abstractC22701w6 = this.f42169M;
        if (abstractC22701w6 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w6.f75462j0.setPadding(c10380b);
        AbstractC22701w5 abstractC22701w7 = this.f42169M;
        if (abstractC22701w7 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        getActivity();
        abstractC22701w7.f75462j0.setLayoutManager(new LinearLayoutManager(0));
        AbstractC22701w5 abstractC22701w8 = this.f42169M;
        if (abstractC22701w8 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w8.f75462j0.setController(simpleShareDestinationEpoxyController);
        AbstractC22701w5 abstractC22701w9 = this.f42169M;
        if (abstractC22701w9 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w9.f75457e0.setVisibility(arrayList.size() != 0 ? 8 : 0);
        C11650V c11650v2 = new C11650V(getContext(), null, hashSetM14333p2);
        ActivityC9033t activityC9033tRequireActivity2 = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity2, "requireActivity(...)");
        SharePlatformEpoxyController sharePlatformEpoxyController = new SharePlatformEpoxyController(activityC9033tRequireActivity2, c11676e);
        sharePlatformEpoxyController.setData(c11650v2);
        AbstractC22701w5 abstractC22701w10 = this.f42169M;
        if (abstractC22701w10 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        getActivity();
        abstractC22701w10.f75463k0.setLayoutManager(new LinearLayoutManager(1));
        AbstractC22701w5 abstractC22701w11 = this.f42169M;
        if (abstractC22701w11 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w11.f75463k0.setController(sharePlatformEpoxyController);
        AbstractC22701w5 abstractC22701w12 = this.f42169M;
        if (abstractC22701w12 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        CollectionItemView collectionItemView2 = this.f42168L;
        if (collectionItemView2 == null) {
            C19981l.m26531m("mItemToShare");
            throw null;
        }
        abstractC22701w12.mo29072p0(collectionItemView2);
        AbstractC22701w5 abstractC22701w13 = this.f42169M;
        if (abstractC22701w13 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        abstractC22701w13.mo29074r0(bagConfigM3016b != null ? bagConfigM3016b.getLyricsShareCharLimit() : C13449BR.frequencyTxt);
        ShareLyricsLineStateViewModel shareLyricsLineStateViewModelM15932h1 = m15932h1();
        ActivityC9033t activityC9033tRequireActivity3 = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity3, "requireActivity(...)");
        ShareLyricsEpoxyController shareLyricsEpoxyController = new ShareLyricsEpoxyController(shareLyricsLineStateViewModelM15932h1, activityC9033tRequireActivity3, c11676e);
        AbstractC22701w5 abstractC22701w14 = this.f42169M;
        if (abstractC22701w14 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w14.f75459g0.setController(shareLyricsEpoxyController);
        this.f42173V = shareLyricsEpoxyController;
        if (!this.f42175X) {
            if (this.f42174W == -1) {
                PlayerLyricsViewModel playerLyricsViewModel = this.f42170Q;
                if (playerLyricsViewModel == null) {
                    C19981l.m26531m("mLyricsViewModel");
                    throw null;
                }
                playerLyricsViewModel.notifyShareLyricsLifetime(PlayerLyricsViewModel.EnumC13895d.REQUEST_TRANSITION_PROPERTIES);
            }
            PlayerLyricsViewModel playerLyricsViewModel2 = this.f42170Q;
            if (playerLyricsViewModel2 == null) {
                C19981l.m26531m("mLyricsViewModel");
                throw null;
            }
            playerLyricsViewModel2.getLyricsResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<Pair<? extends SongInfo.SongInfoPtr, ? extends Exception>>() { // from class: com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$setupListeners$1
                /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(Pair<? extends SongInfo.SongInfoPtr, ? extends Exception> lyricsResult) {
                    SongInfo.SongInfoNative songInfoNative;
                    String str = ShareLyricsActionSheetFragment.f42162b0;
                    Objects.toString(lyricsResult);
                    if (lyricsResult == null) {
                        return;
                    }
                    ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.this$0;
                    SongInfo.SongInfoPtr first = lyricsResult.getFirst();
                    long j10 = -1;
                    long adamId = (first == null || (songInfoNative = first.get()) == null) ? -1L : songInfoNative.getAdamId();
                    try {
                        CollectionItemView collectionItemView3 = shareLyricsActionSheetFragment.f42168L;
                        if (collectionItemView3 == null) {
                            C19981l.m26531m("mItemToShare");
                            throw null;
                        }
                        String id2 = collectionItemView3.getId();
                        C19981l.m26524f(id2, "getId(...)");
                        j10 = Long.parseLong(id2);
                        if (C19981l.m26521c(shareLyricsActionSheetFragment.f42176Y, Boolean.TRUE) && adamId != j10) {
                            if (adamId != j10) {
                                String str2 = ShareLyricsActionSheetFragment.f42162b0;
                                return;
                            }
                            return;
                        }
                        SongInfo.SongInfoPtr first2 = lyricsResult.getFirst();
                        if (first2 == null) {
                            String str3 = ShareLyricsActionSheetFragment.f42162b0;
                            return;
                        }
                        shareLyricsActionSheetFragment.m15932h1().setSongInfo(first2);
                        String script = first2.get().getScript();
                        C19981l.m26524f(script, "getScript(...)");
                        boolean zM2860Q = C1708A.m2860Q(script);
                        String query = shareLyricsActionSheetFragment.f42167H;
                        if (zM2860Q) {
                            StringVector.StringVectorNative scriptLanguages = first2.get().getScriptLanguages();
                            C19981l.m26524f(scriptLanguages, "getScriptLanguages(...)");
                            C19981l.m26525g(query, "query");
                            long size2 = scriptLanguages.size();
                            long j11 = 0;
                            while (true) {
                                if (j11 < size2) {
                                    if (!C19981l.m26521c(scriptLanguages.get(j11), query)) {
                                        j11++;
                                    } else if (!C19981l.m26521c(first2.get().getScript(), query)) {
                                        return;
                                    }
                                }
                            }
                        } else if (!C19981l.m26521c(first2.get().getScript(), query)) {
                            return;
                        }
                        String str4 = ShareLyricsActionSheetFragment.f42162b0;
                        PlayerLyricsViewModel playerLyricsViewModel3 = shareLyricsActionSheetFragment.f42170Q;
                        if (playerLyricsViewModel3 != null) {
                            playerLyricsViewModel3.getLyricsResult().removeObserver(this);
                        } else {
                            C19981l.m26531m("mLyricsViewModel");
                            throw null;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            });
        }
        m15932h1().getSongInfoLiveResult().observe(getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.common.actionsheet.lyrics.b
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                SongInfo.SongInfoNative songInfoNative;
                Context context;
                Resources resources;
                SongInfo.SongInfoPtr songInfoPtr = (SongInfo.SongInfoPtr) obj;
                String str = ShareLyricsActionSheetFragment.f42162b0;
                ShareLyricsActionSheetFragment shareLyricsActionSheetFragment = this.f42256a;
                if (songInfoPtr == null || (songInfoNative = songInfoPtr.get()) == null) {
                    shareLyricsActionSheetFragment.m15933i1();
                } else {
                    EnumC0910a availableTiming = songInfoNative.getAvailableTiming();
                    int i10 = availableTiming == null ? -1 : ShareLyricsActionSheetFragment.C11677f.f42186a[availableTiming.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        Boolean bool = shareLyricsActionSheetFragment.f42176Y;
                        Boolean bool2 = Boolean.TRUE;
                        if (C19981l.m26521c(bool, bool2) || ((context = shareLyricsActionSheetFragment.getContext()) != null && (resources = context.getResources()) != null && !resources.getBoolean(R.bool.share_lyrics_animate_launch))) {
                            shareLyricsActionSheetFragment.f42178a0.observe(shareLyricsActionSheetFragment.getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new C3033n1(shareLyricsActionSheetFragment, 4)));
                        }
                        ShareLyricsEpoxyController shareLyricsEpoxyController2 = shareLyricsActionSheetFragment.f42173V;
                        if (shareLyricsEpoxyController2 != null) {
                            shareLyricsEpoxyController2.setData(songInfoNative, shareLyricsActionSheetFragment.m15932h1().getSelectedLyricLines());
                        }
                        if (!shareLyricsActionSheetFragment.f42175X) {
                            if (C19981l.m26521c(shareLyricsActionSheetFragment.f42176Y, bool2)) {
                                C15350g c15350g = new C15350g();
                                c15350g.m19233b(songInfoPtr, 0L);
                                shareLyricsActionSheetFragment.f42177Z = c15350g;
                            }
                            Integer numM15931g1 = shareLyricsActionSheetFragment.m15931g1();
                            shareLyricsActionSheetFragment.m15932h1().buildCharacterCounts(songInfoNative, numM15931g1);
                            if (numM15931g1 != null) {
                                int iIntValue = numM15931g1.intValue();
                                AbstractC22701w5 abstractC22701w15 = shareLyricsActionSheetFragment.f42169M;
                                if (abstractC22701w15 == null) {
                                    C19981l.m26531m("mBinding");
                                    throw null;
                                }
                                RecyclerView.AbstractC9413n layoutManager = abstractC22701w15.f75459g0.getLayoutManager();
                                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                                if (linearLayoutManager != null) {
                                    linearLayoutManager.mo13417u1(Math.max(iIntValue - 1, 0), 0);
                                }
                            }
                        }
                    } else {
                        shareLyricsActionSheetFragment.m15933i1();
                    }
                }
                return Unit.f64582a;
            }
        }));
        m15932h1().getLiveSelectedLines().observe(getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new C0095a(this, 8)));
        m15932h1().getInteractionLiveResult().observe(getViewLifecycleOwner(), new ConsumableEventObserver(null, new C5546M0(this, 8), 1, null));
        if (C19981l.m26521c(this.f42176Y, Boolean.TRUE) || (value = ((PlayerCoverArtViewModel) this.f42171T.getValue()).getCoverArtLiveResult().getValue()) == null || (bitmap = value.f48394b) == null || bitmap.isRecycled()) {
            AbstractC22701w5 abstractC22701w15 = this.f42169M;
            if (abstractC22701w15 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22701w15.f75464l0.setOnResourceAction(new C1517M(this, 3));
        } else {
            AbstractC22701w5 abstractC22701w16 = this.f42169M;
            if (abstractC22701w16 == null) {
                C19981l.m26531m("mBinding");
                throw null;
            }
            abstractC22701w16.f75453a0.setArtwork(bitmap);
        }
        AbstractC22701w5 abstractC22701w17 = this.f42169M;
        if (abstractC22701w17 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w17.f31017d.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.apple.android.music.common.actionsheet.lyrics.c
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z10) {
                AbstractC22701w5 abstractC22701w18 = this.f42257a.f42169M;
                if (abstractC22701w18 == null) {
                    C19981l.m26531m("mBinding");
                    throw null;
                }
                abstractC22701w18.f75453a0.m17254c(!z10);
            }
        });
        AbstractC22701w5 abstractC22701w18 = this.f42169M;
        if (abstractC22701w18 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        View view = abstractC22701w18.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        if (C19981l.m26521c(this.f42176Y, Boolean.TRUE)) {
            return;
        }
        C13658f1.m17314g(getActivity(), PlayerMainFragment.EnumC13745l.LYRICS);
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22701w5 abstractC22701w5 = this.f42169M;
        if (abstractC22701w5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w5.f75459g0.m14892z0();
        AbstractC22701w5 abstractC22701w6 = this.f42169M;
        if (abstractC22701w6 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22701w6.f75462j0.m14892z0();
        AbstractC22701w5 abstractC22701w7 = this.f42169M;
        if (abstractC22701w7 != null) {
            abstractC22701w7.f75463k0.m14892z0();
        } else {
            C19981l.m26531m("mBinding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        ActivityC9033t activity = getActivity();
        outState.putBoolean(f42162b0, activity != null ? activity.isChangingConfigurations() : false);
        ShareLyricsEpoxyController shareLyricsEpoxyController = this.f42173V;
        if (shareLyricsEpoxyController != null) {
            shareLyricsEpoxyController.onSaveInstanceState(outState);
        }
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Resources resources;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() instanceof PlayerActivity) {
            ActivityC9033t activity = getActivity();
            C19981l.m26523e(activity, "null cannot be cast to non-null type com.apple.android.music.common.activity.PlayerActivity");
            C3933e c3933eM15991d1 = ((PlayerActivity) activity).m15991d1();
            if (c3933eM15991d1 != null) {
                CollectionItemView collectionItemView = this.f42168L;
                if (collectionItemView == null) {
                    C19981l.m26531m("mItemToShare");
                    throw null;
                }
                C3947s c3947s = new C3947s(c3933eM15991d1, collectionItemView);
                EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                C13332c.m16938i(c3947s, null);
            }
        }
        if (C19981l.m26521c(this.f42176Y, Boolean.TRUE)) {
            return;
        }
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null || resources.getBoolean(R.bool.share_lyrics_animate_launch)) {
            Integer numM15931g1 = m15931g1();
            if (numM15931g1 != null) {
                ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC11689r(view, this, numM15931g1.intValue(), view));
            } else {
                this.f42178a0.observe(getViewLifecycleOwner(), new ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0(new C3033n1(this, 4)));
                Unit unit = Unit.f64582a;
            }
        }
    }
}
