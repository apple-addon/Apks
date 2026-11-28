package com.apple.android.music.listennow;

import android.content.Context;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C12441h0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.actionsheet.ViewOnClickListenerC11728z;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15588t0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p195J3.C2505j;
import p448Va.C7076r;
import p829q8.AbstractC22097N6;
import p973ya.C25359k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001\u001bB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJC\u0010\u0014\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u0016\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\u00022(\u0010\u0012\u001a$\u0012\u0004\u0012\u00020\t\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000f\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/listennow/ListenNowRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "Lcom/apple/android/music/mediaapi/models/Recommendation;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/listennow/ListenNowRoomViewModel;", "viewModel", "Lya/k;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/listennow/ListenNowRoomViewModel;Lya/k;Ljava/lang/String;)V", "reco", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildPageContentModels", "(Lcom/apple/android/music/mediaapi/models/Recommendation;Ljava/util/Map;)V", "buildModels", "Landroid/content/Context;", "Lya/k;", "Ljava/lang/String;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ListenNowRoomEpoxyController extends BaseMediaApiRoomEpoxyController<Recommendation> {
    public static final int $stable = 8;
    private static final String BLANK_TITLE = " ";
    private static final String TAG = "ListenNowRoomEpoxyController";
    private final C25359k mAccumulatorFactory;
    private final Context mCtx;
    private final String pageTitle;

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomEpoxyController$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13144c implements InterfaceC10411b0<C12441h0, AbstractC10432l.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Recommendation f46358a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11950t0 f46359b;

        public C13144c(Recommendation recommendation, C11950t0 c11950t0) {
            this.f46358a = recommendation;
            this.f46359b = c11950t0;
        }

        @Override // com.airbnb.epoxy.InterfaceC10411b0
        public final void onModelBound(AbstractC10469w abstractC10469w, AbstractC10432l.a aVar, int i10) {
            AbstractC10432l.a aVar2 = aVar;
            ViewDataBinding viewDataBinding = aVar2 != null ? aVar2.f38088a : null;
            AbstractC22097N6 abstractC22097N6 = viewDataBinding instanceof AbstractC22097N6 ? (AbstractC22097N6) viewDataBinding : null;
            if (abstractC22097N6 != null) {
                Recommendation recommendation = this.f46358a;
                abstractC22097N6.f72352a0.setOnClickListener(C19981l.m26521c(recommendation.hasSeeAll(), Boolean.TRUE) ? new ViewOnClickListenerC11728z(this.f46359b, recommendation, 1) : null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenNowRoomEpoxyController(Context mCtx, ListenNowRoomViewModel viewModel, C25359k mAccumulatorFactory, String str) {
        super(viewModel, mAccumulatorFactory);
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(mAccumulatorFactory, "mAccumulatorFactory");
        this.mCtx = mCtx;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.pageTitle = str;
    }

    private final void buildPageContentModels(Recommendation reco, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap) {
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        if (reco == null || (relationships = reco.getRelationships()) == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        C11950t0 c11950t0 = new C11950t0(this.mCtx, null);
        c11950t0.f42965W = reco;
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
                            int i10 = C15501J.f52517b;
                            Date dateFrom = Date.from(Instant.parse(nextUpdateDate));
                            C19981l.m26522d(dateFrom);
                            title = new SimpleDateFormat(this.mCtx.getString(R.string.listen_now_new_release_header_date_format)).format(dateFrom);
                        } catch (Exception unused) {
                            title = BLANK_TITLE;
                        }
                    }
                    C12441h0 c12441h0 = new C12441h0();
                    c12441h0.m14988p(C2505j.m3999e("recommendation:", reco.getId(), ":relationship:", entity.getId(), ":title"));
                    c12441h0.m14991t();
                    c12441h0.f44496l = title;
                    c12441h0.m14991t();
                    boolean zM26521c = C19981l.m26521c(recommendation.hasSeeAll(), Boolean.TRUE);
                    c12441h0.m14991t();
                    c12441h0.f44497x = zM26521c;
                    c12441h0.f38188h = new C13143b();
                    C13144c c13144c = new C13144c((Recommendation) entity, c11950t0);
                    c12441h0.m14991t();
                    c12441h0.f44495k = c13144c;
                    add(c12441h0);
                    buildPageContentModels(recommendation, badgingMap);
                } else {
                    recommendation.getDisplayKind();
                    new Throwable().fillInStackTrace();
                }
            } else {
                C25359k c25359k = this.mAccumulatorFactory;
                c25359k.getClass();
                C19981l.m26525g(entity, "entity");
                if (!((Boolean) new C7076r(1, entity, c25359k, c11950t0, badgingMap, nextUpdateDate).invoke(this)).booleanValue()) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            listenToMediaLibraryState();
        }
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Object obj, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map) {
        buildModels((Recommendation) obj, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map);
    }

    public void buildModels(Recommendation reco, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap) {
        String str = this.pageTitle;
        if (str != null && !C1708A.m2860Q(str)) {
            buildTitleModel(this.pageTitle);
        }
        buildPageContentModels(reco, badgingMap);
    }

    /* JADX INFO: renamed from: com.apple.android.music.listennow.ListenNowRoomEpoxyController$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13143b implements AbstractC10469w.b {
        @Override // com.airbnb.epoxy.AbstractC10469w.b
        /* JADX INFO: renamed from: b */
        public final int mo13b(int i10, int i11, int i12) {
            return i10;
        }
    }
}
