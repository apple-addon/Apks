package com.apple.android.music.room.epoxy;

import Gj.A;
import android.content.Context;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.room.viewmodel.PathRoomViewModel;
import com.apple.android.music.utils.C4175t0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p318p7.a;
import ya.m;
import ya.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJI\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u0010\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lya/t;Ljava/lang/String;)V", "entities", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "Landroid/content/Context;", "Lya/t;", "Ljava/lang/String;", "", "mModelIndex", "I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PathRoomEpoxyController extends BaseMediaApiRoomEpoxyController<MediaEntity[]> {
    public static final int $stable = 8;
    private final t mAccumulatorFactory;
    private final Context mCtx;
    private int mModelIndex;
    private final String pageTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathRoomEpoxyController(Context mCtx, PathRoomViewModel viewModel, t mAccumulatorFactory, String str) {
        super(viewModel, mAccumulatorFactory);
        l.g(mCtx, "mCtx");
        l.g(viewModel, "viewModel");
        l.g(mAccumulatorFactory, "mAccumulatorFactory");
        this.mCtx = mCtx;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.pageTitle = str;
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Object obj, Map<String, ? extends List<? extends C4175t0<? extends String, SocialProfile>>> map) {
        buildModels((MediaEntity[]) obj, (Map<String, ? extends List<C4175t0<String, SocialProfile>>>) map);
    }

    public void buildModels(MediaEntity[] entities, Map<String, ? extends List<C4175t0<String, SocialProfile>>> badgingMap) {
        Map<String, ? extends List<C4175t0<String, SocialProfile>>> map;
        C3492t0 c3492t0 = new C3492t0(this.mCtx, new a(entities, null, null));
        boolean z10 = false;
        this.mModelIndex = 0;
        String str = this.pageTitle;
        if (str != null && !A.Q(str)) {
            buildTitleModel(this.pageTitle);
            this.mModelIndex++;
        }
        this.mAccumulatorFactory.f85155i = getModelCountBuiltSoFar();
        if (entities != null) {
            int length = entities.length;
            int i10 = 0;
            boolean z11 = false;
            while (i10 < length) {
                MediaEntity mediaEntity = entities[i10];
                if (mediaEntity.getAttributes() != null) {
                    boolean z12 = getAdapter().l > this.mModelIndex;
                    t tVar = this.mAccumulatorFactory;
                    int iD = (getSpanCount() == 1 || !z12) ? this.mModelIndex : getSpanSizeLookup().d(this.mModelIndex, getSpanCount());
                    boolean isAddMusicMode = getMViewModel().getIsAddMusicMode();
                    String recommendationId = getMViewModel().getRecommendationId();
                    tVar.getClass();
                    J9.a aVar = tVar.f85185m;
                    if (aVar != null) {
                        c3492t0.f41695b = aVar;
                    }
                    map = badgingMap;
                    if (!((Boolean) new m(tVar, mediaEntity, c3492t0, map, recommendationId, iD, isAddMusicMode).invoke(this)).booleanValue()) {
                        z11 = true;
                    }
                    this.mModelIndex++;
                } else {
                    map = badgingMap;
                }
                i10++;
                badgingMap = map;
            }
            z10 = z11;
        }
        if (z10) {
            listenToMediaLibraryState();
        }
    }
}
