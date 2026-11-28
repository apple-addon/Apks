package p242la;

/* JADX INFO: renamed from: la.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5326c0 implements p308oi.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistFragment f63880a;

    public /* synthetic */ C5326c0(com.apple.android.music.profiles2.ArtistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f63880a = r1
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r1 = this;
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            int r0 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.profiles2.ArtistFragment r1 = r1.f63880a
            boolean r0 = r1.isFragmentFinishing()
            if (r0 == 0) goto L20
            goto L56
        L20:
            boolean r0 = r1.isAddMusicMode()
            if (r0 == 0) goto L27
            goto L56
        L27:
            if (r3 == 0) goto L2e
            java.lang.String r3 = r3.getTitle()
            goto L2f
        L2e:
            r3 = 0
        L2f:
            java.util.Map r2 = com.apple.android.music.profiles2.ArtistFragment.w1(r3, r2)
            com.apple.android.music.common.t0 r3 = r1.x1()
            r3.f41698e = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.profiles2.ArtistViewModel r3 = r1.y1()
            java.lang.String r3 = r3.getRecommendationId()
            java.lang.String r0 = "KEY_RECOMMENDATION_ID"
            r2.putString(r0, r3)
            com.apple.android.music.common.t0 r3 = r1.x1()
            android.view.View r1 = r1.v1()
            r3.q(r4, r1, r5, r2)
        L56:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
