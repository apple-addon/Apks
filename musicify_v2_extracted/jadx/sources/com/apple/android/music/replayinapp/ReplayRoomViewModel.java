package com.apple.android.music.replayinapp;

import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "Lcom/apple/android/music/room2/PathRoomViewModel;", "", "viewId", "path", "", "queryParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "prepareEntities", "(Ljava/util/List;)Ljava/util/List;", "Ljava/lang/String;", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayRoomViewModel extends PathRoomViewModel {
    public static final int $stable = 0;
    private final String viewId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f48487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map<String, String> f48488c;

        public a(String str, String str2, Map<String, String> queryParams) {
            kotlin.jvm.internal.l.g(queryParams, "queryParams");
            this.f48486a = str;
            this.f48487b = str2;
            this.f48488c = queryParams;
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends b0> T a(Class<T> cls) {
            return new ReplayRoomViewModel(this.f48486a, this.f48487b, this.f48488c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayRoomViewModel(String str, String str2, Map<String, String> queryParams) {
        super(str2, queryParams, null, 4, null);
        kotlin.jvm.internal.l.g(queryParams, "queryParams");
        this.viewId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.room2.PathRoomViewModel
    public List<MediaEntity> prepareEntities(List<? extends MediaEntity> entities) {
        String str = this.viewId;
        return str != null ? q.e(str, entities) : entities;
    }
}
