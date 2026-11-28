package com.apple.android.music.replayinapp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/replayinapp/ReplayRoomViewModel;", "Lcom/apple/android/music/room2/PathRoomViewModel;", "", "viewId", "path", "", "queryParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entities", "prepareEntities", "(Ljava/util/List;)Ljava/util/List;", "Ljava/lang/String;", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReplayRoomViewModel extends com.apple.android.music.room2.PathRoomViewModel {
    public static final int $stable = 0;
    private final java.lang.String viewId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f48486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f48487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.String> f48488c;

        public a(java.lang.String r2, java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4) {
                r1 = this;
                java.lang.String r0 = "queryParams"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f48486a = r2
                r1.f48487b = r3
                r1.f48488c = r4
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r3) {
                r2 = this;
                com.apple.android.music.replayinapp.ReplayRoomViewModel r3 = new com.apple.android.music.replayinapp.ReplayRoomViewModel
                java.util.Map<java.lang.String, java.lang.String> r0 = r2.f48488c
                java.lang.String r1 = r2.f48486a
                java.lang.String r2 = r2.f48487b
                r3.<init>(r1, r2, r0)
                return r3
        }
    }

    public ReplayRoomViewModel(java.lang.String r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10) {
            r7 = this;
            java.lang.String r0 = "queryParams"
            kotlin.jvm.internal.l.g(r10, r0)
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r1.viewId = r8
            return
    }

    @Override // com.apple.android.music.room2.PathRoomViewModel
    public java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> prepareEntities(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            java.lang.String r0 = r0.viewId
            if (r0 == 0) goto L9
            java.util.ArrayList r0 = com.apple.android.music.replayinapp.q.e(r0, r1)
            return r0
        L9:
            return r1
    }
}
