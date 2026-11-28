package com.apple.android.music.profiles;

import ai.C8543t;
import ai.InterfaceC8527d;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9142L;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10055G;
import bi.C10075n;
import bi.C10076o;
import bi.C10080s;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10467u;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.C10392J;
import com.airbnb.epoxy.C10395M;
import com.airbnb.epoxy.InterfaceC10405X;
import com.airbnb.epoxy.InterfaceC10425h0;
import com.airbnb.epoxy.ViewOnClickListenerC10448q0;
import com.apple.android.music.C12386g0;
import com.apple.android.music.C12566l;
import com.apple.android.music.C13212m;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15566i1;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p006A6.C0084j;
import p006A6.C0085k;
import p134G4.C1509E;
import p174I3.C2190J;
import p195J3.C2495e;
import p196J4.C2718i1;
import p201J9.InterfaceC2854a;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.C3934f;
import p377S.C5516B0;
import p505Y7.C7943b;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p710j8.C19360w;
import p712ja.C19458r;
import p712ja.C19465u0;
import p733ka.C19876d;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22736y6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 U2\u00020\u0001:\u0002VWB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0010*\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00192\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b,\u0010+J-\u00102\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001400H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010&J\u0017\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020\u00102\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b?\u0010@JW\u0010H\u001a\u00020\u0010*\u00020A2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00100B2\u0014\b\u0004\u0010F\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100B2\u0014\b\u0004\u0010G\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100BH\u0086\bø\u0001\u0000¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006X"}, m26487d2 = {"Lcom/apple/android/music/profiles/ArtistEpoxyController;", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "LJ9/a;", "playlistSession", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "<init>", "(Landroidx/lifecycle/C;Landroid/content/Context;LJ9/a;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V", "Lq8/y6;", "binding", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artist", "", "centerCropMotionIfNecessary", "(Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/view/TextureView;", "", "videoAssetUrl", "artistName", "createAndAssignMotionManager", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "views", "", "filterFeaturedContent", "([Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "logConcertBadgeImpressions", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getUberHeaderArtworkUrl", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "pauseMotion", "()V", "restartMotion", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "data", "", "isAddMusicMode", "", "selectedItemIds", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V", "addAboutSection", "Lcom/apple/android/music/common/t0;", "getViewController", "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;", "", "targetViewId", "", "percentage", "onTitleScrolled", "(IF)V", "entity", "isActionbarOverlay", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "Lcom/airbnb/epoxy/l$a;", "handleViewAttached", "handleViewDetached", "headerPageHParamBasicTypes", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "isAboutSectionExpanded", "Z", "Companion", "c", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistEpoxyController extends BaseProfileEpoxyController {
    public static final int $stable = 8;
    private static final float HEADER_PARALLAX_MULTIPLIER = 0.7f;
    private static final String TAG = "ArtistEpoxyController";
    private final Context context;
    private boolean isAboutSectionExpanded;
    private final C7943b mMotionMgrRegistry;
    private final C10395M mVisibilityTracker;

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14008a implements InterfaceC9130B {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9131C f48797a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArtistEpoxyController f48798b;

        public C14008a(InterfaceC9131C interfaceC9131C, ArtistEpoxyController artistEpoxyController) {
            this.f48797a = interfaceC9131C;
            this.f48798b = artistEpoxyController;
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f48798b.pauseMotion();
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = ArtistEpoxyController.TAG;
            this.f48797a.getLifecycle().mo12772d(this);
        }

        @InterfaceC9142L(AbstractC9187u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f48798b.restartMotion();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14009b extends C11950t0 {

        /* JADX INFO: renamed from: Z */
        public final Context f48799Z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14009b(Context context) {
            super(context, null);
            C19981l.m26525g(context, "context");
            this.f48799Z = context;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistEpoxyController$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14011d extends C12386g0 {

        /* JADX INFO: renamed from: V */
        public final /* synthetic */ MediaEntity f48801V;

        public C14011d(MediaEntity mediaEntity) {
            this.f48801V = mediaEntity;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void mo2366u(AbstractC10432l.a vh2) {
            String str;
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22736y6 abstractC22736y6 = viewDataBinding instanceof AbstractC22736y6 ? (AbstractC22736y6) viewDataBinding : null;
            if (abstractC22736y6 == null || (str = abstractC22736y6.f75637i0) == null) {
                return;
            }
            ArtistEpoxyController artistEpoxyController = ArtistEpoxyController.this;
            MediaEntity mediaEntity = this.f48801V;
            artistEpoxyController.centerCropMotionIfNecessary(abstractC22736y6, mediaEntity);
            TextureView videoTexture = abstractC22736y6.f75634f0;
            C19981l.m26524f(videoTexture, "videoTexture");
            artistEpoxyController.createAndAssignMotionManager(videoTexture, str, mediaEntity.getTitle());
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void mo10216v(AbstractC10432l.a vh2) {
            C19981l.m26525g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f38088a;
            AbstractC22736y6 abstractC22736y6 = viewDataBinding instanceof AbstractC22736y6 ? (AbstractC22736y6) viewDataBinding : null;
            if (abstractC22736y6 != null) {
                TextureView textureView = abstractC22736y6.f75634f0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
                if (textureViewSurfaceTextureListenerC7945d != null) {
                    textureViewSurfaceTextureListenerC7945d.m10406e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistEpoxyController$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14012e implements InterfaceC10425h0<C12386g0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f48802a;

        public C14012e(boolean z10) {
            this.f48802a = z10;
        }

        @Override // com.airbnb.epoxy.InterfaceC10425h0
        /* JADX INFO: renamed from: a */
        public final void mo4045a(AbstractC10432l abstractC10432l, AbstractC10432l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
            AbstractC22736y6 abstractC22736y6 = viewDataBinding instanceof AbstractC22736y6 ? (AbstractC22736y6) viewDataBinding : null;
            if (abstractC22736y6 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC22736y6.f75634f0.getSurfaceTextureListener();
                if (abstractC22736y6.f75637i0 == null || !(surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d) || this.f48802a) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = ArtistEpoxyController.TAG;
                    ((TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener).mo7364c();
                }
                if (f10 > 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (!textureViewSurfaceTextureListenerC7945d.mo7364c()) {
                        String unused2 = ArtistEpoxyController.TAG;
                        textureViewSurfaceTextureListenerC7945d.mo7363b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener;
                    if (textureViewSurfaceTextureListenerC7945d2.mo7364c()) {
                        String unused3 = ArtistEpoxyController.TAG;
                        textureViewSurfaceTextureListenerC7945d2.mo7362a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistEpoxyController$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewOnLayoutChangeListenerC14013f implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextureView f48803a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextureViewSurfaceTextureListenerC7945d f48804b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C5516B0 f48805c;

        public ViewOnLayoutChangeListenerC14013f(TextureView textureView, TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d, C5516B0 c5516b0) {
            this.f48803a = textureView;
            this.f48804b = textureViewSurfaceTextureListenerC7945d;
            this.f48805c = c5516b0;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            if (this.f48803a.getSurfaceTextureListener() == this.f48804b) {
                this.f48805c.invoke(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles.ArtistEpoxyController$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14014g extends C12386g0 {

        /* JADX INFO: renamed from: U */
        public final /* synthetic */ InterfaceC21233l<AbstractC10432l.a, Unit> f48806U;

        /* JADX INFO: renamed from: V */
        public final /* synthetic */ InterfaceC21233l<AbstractC10432l.a, Unit> f48807V;

        /* JADX WARN: Multi-variable type inference failed */
        public C14014g(InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l, InterfaceC21233l<? super AbstractC10432l.a, Unit> interfaceC21233l2) {
            this.f48806U = interfaceC21233l;
            this.f48807V = interfaceC21233l2;
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: E */
        public final void mo2366u(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            this.f48806U.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D
        /* JADX INFO: renamed from: F */
        public final void mo10216v(AbstractC10467u abstractC10467u) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) abstractC10467u;
            C19981l.m26525g(vh2, "vh");
            this.f48807V.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: u */
        public final void mo2366u(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            this.f48806U.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.AbstractC10382D, com.airbnb.epoxy.AbstractC10469w
        /* JADX INFO: renamed from: v */
        public final void mo10216v(Object obj) {
            AbstractC10432l.a vh2 = (AbstractC10432l.a) obj;
            C19981l.m26525g(vh2, "vh");
            this.f48807V.invoke(vh2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistEpoxyController(InterfaceC9131C viewLifecycleOwner, Context context, InterfaceC2854a interfaceC2854a, BaseProfileEpoxyController.InterfaceC14029b interfaceC14029b) {
        super(context, interfaceC2854a, 0, interfaceC14029b, 4, null);
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(context, "context");
        this.context = context;
        this.mVisibilityTracker = new C10395M();
        this.mMotionMgrRegistry = new C7943b();
        viewLifecycleOwner.getLifecycle().mo12769a(new C14008a(viewLifecycleOwner, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$18(ArtistEpoxyController artistEpoxyController, C12566l c12566l, AbstractC10432l.a aVar, View view, int i10) {
        artistEpoxyController.isAboutSectionExpanded = !artistEpoxyController.isAboutSectionExpanded;
        artistEpoxyController.setData(artistEpoxyController.getCurrentData(), Boolean.valueOf(artistEpoxyController.getIsAddMusicMode()), artistEpoxyController.getSelectedItemIds());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$19(ArtistEpoxyController artistEpoxyController, C12566l c12566l, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            artistEpoxyController.configureAboutImpression();
            C3932d impressionLogger = artistEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6029b(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
                return;
            }
            return;
        }
        C3932d impressionLogger2 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger2 != null) {
            impressionLogger2.m6037j(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
        C3932d impressionLogger3 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger3 != null) {
            impressionLogger3.m6039l(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$20(ArtistEpoxyController artistEpoxyController, C13212m c13212m, AbstractC10432l.a aVar, View view, int i10) {
        artistEpoxyController.isAboutSectionExpanded = !artistEpoxyController.isAboutSectionExpanded;
        artistEpoxyController.setData(artistEpoxyController.getCurrentData(), Boolean.valueOf(artistEpoxyController.getIsAddMusicMode()), artistEpoxyController.getSelectedItemIds());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$21(ArtistEpoxyController artistEpoxyController, C13212m c13212m, AbstractC10432l.a aVar, int i10) {
        if (i10 == 4) {
            artistEpoxyController.configureAboutImpression();
            C3932d impressionLogger = artistEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6029b(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
                return;
            }
            return;
        }
        C3932d impressionLogger2 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger2 != null) {
            impressionLogger2.m6037j(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
        C3932d impressionLogger3 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger3 != null) {
            impressionLogger3.m6039l(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(final ArtistEpoxyController artistEpoxyController, final MediaEntity mediaEntity, C12386g0 c12386g0, AbstractC10432l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f38088a : null;
        AbstractC22736y6 abstractC22736y6 = viewDataBinding instanceof AbstractC22736y6 ? (AbstractC22736y6) viewDataBinding : null;
        if (abstractC22736y6 != null) {
            ImageButton imageButton = abstractC22736y6.f75631c0;
            imageButton.setVisibility(0);
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArtistEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$1(this.f48994a, mediaEntity, view);
                }
            });
            abstractC22736y6.f75626X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArtistEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$2(mediaEntity, artistEpoxyController, i10, view);
                }
            });
        }
        artistEpoxyController.logConcertBadgeImpressions(mediaEntity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$1(ArtistEpoxyController artistEpoxyController, MediaEntity item, View view) {
        Relationship relationship;
        C14009b c14009b = new C14009b(artistEpoxyController.context);
        String recommendationId = artistEpoxyController.getRecommendationId();
        C19981l.m26525g(item, "item");
        BaseActivity baseActivityM16067K = c14009b.m16067K();
        String id2 = item.getId();
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        HashMap map = new HashMap();
        int contentType = item.getContentType();
        C3931c.Companion.getClass();
        map.put("kind", C3931c.c.m6024a(contentType));
        EnumC13331b.m16921t(baseActivityM16067K, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY, id2, null, null, map);
        Map<String, Relationship> relationships = item.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null) ? null : relationship.getEntities();
        if (entities == null || entities.length == 0) {
            return;
        }
        C3934f.a aVar = new C3934f.a();
        aVar.f13431a = false;
        aVar.f13432b = false;
        aVar.f13433c = recommendationId;
        C3934f c3934fM6042a = aVar.m6042a();
        C13606L0 c13606l0 = C13606L0.f47246a;
        MediaEntity mediaEntity = entities[0];
        c13606l0.getClass();
        C13606L0.m17207B(mediaEntity, c14009b.f48799Z, c3934fM6042a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4$lambda$3$lambda$2(MediaEntity mediaEntity, ArtistEpoxyController artistEpoxyController, int i10, View view) {
        Meta meta;
        Integer count;
        Map<String, Relationship> views = mediaEntity.getViews();
        Concert concert = null;
        Relationship relationship = views != null ? views.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS) : null;
        if (relationship != null && (meta = relationship.getMeta()) != null && (count = meta.getCount()) != null && count.intValue() == 1) {
            MediaEntity[] entities = relationship.getEntities();
            MediaEntity mediaEntity2 = entities != null ? (MediaEntity) C10075n.m14359S(entities) : null;
            if (mediaEntity2 instanceof Concert) {
                concert = (Concert) mediaEntity2;
            }
        }
        if (concert == null) {
            BaseProfileEpoxyController.InterfaceC14029b controllerCallbacks = artistEpoxyController.getControllerCallbacks();
            if (controllerCallbacks != null) {
                controllerCallbacks.mo17601A(artistEpoxyController.getFirstConcertShelfEpoxyIndex());
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, artistEpoxyController.getRecommendationId());
        C11950t0 profilePageViewController = artistEpoxyController.getProfilePageViewController();
        C19981l.m26522d(view);
        profilePageViewController.mo2719j(concert, view, i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void centerCropMotionIfNecessary(AbstractC22736y6 binding, MediaEntity artist) {
        C8543t c8543t = C19876d.f64268a;
        float aspectRatio = C19876d.a.m26335c(this.context, artist).getAspectRatio();
        TypedValue typedValue = new TypedValue();
        this.context.getResources().getValue(R.dimen.header_page_h_aspect_ratio, typedValue, true);
        float f10 = typedValue.getFloat();
        if (aspectRatio != f10) {
            TextureView videoTexture = binding.f75634f0;
            C19981l.m26524f(videoTexture, "videoTexture");
            C15566i1.m19450r(videoTexture, aspectRatio, f10);
            return;
        }
        TextureView videoTexture2 = binding.f75634f0;
        C19981l.m26524f(videoTexture2, "videoTexture");
        C15566i1 c15566i1 = C15566i1.f52682b;
        Matrix matrix = new Matrix();
        if (videoTexture2.getTransform(matrix).isIdentity()) {
            return;
        }
        matrix.reset();
        videoTexture2.setTransform(matrix);
        videoTexture2.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createAndAssignMotionManager(TextureView textureView, String str, String str2) {
        TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d = surfaceTextureListener instanceof TextureViewSurfaceTextureListenerC7945d ? (TextureViewSurfaceTextureListenerC7945d) surfaceTextureListener : null;
        if (textureViewSurfaceTextureListenerC7945d != null) {
            textureViewSurfaceTextureListenerC7945d.m10406e();
        }
        TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d2 = new TextureViewSurfaceTextureListenerC7945d(str, this.mMotionMgrRegistry, null, str2, 52);
        C5516B0 c5516b0 = new C5516B0(textureViewSurfaceTextureListenerC7945d2, 5);
        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            c5516b0.invoke(textureView);
        } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
            textureView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC14013f(textureView, textureViewSurfaceTextureListenerC7945d2, c5516b0));
        } else if (textureView.getSurfaceTextureListener() == textureViewSurfaceTextureListenerC7945d2) {
            c5516b0.invoke(textureView);
        }
        textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC7945d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAndAssignMotionManager$lambda$17$lambda$15(TextureViewSurfaceTextureListenerC7945d textureViewSurfaceTextureListenerC7945d, View view) {
        C19981l.m26525g(view, "<this>");
        textureViewSurfaceTextureListenerC7945d.m10407f(view.getWidth(), view.getHeight());
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    private final List<String> filterFeaturedContent(String[] content, Map<String, Relationship> views) {
        boolean z10;
        Relationship relationship;
        ArrayList arrayList = new ArrayList();
        C10080s.m14401E(arrayList, content);
        int i10 = 0;
        if (!C10075n.m14354N(content, BaseProfileEpoxyController.FEATURED_RELEASE)) {
            z10 = false;
        } else {
            MediaEntity[] entities = (views == null || (relationship = views.get(BaseProfileEpoxyController.FEATURED_RELEASE)) == null) ? null : relationship.getEntities();
            if (entities == null || entities.length == 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        while (i10 < arrayList.size() - 1) {
            if (((String) arrayList.get(i10)).equals(BaseProfileEpoxyController.LATEST_RELEASE) && z10) {
                arrayList.remove(i10);
                i10--;
            }
            i10++;
        }
        if (!C19360w.m25663c()) {
            arrayList.remove(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS);
            arrayList.remove(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
        }
        return arrayList;
    }

    private final String getUberHeaderArtworkUrl(MediaEntity artist) {
        C8543t c8543t = C19876d.f64268a;
        Context context = this.context;
        C19981l.m26525g(artist, "mediaEntity");
        EditorialVideo editorialVideo = artist.getEditorialVideo(C19876d.a.m26335c(context, artist));
        if (!C19465u0.m25821c()) {
            return C19876d.a.m26339g(this.context, artist);
        }
        String strM25349j = C19120e.m25349j(editorialVideo != null ? editorialVideo.getPreviewFrameImageUrl() : null, EnumC19326a.SPECIFIC_RECTANGLE);
        return strM25349j == null ? C19876d.a.m26339g(this.context, artist) : strM25349j;
    }

    private final void logConcertBadgeImpressions(MediaEntity artist) {
        Map<String, Boolean> mapM14318o;
        Relationship relationship;
        Meta meta;
        Relationship relationship2;
        Meta meta2;
        Map<String, Relationship> views = artist.getViews();
        Integer count = (views == null || (relationship2 = views.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) == null || (meta2 = relationship2.getMeta()) == null) ? null : meta2.getCount();
        Map<String, Relationship> views2 = artist.getViews();
        Integer count2 = (views2 == null || (relationship = views2.get(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS)) == null || (meta = relationship.getMeta()) == null) ? null : meta.getCount();
        if (count == null || count.intValue() <= 0) {
            mapM14318o = (count2 == null || count2.intValue() <= 0) ? null : C10055G.m14318o(new Pair("On Tour", Boolean.TRUE));
        } else {
            mapM14318o = C10055G.m14318o(new Pair("Nearby Shows", Boolean.TRUE));
        }
        if (mapM14318o != null) {
            C3931c.b bVar = new C3931c.b();
            bVar.f13401a = artist.getId();
            bVar.f13402b = EnumC13331b.ACTION_CONTEXT_BUTTON;
            C3931c.c cVar = C3931c.Companion;
            int contentType = artist.getContentType();
            cVar.getClass();
            bVar.f13403c = C3931c.c.m6024a(contentType);
            bVar.f13409i = artist.getKind();
            bVar.m6023b(System.currentTimeMillis());
            bVar.f13408h = artist.getTitle();
            bVar.f13415o = mapM14318o;
            bVar.f13413m = false;
            bVar.f13412l = false;
            C3932d impressionLogger = getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.m6035h(bVar.m6022a(), null);
            }
        }
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void addAboutSection() {
        Attributes attributes;
        String origin;
        AbstractC10469w<?> abstractC10469w;
        Attributes attributes2;
        String[] genreNames;
        MediaEntity currentData = getCurrentData();
        if (!(currentData instanceof Artist) || (attributes = currentData.getAttributes()) == null || attributes.getArtistBio() == null) {
            return;
        }
        Attributes attributes3 = currentData.getAttributes();
        String[] genreNames2 = attributes3 != null ? attributes3.getGenreNames() : null;
        String str = (genreNames2 == null || genreNames2.length == 0 || (attributes2 = currentData.getAttributes()) == null || (genreNames = attributes2.getGenreNames()) == null) ? null : genreNames[0];
        if (getWidthRatio() < 1.0f) {
            C12566l c12566l = new C12566l();
            c12566l.m14988p("about_section");
            Attributes attributes4 = currentData.getAttributes();
            String artistBio = attributes4 != null ? attributes4.getArtistBio() : null;
            c12566l.m14991t();
            c12566l.f44838x = artistBio;
            String string = getCtx().getString(R.string.about);
            c12566l.m14991t();
            c12566l.f44837l = string;
            Attributes attributes5 = currentData.getAttributes();
            Boolean boolIsGroup = attributes5 != null ? attributes5.getIsGroup() : null;
            c12566l.m14991t();
            c12566l.f44830H = boolIsGroup;
            Attributes attributes6 = currentData.getAttributes();
            String bornOrFormed = attributes6 != null ? attributes6.getBornOrFormed() : null;
            c12566l.m14991t();
            c12566l.f44831L = bornOrFormed;
            Attributes attributes7 = currentData.getAttributes();
            origin = attributes7 != null ? attributes7.getOrigin() : null;
            c12566l.m14991t();
            c12566l.f44839y = origin;
            c12566l.m14991t();
            c12566l.f44832M = str;
            Boolean boolValueOf = Boolean.valueOf(this.isAboutSectionExpanded);
            c12566l.m14991t();
            c12566l.f44834T = boolValueOf;
            C0084j c0084j = new C0084j(this);
            c12566l.m14991t();
            c12566l.f44835U = new ViewOnClickListenerC10448q0(c0084j);
            C0085k c0085k = new C0085k(this);
            c12566l.m14991t();
            c12566l.f44836k = c0085k;
            float widthRatio = getWidthRatio();
            c12566l.m14991t();
            c12566l.f44833Q = widthRatio;
            abstractC10469w = c12566l;
        } else {
            C13212m c13212m = new C13212m();
            c13212m.m14988p("about_section");
            Attributes attributes8 = currentData.getAttributes();
            String artistBio2 = attributes8 != null ? attributes8.getArtistBio() : null;
            c13212m.m14991t();
            c13212m.f46565x = artistBio2;
            String string2 = getCtx().getString(R.string.about);
            c13212m.m14991t();
            c13212m.f46564l = string2;
            Attributes attributes9 = currentData.getAttributes();
            Boolean boolIsGroup2 = attributes9 != null ? attributes9.getIsGroup() : null;
            c13212m.m14991t();
            c13212m.f46558H = boolIsGroup2;
            Attributes attributes10 = currentData.getAttributes();
            String bornOrFormed2 = attributes10 != null ? attributes10.getBornOrFormed() : null;
            c13212m.m14991t();
            c13212m.f46559L = bornOrFormed2;
            Attributes attributes11 = currentData.getAttributes();
            origin = attributes11 != null ? attributes11.getOrigin() : null;
            c13212m.m14991t();
            c13212m.f46566y = origin;
            c13212m.m14991t();
            c13212m.f46560M = str;
            Boolean boolValueOf2 = Boolean.valueOf(this.isAboutSectionExpanded);
            c13212m.m14991t();
            c13212m.f46561Q = boolValueOf2;
            C1509E c1509e = new C1509E(this, 6);
            c13212m.m14991t();
            c13212m.f46562T = new ViewOnClickListenerC10448q0(c1509e);
            C2190J c2190j = new C2190J(this, 5);
            c13212m.m14991t();
            c13212m.f46563k = c2190j;
            abstractC10469w = c13212m;
        }
        add(abstractC10469w);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.Typed3EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(MediaEntity mediaEntity, Boolean bool, Set<String> set) {
        buildModels(mediaEntity, bool.booleanValue(), set);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public C11950t0 getViewController(Context context) {
        C19981l.m26525g(context, "context");
        return new C14009b(context);
    }

    public final void headerPageHParamBasicTypes(InterfaceC10405X interfaceC10405X, InterfaceC21233l<Object, Unit> modelInitializer, InterfaceC21233l<? super AbstractC10432l.a, Unit> handleViewAttached, InterfaceC21233l<? super AbstractC10432l.a, Unit> handleViewDetached) {
        C19981l.m26525g(interfaceC10405X, "<this>");
        C19981l.m26525g(modelInitializer, "modelInitializer");
        C19981l.m26525g(handleViewAttached, "handleViewAttached");
        C19981l.m26525g(handleViewDetached, "handleViewDetached");
        C14014g c14014g = new C14014g(handleViewAttached, handleViewDetached);
        modelInitializer.invoke(c14014g);
        interfaceC10405X.add(c14014g);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public boolean isActionbarOverlay(MediaEntity entity) {
        return (entity == null || getUberHeaderArtworkUrl(entity) == null) ? false : true;
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.AbstractC10449r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mVisibilityTracker.mo14696a(recyclerView);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.AbstractC10449r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        this.mVisibilityTracker.mo14697c(recyclerView);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void onTitleScrolled(int targetViewId, float percentage) {
        View view;
        View viewFindViewById;
        C10392J c10392jM2125b = getAdapter().f38075f.f38079a.m2125b(getAdapter().m14970H().f38181a);
        if (c10392jM2125b == null || (view = c10392jM2125b.f33718a) == null || (viewFindViewById = view.findViewById(targetViewId)) == null) {
            return;
        }
        viewFindViewById.setTranslationY(viewFindViewById.getHeight() * HEADER_PARALLAX_MULTIPLIER * percentage);
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.mo10403c();
    }

    public final void restartMotion() {
        this.mVisibilityTracker.m14899b();
        this.mVisibilityTracker.m14900d(true);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void buildModels(MediaEntity data, boolean isAddMusicMode, Set<String> selectedItemIds) {
        Relationship relationship;
        Views views;
        Views views2;
        String hlsVideoUrl;
        String string;
        MediaEntity venue;
        Attributes attributes;
        StructuredAddress structuredAddress;
        Relationship relationship2;
        MediaEntity[] entities;
        Relationship relationship3;
        Meta meta;
        Integer count;
        Relationship relationship4;
        Meta meta2;
        Integer count2;
        C19981l.m26525g(data, "data");
        C19981l.m26525g(selectedItemIds, "selectedItemIds");
        super.buildModels(data, isAddMusicMode, selectedItemIds);
        int i10 = 0;
        if (!isAddMusicMode) {
            C14011d c14011d = new C14011d(data);
            c14011d.m14988p("header_artwork");
            String title = data.getTitle();
            c14011d.m14991t();
            c14011d.f44346x = title;
            int color = this.context.getColor(R.color.label_color);
            c14011d.m14991t();
            c14011d.f44341M = color;
            String uberHeaderArtworkUrl = getUberHeaderArtworkUrl(data);
            C8543t c8543t = C19876d.f64268a;
            String strM26336d = C19876d.a.m26336d(this.context, data);
            if (uberHeaderArtworkUrl == null) {
                c14011d.m14991t();
                c14011d.f44342Q = 8;
            } else {
                c14011d.m14991t();
                c14011d.f44347y = uberHeaderArtworkUrl;
            }
            c14011d.m14991t();
            c14011d.f44340L = strM26336d;
            if (C19465u0.m25821c()) {
                EditorialVideo editorialVideo = data.getEditorialVideo(C19876d.a.m26335c(this.context, data));
                hlsVideoUrl = editorialVideo != null ? editorialVideo.getVideo() : null;
                data.getTitle();
            } else {
                hlsVideoUrl = null;
            }
            c14011d.m14991t();
            c14011d.f44339H = hlsVideoUrl;
            if (uberHeaderArtworkUrl != null) {
                int color2 = this.context.getColor(R.color.white);
                c14011d.m14991t();
                c14011d.f44341M = color2;
            }
            Map<String, Relationship> views3 = data.getViews();
            int iIntValue = (views3 == null || (relationship4 = views3.get(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS)) == null || (meta2 = relationship4.getMeta()) == null || (count2 = meta2.getCount()) == null) ? 0 : count2.intValue();
            if (C19360w.m25663c() && iIntValue > 0) {
                String strM25809c = C19458r.m25809c();
                Map<String, Relationship> views4 = data.getViews();
                int iIntValue2 = (views4 == null || (relationship3 = views4.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) == null || (meta = relationship3.getMeta()) == null || (count = meta.getCount()) == null) ? 0 : count.intValue();
                Map<String, Relationship> views5 = data.getViews();
                MediaEntity mediaEntity = (views5 == null || (relationship2 = views5.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
                Concert concert = mediaEntity instanceof Concert ? (Concert) mediaEntity : null;
                String city = (concert == null || (venue = concert.getVenue()) == null || (attributes = venue.getAttributes()) == null || (structuredAddress = attributes.getStructuredAddress()) == null) ? null : structuredAddress.getCity();
                if (strM25809c.length() == 0 || iIntValue2 == 0) {
                    string = this.context.getResources().getString(R.string.upcoming_concerts);
                } else if (iIntValue2 != 1 || concert == null || city == null) {
                    string = this.context.getResources().getString(R.string.concerts_nearby);
                } else {
                    LocalDateTime startLocalDateTime = concert.getStartLocalDateTime();
                    ChronoZonedDateTime<LocalDate> chronoZonedDateTimeAtZone = startLocalDateTime != null ? startLocalDateTime.atZone(concert.getZoneId()) : null;
                    Instant instant = chronoZonedDateTimeAtZone != null ? chronoZonedDateTimeAtZone.toInstant() : null;
                    if (instant != null) {
                        Context ctx = getCtx();
                        Date dateFrom = Date.from(instant);
                        C19981l.m26524f(dateFrom, "from(...)");
                        string = C2495e.m3980a(C15501J.m19355s(ctx, dateFrom, C15501J.a.MONTH_AND_DAY, concert.getZoneId()), " • ", city);
                    } else {
                        String quantityString = this.context.getResources().getQuantityString(R.plurals.concerts, iIntValue2, Integer.valueOf(iIntValue2));
                        C19981l.m26524f(quantityString, "getQuantityString(...)");
                        string = quantityString + " • " + city;
                    }
                }
                C19981l.m26522d(string);
                c14011d.m14991t();
                c14011d.f44343T = string;
            }
            C2718i1 c2718i1 = new C2718i1(data, this);
            c14011d.m14991t();
            c14011d.f44344k = c2718i1;
            C14012e c14012e = new C14012e(isAddMusicMode);
            c14011d.m14991t();
            c14011d.f44345l = c14012e;
            add(c14011d);
        }
        Meta meta3 = data.getMeta();
        if (((meta3 == null || (views2 = meta3.getViews()) == null) ? null : views2.getOrder()) != null) {
            Meta meta4 = data.getMeta();
            String[] order = (meta4 == null || (views = meta4.getViews()) == null) ? null : views.getOrder();
            C19981l.m26522d(order);
            List<String> listFilterFeaturedContent = filterFeaturedContent(order, data.getViews());
            if (listFilterFeaturedContent != null) {
                for (Object obj : listFilterFeaturedContent) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    String str = (String) obj;
                    Map<String, Relationship> views6 = data.getViews();
                    if (views6 != null && (relationship = views6.get(str)) != null) {
                        populateViews(str, relationship, i10);
                    }
                    i10 = i11;
                }
            }
        }
    }
}
