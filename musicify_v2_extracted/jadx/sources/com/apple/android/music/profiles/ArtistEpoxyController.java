package com.apple.android.music.profiles;

import J3.C1334e;
import J4.C1411i1;
import S.B0;
import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageButton;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC2922u;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3243u;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.q0;
import com.apple.android.music.C3592g0;
import com.apple.android.music.C3615l;
import com.apple.android.music.C3774m;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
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
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.i1;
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
import p020ai.InterfaceC2824d;
import p202ja.C5143u0;
import p338q8.AbstractC6211y6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 U2\u00020\u0001:\u0002VWB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0010*\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J9\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u00192\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010&J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b,\u0010+J-\u00102\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001400H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010&J\u0017\u00106\u001a\u0002052\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020\u00102\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020.2\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b?\u0010@JW\u0010H\u001a\u00020\u0010*\u00020A2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u00100B2\u0014\b\u0004\u0010F\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100B2\u0014\b\u0004\u0010G\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00100BH\u0086\bø\u0001\u0000¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010N\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006X"}, d2 = {"Lcom/apple/android/music/profiles/ArtistEpoxyController;", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController;", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Landroid/content/Context;", "context", "LJ9/a;", "playlistSession", "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;", "controllerCallbacks", "<init>", "(Landroidx/lifecycle/C;Landroid/content/Context;LJ9/a;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)V", "Lq8/y6;", "binding", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artist", "", "centerCropMotionIfNecessary", "(Lq8/y6;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroid/view/TextureView;", "", "videoAssetUrl", "artistName", "createAndAssignMotionManager", "(Landroid/view/TextureView;Ljava/lang/String;Ljava/lang/String;)V", "", GetTracksResponseConstants.RESPONSE_KEY_CONTENT, "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "views", "", "filterFeaturedContent", "([Ljava/lang/String;Ljava/util/Map;)Ljava/util/List;", "logConcertBadgeImpressions", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getUberHeaderArtworkUrl", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;", "pauseMotion", "()V", "restartMotion", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "data", "", "isAddMusicMode", "", "selectedItemIds", "buildModels", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/util/Set;)V", "addAboutSection", "Lcom/apple/android/music/common/t0;", "getViewController", "(Landroid/content/Context;)Lcom/apple/android/music/common/t0;", "", "targetViewId", "", "percentage", "onTitleScrolled", "(IF)V", "entity", "isActionbarOverlay", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z", "Lcom/airbnb/epoxy/X;", "Lkotlin/Function1;", "", "modelInitializer", "Lcom/airbnb/epoxy/l$a;", "handleViewAttached", "handleViewDetached", "headerPageHParamBasicTypes", "(Lcom/airbnb/epoxy/X;Loi/l;Loi/l;Loi/l;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/airbnb/epoxy/M;", "mVisibilityTracker", "Lcom/airbnb/epoxy/M;", "LY7/b;", "mMotionMgrRegistry", "LY7/b;", "isAboutSectionExpanded", "Z", "Companion", "c", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistEpoxyController extends BaseProfileEpoxyController {
    public static final int $stable = 8;
    private static final float HEADER_PARALLAX_MULTIPLIER = 0.7f;
    private static final String TAG = "ArtistEpoxyController";
    private final Context context;
    private boolean isAboutSectionExpanded;
    private final Y7.b mMotionMgrRegistry;
    private final com.airbnb.epoxy.M mVisibilityTracker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f47510a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArtistEpoxyController f47511b;

        public a(androidx.lifecycle.C c10, ArtistEpoxyController artistEpoxyController) {
            this.f47510a = c10;
            this.f47511b = artistEpoxyController;
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_STOP)
        public final void pauseAllMotion() {
            this.f47511b.pauseMotion();
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_DESTROY)
        public final void removeSelf() {
            String unused = ArtistEpoxyController.TAG;
            this.f47510a.getLifecycle().d(this);
        }

        @androidx.lifecycle.L(AbstractC2922u.a.ON_START)
        public final void restartMotionOnVisibleCards() {
            this.f47511b.restartMotion();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C3492t0 {

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final Context f47512Z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(context, null);
            kotlin.jvm.internal.l.g(context, "context");
            this.f47512Z = context;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends C3592g0 {

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f47514V;

        public d(MediaEntity mediaEntity) {
            this.f47514V = mediaEntity;
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public final void u(AbstractC3235l.a vh2) {
            String str;
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            AbstractC6211y6 abstractC6211y6 = viewDataBinding instanceof AbstractC6211y6 ? (AbstractC6211y6) viewDataBinding : null;
            if (abstractC6211y6 == null || (str = abstractC6211y6.f73929i0) == null) {
                return;
            }
            ArtistEpoxyController artistEpoxyController = ArtistEpoxyController.this;
            MediaEntity mediaEntity = this.f47514V;
            artistEpoxyController.centerCropMotionIfNecessary(abstractC6211y6, mediaEntity);
            TextureView videoTexture = abstractC6211y6.f73926f0;
            kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
            artistEpoxyController.createAndAssignMotionManager(videoTexture, str, mediaEntity.getTitle());
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public final void v(AbstractC3235l.a vh2) {
            kotlin.jvm.internal.l.g(vh2, "vh");
            ViewDataBinding viewDataBinding = vh2.f37500a;
            AbstractC6211y6 abstractC6211y6 = viewDataBinding instanceof AbstractC6211y6 ? (AbstractC6211y6) viewDataBinding : null;
            if (abstractC6211y6 != null) {
                TextureView textureView = abstractC6211y6.f73926f0;
                TextureView.SurfaceTextureListener surfaceTextureListener = textureView.getSurfaceTextureListener();
                Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
                if (dVar != null) {
                    dVar.e();
                    textureView.setSurfaceTextureListener(null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements com.airbnb.epoxy.h0<C3592g0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f47515a;

        public e(boolean z10) {
            this.f47515a = z10;
        }

        @Override // com.airbnb.epoxy.h0
        public final void a(AbstractC3235l abstractC3235l, AbstractC3235l.a aVar, float f10, float f11, int i10, int i11) {
            ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
            AbstractC6211y6 abstractC6211y6 = viewDataBinding instanceof AbstractC6211y6 ? (AbstractC6211y6) viewDataBinding : null;
            if (abstractC6211y6 != null) {
                TextureView.SurfaceTextureListener surfaceTextureListener = abstractC6211y6.f73926f0.getSurfaceTextureListener();
                if (abstractC6211y6.f73929i0 == null || !(surfaceTextureListener instanceof Y7.d) || this.f47515a) {
                    return;
                }
                if (f11 >= 100.0f || f11 == 0.0f) {
                    String unused = ArtistEpoxyController.TAG;
                    ((Y7.d) surfaceTextureListener).c();
                }
                if (f10 > 0.0f) {
                    Y7.d dVar = (Y7.d) surfaceTextureListener;
                    if (!dVar.c()) {
                        String unused2 = ArtistEpoxyController.TAG;
                        dVar.b();
                        return;
                    }
                }
                if (f10 <= 0.0f) {
                    Y7.d dVar2 = (Y7.d) surfaceTextureListener;
                    if (dVar2.c()) {
                        String unused3 = ArtistEpoxyController.TAG;
                        dVar2.a();
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextureView f47516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y7.d f47517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B0 f47518c;

        public f(TextureView textureView, Y7.d dVar, B0 b10) {
            this.f47516a = textureView;
            this.f47517b = dVar;
            this.f47518c = b10;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            if (this.f47516a.getSurfaceTextureListener() == this.f47517b) {
                this.f47518c.invoke(view);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends C3592g0 {

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<AbstractC3235l.a, Unit> f47519U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<AbstractC3235l.a, Unit> f47520V;

        /* JADX WARN: Multi-variable type inference failed */
        public g(p308oi.l<? super AbstractC3235l.a, Unit> lVar, p308oi.l<? super AbstractC3235l.a, Unit> lVar2) {
            this.f47519U = lVar;
            this.f47520V = lVar2;
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: E */
        public final void u(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f47519U.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D
        /* JADX INFO: renamed from: F */
        public final void v(AbstractC3243u abstractC3243u) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) abstractC3243u;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f47520V.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void u(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f47519U.invoke(vh2);
        }

        @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
        public final void v(Object obj) {
            AbstractC3235l.a vh2 = (AbstractC3235l.a) obj;
            kotlin.jvm.internal.l.g(vh2, "vh");
            this.f47520V.invoke(vh2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistEpoxyController(androidx.lifecycle.C viewLifecycleOwner, Context context, J9.a aVar, BaseProfileEpoxyController.b bVar) {
        super(context, aVar, 0, bVar, 4, null);
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(context, "context");
        this.context = context;
        this.mVisibilityTracker = new com.airbnb.epoxy.M();
        this.mMotionMgrRegistry = new Y7.b();
        viewLifecycleOwner.getLifecycle().a(new a(viewLifecycleOwner, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$18(ArtistEpoxyController artistEpoxyController, C3615l c3615l, AbstractC3235l.a aVar, View view, int i10) {
        artistEpoxyController.isAboutSectionExpanded = !artistEpoxyController.isAboutSectionExpanded;
        artistEpoxyController.setData(artistEpoxyController.getCurrentData(), Boolean.valueOf(artistEpoxyController.getIsAddMusicMode()), artistEpoxyController.getSelectedItemIds());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$19(ArtistEpoxyController artistEpoxyController, C3615l c3615l, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            artistEpoxyController.configureAboutImpression();
            N8.d impressionLogger = artistEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.b(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
                return;
            }
            return;
        }
        N8.d impressionLogger2 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger2 != null) {
            impressionLogger2.j(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
        N8.d impressionLogger3 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger3 != null) {
            impressionLogger3.l(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$20(ArtistEpoxyController artistEpoxyController, C3774m c3774m, AbstractC3235l.a aVar, View view, int i10) {
        artistEpoxyController.isAboutSectionExpanded = !artistEpoxyController.isAboutSectionExpanded;
        artistEpoxyController.setData(artistEpoxyController.getCurrentData(), Boolean.valueOf(artistEpoxyController.getIsAddMusicMode()), artistEpoxyController.getSelectedItemIds());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addAboutSection$lambda$22$lambda$21(ArtistEpoxyController artistEpoxyController, C3774m c3774m, AbstractC3235l.a aVar, int i10) {
        if (i10 == 4) {
            artistEpoxyController.configureAboutImpression();
            N8.d impressionLogger = artistEpoxyController.getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.b(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
                return;
            }
            return;
        }
        N8.d impressionLogger2 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger2 != null) {
            impressionLogger2.j(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
        N8.d impressionLogger3 = artistEpoxyController.getImpressionLogger();
        if (impressionLogger3 != null) {
            impressionLogger3.l(BaseProfileEpoxyController.ABOUT_SECTION_IMPRESSION_METRIC_ID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$5$lambda$4(final ArtistEpoxyController artistEpoxyController, final MediaEntity mediaEntity, C3592g0 c3592g0, AbstractC3235l.a aVar, final int i10) {
        ViewDataBinding viewDataBinding = aVar != null ? aVar.f37500a : null;
        AbstractC6211y6 abstractC6211y6 = viewDataBinding instanceof AbstractC6211y6 ? (AbstractC6211y6) viewDataBinding : null;
        if (abstractC6211y6 != null) {
            ImageButton imageButton = abstractC6211y6.f73923c0;
            imageButton.setVisibility(0);
            imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArtistEpoxyController.buildModels$lambda$5$lambda$4$lambda$3$lambda$1(this.f47706a, mediaEntity, view);
                }
            });
            abstractC6211y6.f73918X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.profiles.d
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
        b bVar = new b(artistEpoxyController.context);
        String recommendationId = artistEpoxyController.getRecommendationId();
        kotlin.jvm.internal.l.g(item, "item");
        BaseActivity baseActivityK = bVar.K();
        String id2 = item.getId();
        com.apple.android.music.metrics.b bVar2 = com.apple.android.music.metrics.b.INSTANCE;
        HashMap map = new HashMap();
        int contentType = item.getContentType();
        N8.c.Companion.getClass();
        map.put("kind", N8.c.C0128c.a(contentType));
        com.apple.android.music.metrics.b.t(baseActivityK, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY, id2, null, null, map);
        Map<String, Relationship> relationships = item.getRelationships();
        MediaEntity[] entities = (relationships == null || (relationship = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null) ? null : relationship.getEntities();
        if (entities == null || entities.length == 0) {
            return;
        }
        N8.f.a aVar = new N8.f.a();
        aVar.f13262a = false;
        aVar.f13263b = false;
        aVar.f13264c = recommendationId;
        N8.f fVarA = aVar.a();
        L0 l10 = L0.f45981a;
        MediaEntity mediaEntity = entities[0];
        l10.getClass();
        L0.B(mediaEntity, bVar.f47512Z, fVarA);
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
            MediaEntity mediaEntity2 = entities != null ? (MediaEntity) p042bi.n.S(entities) : null;
            if (mediaEntity2 instanceof Concert) {
                concert = (Concert) mediaEntity2;
            }
        }
        if (concert == null) {
            BaseProfileEpoxyController.b controllerCallbacks = artistEpoxyController.getControllerCallbacks();
            if (controllerCallbacks != null) {
                controllerCallbacks.A(artistEpoxyController.getFirstConcertShelfEpoxyIndex());
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(MediaEntity.KEY_RECOMMENDATION_ID, artistEpoxyController.getRecommendationId());
        C3492t0 profilePageViewController = artistEpoxyController.getProfilePageViewController();
        kotlin.jvm.internal.l.d(view);
        profilePageViewController.j(concert, view, i10, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void centerCropMotionIfNecessary(AbstractC6211y6 binding, MediaEntity artist) {
        p020ai.t tVar = p223ka.d.f62653a;
        float aspectRatio = ka.d.a.c(this.context, artist).getAspectRatio();
        TypedValue typedValue = new TypedValue();
        this.context.getResources().getValue(R.dimen.header_page_h_aspect_ratio, typedValue, true);
        float f10 = typedValue.getFloat();
        if (aspectRatio != f10) {
            TextureView videoTexture = binding.f73926f0;
            kotlin.jvm.internal.l.f(videoTexture, "videoTexture");
            i1.r(videoTexture, aspectRatio, f10);
            return;
        }
        TextureView videoTexture2 = binding.f73926f0;
        kotlin.jvm.internal.l.f(videoTexture2, "videoTexture");
        i1 i1Var = i1.f51301b;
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
        Y7.d dVar = surfaceTextureListener instanceof Y7.d ? (Y7.d) surfaceTextureListener : null;
        if (dVar != null) {
            dVar.e();
        }
        Y7.d dVar2 = new Y7.d(str, this.mMotionMgrRegistry, null, str2, 52);
        B0 b10 = new B0(dVar2, 5);
        if (textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            b10.invoke(textureView);
        } else if (!textureView.isLaidOut() || textureView.isLayoutRequested()) {
            textureView.addOnLayoutChangeListener(new f(textureView, dVar2, b10));
        } else if (textureView.getSurfaceTextureListener() == dVar2) {
            b10.invoke(textureView);
        }
        textureView.setSurfaceTextureListener(dVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createAndAssignMotionManager$lambda$17$lambda$15(Y7.d dVar, View view) {
        kotlin.jvm.internal.l.g(view, "<this>");
        dVar.f(view.getWidth(), view.getHeight());
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    private final List<String> filterFeaturedContent(String[] content, Map<String, Relationship> views) {
        boolean z10;
        Relationship relationship;
        ArrayList arrayList = new ArrayList();
        p042bi.s.E(arrayList, content);
        int i10 = 0;
        if (!p042bi.n.N(content, BaseProfileEpoxyController.FEATURED_RELEASE)) {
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
        if (!p200j8.w.c()) {
            arrayList.remove(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS);
            arrayList.remove(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS);
        }
        return arrayList;
    }

    private final String getUberHeaderArtworkUrl(MediaEntity artist) {
        p020ai.t tVar = p223ka.d.f62653a;
        Context context = this.context;
        kotlin.jvm.internal.l.g(artist, "mediaEntity");
        EditorialVideo editorialVideo = artist.getEditorialVideo(ka.d.a.c(context, artist));
        if (!C5143u0.c()) {
            return ka.d.a.g(this.context, artist);
        }
        String strJ = p179i7.e.j(editorialVideo != null ? editorialVideo.getPreviewFrameImageUrl() : null, p199j7.a.SPECIFIC_RECTANGLE);
        return strJ == null ? ka.d.a.g(this.context, artist) : strJ;
    }

    private final void logConcertBadgeImpressions(MediaEntity artist) {
        Map<String, Boolean> mapO;
        Relationship relationship;
        Meta meta;
        Relationship relationship2;
        Meta meta2;
        Map<String, Relationship> views = artist.getViews();
        Integer count = (views == null || (relationship2 = views.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) == null || (meta2 = relationship2.getMeta()) == null) ? null : meta2.getCount();
        Map<String, Relationship> views2 = artist.getViews();
        Integer count2 = (views2 == null || (relationship = views2.get(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS)) == null || (meta = relationship.getMeta()) == null) ? null : meta.getCount();
        if (count == null || count.intValue() <= 0) {
            mapO = (count2 == null || count2.intValue() <= 0) ? null : p042bi.G.o(new Pair("On Tour", Boolean.TRUE));
        } else {
            mapO = p042bi.G.o(new Pair("Nearby Shows", Boolean.TRUE));
        }
        if (mapO != null) {
            N8.c.b bVar = new N8.c.b();
            bVar.f13233a = artist.getId();
            bVar.f13234b = com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON;
            N8.c.C0128c c0128c = N8.c.Companion;
            int contentType = artist.getContentType();
            c0128c.getClass();
            bVar.f13235c = N8.c.C0128c.a(contentType);
            bVar.f13241i = artist.getKind();
            bVar.b(System.currentTimeMillis());
            bVar.f13240h = artist.getTitle();
            bVar.f13246o = mapO;
            bVar.f13244m = false;
            bVar.l = false;
            N8.d impressionLogger = getImpressionLogger();
            if (impressionLogger != null) {
                impressionLogger.h(bVar.a(), null);
            }
        }
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void addAboutSection() {
        Attributes attributes;
        String origin;
        AbstractC3245w<?> abstractC3245w;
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
            C3615l c3615l = new C3615l();
            c3615l.p("about_section");
            Attributes attributes4 = currentData.getAttributes();
            String artistBio = attributes4 != null ? attributes4.getArtistBio() : null;
            c3615l.t();
            c3615l.f43615x = artistBio;
            String string = getCtx().getString(R.string.about);
            c3615l.t();
            c3615l.l = string;
            Attributes attributes5 = currentData.getAttributes();
            Boolean boolIsGroup = attributes5 != null ? attributes5.getIsGroup() : null;
            c3615l.t();
            c3615l.f43608H = boolIsGroup;
            Attributes attributes6 = currentData.getAttributes();
            String bornOrFormed = attributes6 != null ? attributes6.getBornOrFormed() : null;
            c3615l.t();
            c3615l.f43609L = bornOrFormed;
            Attributes attributes7 = currentData.getAttributes();
            origin = attributes7 != null ? attributes7.getOrigin() : null;
            c3615l.t();
            c3615l.f43616y = origin;
            c3615l.t();
            c3615l.f43610M = str;
            Boolean boolValueOf = Boolean.valueOf(this.isAboutSectionExpanded);
            c3615l.t();
            c3615l.f43612T = boolValueOf;
            A6.j jVar = new A6.j(this);
            c3615l.t();
            c3615l.f43613U = new q0(jVar);
            A6.k kVar = new A6.k(this);
            c3615l.t();
            c3615l.f43614k = kVar;
            float widthRatio = getWidthRatio();
            c3615l.t();
            c3615l.f43611Q = widthRatio;
            abstractC3245w = c3615l;
        } else {
            C3774m c3774m = new C3774m();
            c3774m.p("about_section");
            Attributes attributes8 = currentData.getAttributes();
            String artistBio2 = attributes8 != null ? attributes8.getArtistBio() : null;
            c3774m.t();
            c3774m.f45329x = artistBio2;
            String string2 = getCtx().getString(R.string.about);
            c3774m.t();
            c3774m.l = string2;
            Attributes attributes9 = currentData.getAttributes();
            Boolean boolIsGroup2 = attributes9 != null ? attributes9.getIsGroup() : null;
            c3774m.t();
            c3774m.f45323H = boolIsGroup2;
            Attributes attributes10 = currentData.getAttributes();
            String bornOrFormed2 = attributes10 != null ? attributes10.getBornOrFormed() : null;
            c3774m.t();
            c3774m.f45324L = bornOrFormed2;
            Attributes attributes11 = currentData.getAttributes();
            origin = attributes11 != null ? attributes11.getOrigin() : null;
            c3774m.t();
            c3774m.f45330y = origin;
            c3774m.t();
            c3774m.f45325M = str;
            Boolean boolValueOf2 = Boolean.valueOf(this.isAboutSectionExpanded);
            c3774m.t();
            c3774m.f45326Q = boolValueOf2;
            G4.E e10 = new G4.E(this, 6);
            c3774m.t();
            c3774m.f45327T = new q0(e10);
            I3.J j10 = new I3.J(this, 5);
            c3774m.t();
            c3774m.f45328k = j10;
            abstractC3245w = c3774m;
        }
        add(abstractC3245w);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.Typed3EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(MediaEntity mediaEntity, Boolean bool, Set<String> set) {
        buildModels(mediaEntity, bool.booleanValue(), set);
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public C3492t0 getViewController(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        return new b(context);
    }

    public final void headerPageHParamBasicTypes(com.airbnb.epoxy.X x10, p308oi.l<Object, Unit> modelInitializer, p308oi.l<? super AbstractC3235l.a, Unit> handleViewAttached, p308oi.l<? super AbstractC3235l.a, Unit> handleViewDetached) {
        kotlin.jvm.internal.l.g(x10, "<this>");
        kotlin.jvm.internal.l.g(modelInitializer, "modelInitializer");
        kotlin.jvm.internal.l.g(handleViewAttached, "handleViewAttached");
        kotlin.jvm.internal.l.g(handleViewDetached, "handleViewDetached");
        g gVar = new g(handleViewAttached, handleViewDetached);
        modelInitializer.invoke(gVar);
        x10.add(gVar);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public boolean isActionbarOverlay(MediaEntity entity) {
        return (entity == null || getUberHeaderArtworkUrl(entity) == null) ? false : true;
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.r
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mVisibilityTracker.a(recyclerView);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController, com.airbnb.epoxy.r
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        this.mVisibilityTracker.c(recyclerView);
    }

    @Override // com.apple.android.music.profiles.BaseProfileEpoxyController
    public void onTitleScrolled(int targetViewId, float percentage) {
        View view;
        View viewFindViewById;
        com.airbnb.epoxy.J jB = getAdapter().f37487f.f37491a.b(getAdapter().H().f37592a);
        if (jB == null || (view = jB.f33215a) == null || (viewFindViewById = view.findViewById(targetViewId)) == null) {
            return;
        }
        viewFindViewById.setTranslationY(viewFindViewById.getHeight() * HEADER_PARALLAX_MULTIPLIER * percentage);
    }

    public final void pauseMotion() {
        this.mMotionMgrRegistry.c();
    }

    public final void restartMotion() {
        this.mVisibilityTracker.b();
        this.mVisibilityTracker.d(true);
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
        kotlin.jvm.internal.l.g(data, "data");
        kotlin.jvm.internal.l.g(selectedItemIds, "selectedItemIds");
        super.buildModels(data, isAddMusicMode, selectedItemIds);
        int i10 = 0;
        if (!isAddMusicMode) {
            d dVar = new d(data);
            dVar.p("header_artwork");
            String title = data.getTitle();
            dVar.t();
            dVar.f43131x = title;
            int color = this.context.getColor(R.color.label_color);
            dVar.t();
            dVar.f43127M = color;
            String uberHeaderArtworkUrl = getUberHeaderArtworkUrl(data);
            p020ai.t tVar = p223ka.d.f62653a;
            String strD = ka.d.a.d(this.context, data);
            if (uberHeaderArtworkUrl == null) {
                dVar.t();
                dVar.f43128Q = 8;
            } else {
                dVar.t();
                dVar.f43132y = uberHeaderArtworkUrl;
            }
            dVar.t();
            dVar.f43126L = strD;
            if (C5143u0.c()) {
                EditorialVideo editorialVideo = data.getEditorialVideo(ka.d.a.c(this.context, data));
                hlsVideoUrl = editorialVideo != null ? editorialVideo.getVideo() : null;
                data.getTitle();
            } else {
                hlsVideoUrl = null;
            }
            dVar.t();
            dVar.f43125H = hlsVideoUrl;
            if (uberHeaderArtworkUrl != null) {
                int color2 = this.context.getColor(R.color.white);
                dVar.t();
                dVar.f43127M = color2;
            }
            Map<String, Relationship> views3 = data.getViews();
            int iIntValue = (views3 == null || (relationship4 = views3.get(BaseProfileEpoxyController.ALL_UPCOMING_CONCERTS)) == null || (meta2 = relationship4.getMeta()) == null || (count2 = meta2.getCount()) == null) ? 0 : count2.intValue();
            if (p200j8.w.c() && iIntValue > 0) {
                String strC = p202ja.r.c();
                Map<String, Relationship> views4 = data.getViews();
                int iIntValue2 = (views4 == null || (relationship3 = views4.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) == null || (meta = relationship3.getMeta()) == null || (count = meta.getCount()) == null) ? 0 : count.intValue();
                Map<String, Relationship> views5 = data.getViews();
                MediaEntity mediaEntity = (views5 == null || (relationship2 = views5.get(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) == null || (entities = relationship2.getEntities()) == null) ? null : (MediaEntity) p042bi.n.S(entities);
                Concert concert = mediaEntity instanceof Concert ? (Concert) mediaEntity : null;
                String city = (concert == null || (venue = concert.getVenue()) == null || (attributes = venue.getAttributes()) == null || (structuredAddress = attributes.getStructuredAddress()) == null) ? null : structuredAddress.getCity();
                if (strC.length() == 0 || iIntValue2 == 0) {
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
                        kotlin.jvm.internal.l.f(dateFrom, "from(...)");
                        string = C1334e.a(com.apple.android.music.utils.J.s(ctx, dateFrom, com.apple.android.music.utils.J.a.MONTH_AND_DAY, concert.getZoneId()), " • ", city);
                    } else {
                        String quantityString = this.context.getResources().getQuantityString(R.plurals.concerts, iIntValue2, Integer.valueOf(iIntValue2));
                        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
                        string = quantityString + " • " + city;
                    }
                }
                kotlin.jvm.internal.l.d(string);
                dVar.t();
                dVar.f43129T = string;
            }
            C1411i1 c1411i1 = new C1411i1(data, this);
            dVar.t();
            dVar.f43130k = c1411i1;
            e eVar = new e(isAddMusicMode);
            dVar.t();
            dVar.l = eVar;
            add(dVar);
        }
        Meta meta3 = data.getMeta();
        if (((meta3 == null || (views2 = meta3.getViews()) == null) ? null : views2.getOrder()) != null) {
            Meta meta4 = data.getMeta();
            String[] order = (meta4 == null || (views = meta4.getViews()) == null) ? null : views.getOrder();
            kotlin.jvm.internal.l.d(order);
            List<String> listFilterFeaturedContent = filterFeaturedContent(order, data.getViews());
            if (listFilterFeaturedContent != null) {
                for (Object obj : listFilterFeaturedContent) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        p042bi.o.z();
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
