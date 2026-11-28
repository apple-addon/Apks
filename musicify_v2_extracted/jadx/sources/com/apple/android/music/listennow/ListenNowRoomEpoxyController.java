package com.apple.android.music.listennow;

import J3.C1344j;
import android.content.Context;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.C3604h0;
import com.apple.android.music.R;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC3434z;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.utils.C4175t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import p338q8.N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJC\u0010\u0014\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u0016\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/listennow/ListenNowRoomViewModel;", "viewModel", "Lya/k;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Lya/k;Ljava/lang/String;)V", "reco", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildPageContentModels", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V", "buildModels", "Landroid/content/Context;", "Lya/k;", "Ljava/lang/String;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListenNowRoomEpoxyController extends BaseMediaApiRoomEpoxyController<Recommendation> {
    public static final int $stable = 8;
    private static final String BLANK_TITLE = " ";
    private static final String TAG = "ListenNowRoomEpoxyController";
    private final ya.k mAccumulatorFactory;
    private final Context mCtx;
    private final String pageTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b0<C3604h0, AbstractC3235l.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Recommendation f45124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C3492t0 f45125b;

        public c(Recommendation recommendation, C3492t0 c3492t0) {
            this.f45124a = recommendation;
            this.f45125b = c3492t0;
        }

        @Override // com.airbnb.epoxy.b0
        public final void onModelBound(AbstractC3245w abstractC3245w, AbstractC3235l.a aVar, int i10) {
            AbstractC3235l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f37500a : null;
            N6 n10 = viewDataBinding instanceof N6 ? (N6) viewDataBinding : null;
            if (n10 != null) {
                Recommendation recommendation = this.f45124a;
                n10.f70644a0.setOnClickListener(kotlin.jvm.internal.l.c(recommendation.hasSeeAll(), Boolean.TRUE) ? new ViewOnClickListenerC3434z(this.f45125b, recommendation, 1) : null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowRoomEpoxyController(Context mCtx, ListenNowRoomViewModel viewModel, ya.k mAccumulatorFactory, String str) {
        super(viewModel, mAccumulatorFactory);
        kotlin.jvm.internal.l.g(mCtx, "mCtx");
        kotlin.jvm.internal.l.g(viewModel, "viewModel");
        kotlin.jvm.internal.l.g(mAccumulatorFactory, "mAccumulatorFactory");
        this.mCtx = mCtx;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.pageTitle = str;
    }

    private final void buildPageContentModels(Recommendation reco, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (reco == null || (relationships = reco.getRelationships()) == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C3492t0 c3492t0 = new C3492t0(this.mCtx, null);
        c3492t0.f41771W = reco;
        boolean z10 = false;
        for (MediaEntity entity : entities) {
            String nextUpdateDate = null;
            if (entity instanceof Recommendation) {
                Recommendation recommendation = (Recommendation) entity;
                if (Recommendation.DisplayKind.MUSIC_COVER_GRID.equals(recommendation.getDisplayKind())) {
                    String title = recommendation.getTitle();
                    if (title == null) {
                        try {
                            Attributes attributes = entity.getAttributes();
                            nextUpdateDate = attributes != null ? attributes.getNextUpdateDate() : null;
                            int i10 = com.apple.android.music.utils.J.f51137b;
                            Date dateFrom = Date.from(Instant.parse(nextUpdateDate));
                            kotlin.jvm.internal.l.d(dateFrom);
                            title = new SimpleDateFormat(this.mCtx.getString(R.string.listen_now_new_release_header_date_format)).format(dateFrom);
                        } catch (Exception unused) {
                            title = BLANK_TITLE;
                        }
                    }
                    C3604h0 c3604h0 = new C3604h0();
                    c3604h0.p(C1344j.e("recommendation:", reco.getId(), ":relationship:", entity.getId(), ":title"));
                    c3604h0.t();
                    c3604h0.l = title;
                    c3604h0.t();
                    boolean zC = kotlin.jvm.internal.l.c(recommendation.hasSeeAll(), Boolean.TRUE);
                    c3604h0.t();
                    c3604h0.f43280x = zC;
                    c3604h0.f37599h = new b();
                    c cVar = new c((Recommendation) entity, c3492t0);
                    c3604h0.t();
                    c3604h0.f43279k = cVar;
                    add(c3604h0);
                    buildPageContentModels(recommendation, badgingMap);
                } else {
                    recommendation.getDisplayKind();
                    new Throwable().fillInStackTrace();
                }
            } else {
                ya.k kVar = this.mAccumulatorFactory;
                kVar.getClass();
                kotlin.jvm.internal.l.g(entity, "entity");
                if (!((Boolean) new Va.r(1, entity, kVar, c3492t0, badgingMap, nextUpdateDate).invoke(this)).booleanValue()) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            listenToMediaLibraryState();
        }
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Object obj, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map) {
        buildModels((Recommendation) obj, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map);
    }

    public void buildModels(Recommendation reco, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap) {
        String str = this.pageTitle;
        if (str != null && !Gj.A.Q(str)) {
            buildTitleModel(this.pageTitle);
        }
        buildPageContentModels(reco, badgingMap);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements AbstractC3245w.b {
        @Override // com.airbnb.epoxy.AbstractC3245w.b
        public final int b(int i10, int i11, int i12) {
            return i10;
        }
    }
}
