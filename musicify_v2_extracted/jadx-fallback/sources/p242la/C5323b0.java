package p242la;

/* JADX INFO: renamed from: la.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5323b0 implements p308oi.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistFragment f63860a;

    public /* synthetic */ C5323b0(com.apple.android.music.profiles2.ArtistFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f63860a = r1
            return
    }

    @Override // p308oi.s
    public final java.lang.Object k(java.lang.Object r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
            r7 = this;
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = (java.lang.String) r9
            java.util.List r10 = (java.util.List) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            int r0 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.android.music.profiles2.ArtistFragment r7 = r7.f63860a
            boolean r0 = r7.isFragmentFinishing()
            if (r0 == 0) goto L28
            goto Ld3
        L28:
            com.apple.android.music.profiles2.ArtistViewModel r0 = r7.y1()
            java.lang.String r4 = r0.getRecommendationId()
            java.util.Map r11 = com.apple.android.music.profiles2.ArtistFragment.w1(r9, r11)
            com.apple.android.music.common.t0 r0 = r7.x1()
            r0.f41698e = r11
            java.lang.String r11 = "TOP_SONGS"
            boolean r11 = r8.equals(r11)
            r0 = 0
            java.lang.String r1 = "sectionName"
            if (r11 == 0) goto L96
            boolean r8 = r7.isAddMusicMode()
            if (r8 == 0) goto L4d
            goto Ld3
        L4d:
            android.content.Context r3 = r7.getContext()
            if (r3 != 0) goto L55
            goto Ld3
        L55:
            if (r12 < 0) goto Ld3
            java.util.Collection r10 = (java.util.Collection) r10
            int r8 = r10.size()
            if (r12 >= r8) goto Ld3
            r11 = r1
            p7.a r1 = new p7.a
            r8 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r8]
            java.lang.Object[] r10 = r10.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r10
            r1.<init>(r10, r0, r0)
            com.apple.android.music.model.CollectionItemView r2 = r1.getItemAtIndex(r12)
            com.apple.android.music.common.t0 r7 = r7.x1()
            java.util.ArrayList r5 = r7.L(r12, r2)
            if (r9 == 0) goto L90
            int r7 = r9.length()
            if (r7 != 0) goto L83
            goto L90
        L83:
            android.util.Pair r7 = new android.util.Pair
            r7.<init>(r11, r9)
            android.util.Pair[] r6 = new android.util.Pair[]{r7}
            com.apple.android.music.player.L0.v(r1, r2, r3, r4, r5, r6)
            goto Ld3
        L90:
            android.util.Pair[] r6 = new android.util.Pair[r8]
            com.apple.android.music.player.L0.v(r1, r2, r3, r4, r5, r6)
            goto Ld3
        L96:
            r11 = r1
            com.apple.android.music.common.t0 r1 = r7.x1()
            if (r9 == 0) goto La2
            java.util.Map r9 = F9.d.a(r11, r9)
            goto La3
        La2:
            r9 = r0
        La3:
            r1.f41699f = r9
            java.lang.String r9 = "KEY_RECOMMENDATION_ID"
            android.os.Bundle r9 = F9.g.d(r9, r4)
            java.lang.Object r10 = p042bi.v.e0(r12, r10)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            if (r10 != 0) goto Lb4
            goto Ld3
        Lb4:
            java.lang.String r11 = "FEATURED_CONTENT"
            boolean r8 = r8.equals(r11)
            if (r8 == 0) goto Lbe
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.gridItem
        Lbe:
            android.view.View r8 = r7.v1()
            r11 = 2131363720(0x7f0a0788, float:1.8347257E38)
            r8.setTag(r11, r0)
            com.apple.android.music.common.t0 r8 = r7.x1()
            android.view.View r7 = r7.v1()
            r8.j(r10, r7, r12, r9)
        Ld3:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
