package com.apple.android.music.room.epoxy;

import android.content.Context;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.room.viewmodel.PathRoomViewModel;
import com.apple.android.music.utils.C15588t0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p201J9.InterfaceC2854a;
import p814p7.C21528a;
import p973ya.C25361m;
import p973ya.C25368t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001B)\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJI\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022(\u0010\u0013\u001a$\u0012\u0004\u0012\u00020\n\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u0010\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/room/epoxy/PathRoomEpoxyController;", "Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/content/Context;", "mCtx", "Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;", "viewModel", "Lya/t;", "mAccumulatorFactory", "", "pageTitle", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/room/viewmodel/PathRoomViewModel;Lya/t;Ljava/lang/String;)V", "entities", "", "", "Lcom/apple/android/music/utils/t0;", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "badgingMap", "", "buildModels", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;)V", "Landroid/content/Context;", "Lya/t;", "Ljava/lang/String;", "", "mModelIndex", "I", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PathRoomEpoxyController extends BaseMediaApiRoomEpoxyController<MediaEntity[]> {
    public static final int $stable = 8;
    private final C25368t mAccumulatorFactory;
    private final Context mCtx;
    private int mModelIndex;
    private final String pageTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathRoomEpoxyController(Context mCtx, PathRoomViewModel viewModel, C25368t mAccumulatorFactory, String str) {
        super(viewModel, mAccumulatorFactory);
        C19981l.m26525g(mCtx, "mCtx");
        C19981l.m26525g(viewModel, "viewModel");
        C19981l.m26525g(mAccumulatorFactory, "mAccumulatorFactory");
        this.mCtx = mCtx;
        this.mAccumulatorFactory = mAccumulatorFactory;
        this.pageTitle = str;
    }

    @Override // com.airbnb.epoxy.Typed2EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(Object obj, Map<String, ? extends List<? extends C15588t0<? extends String, SocialProfile>>> map) {
        buildModels((MediaEntity[]) obj, (Map<String, ? extends List<C15588t0<String, SocialProfile>>>) map);
    }

    public void buildModels(MediaEntity[] entities, Map<String, ? extends List<C15588t0<String, SocialProfile>>> badgingMap) {
        Map<String, ? extends List<C15588t0<String, SocialProfile>>> map;
        C11950t0 c11950t0 = new C11950t0(this.mCtx, new C21528a(entities, null, null));
        boolean z10 = false;
        this.mModelIndex = 0;
        String str = this.pageTitle;
        if (str != null && !C1708A.m2860Q(str)) {
            buildTitleModel(this.pageTitle);
            this.mModelIndex++;
        }
        this.mAccumulatorFactory.f87047i = getModelCountBuiltSoFar();
        if (entities != null) {
            int length = entities.length;
            int i10 = 0;
            boolean z11 = false;
            while (i10 < length) {
                MediaEntity mediaEntity = entities[i10];
                if (mediaEntity.getAttributes() != null) {
                    boolean z12 = getAdapter().f38124l > this.mModelIndex;
                    C25368t c25368t = this.mAccumulatorFactory;
                    int iM13367d = (getSpanCount() == 1 || !z12) ? this.mModelIndex : getSpanSizeLookup().m13367d(this.mModelIndex, getSpanCount());
                    boolean isAddMusicMode = getMViewModel().getIsAddMusicMode();
                    String recommendationId = getMViewModel().getRecommendationId();
                    c25368t.getClass();
                    InterfaceC2854a interfaceC2854a = c25368t.f87078m;
                    if (interfaceC2854a != null) {
                        c11950t0.f42888b = interfaceC2854a;
                    }
                    map = badgingMap;
                    if (!((Boolean) new C25361m(c25368t, mediaEntity, c11950t0, map, recommendationId, iM13367d, isAddMusicMode).invoke(this)).booleanValue()) {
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
