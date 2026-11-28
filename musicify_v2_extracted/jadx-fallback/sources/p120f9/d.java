package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends p120f9.b {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f58041b0;

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public d(android.content.Context r1, com.apple.android.medialibrary.results.l r2, boolean r3, boolean r4, java.lang.String r5, int r6) {
            r0 = this;
            r0.<init>(r1, r2, r5, r6)
            r1 = 0
            r5 = 1
            if (r2 == 0) goto Lf
            int r2 = r2.getItemCount()
            if (r2 <= 0) goto Lf
            r2 = r5
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r3 == 0) goto L15
            if (r2 == 0) goto L15
            r1 = r5
        L15:
            r0.f58018W = r1
            if (r4 == 0) goto L26
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            if (r1 == 0) goto L26
            java.util.Vector r1 = r1.n()
            if (r1 == 0) goto L26
            r0.v()
        L26:
            r0.f58041b0 = r4
            return
    }

    public d(android.content.Context r1, java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2, boolean r3, boolean r4, java.lang.String r5, int r6) {
            r0 = this;
            r0.<init>(r6, r1, r5, r2)
            r1 = 0
            r5 = 1
            if (r2 == 0) goto Lf
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Lf
            r2 = r5
            goto L10
        Lf:
            r2 = r1
        L10:
            if (r3 == 0) goto L15
            if (r2 == 0) goto L15
            r1 = r5
        L15:
            r0.f58018W = r1
            if (r4 == 0) goto L26
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            if (r1 == 0) goto L26
            java.util.Vector r1 = r1.n()
            if (r1 == 0) goto L26
            r0.v()
        L26:
            r0.f58041b0 = r4
            return
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r5) {
            r4 = this;
            int r0 = r4.f58018W
            r1 = 1
            if (r0 != r1) goto L13
            if (r5 != 0) goto L13
            g9.a r5 = new g9.a
            int r0 = r4.f58029j
            java.lang.String r1 = r4.f58031x
            int r4 = r4.l
            r5.<init>(r1, r4, r0)
            return r5
        L13:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r4.f58025e
            if (r0 != 0) goto L32
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r0 = r4.f58017V
            if (r0 == 0) goto L32
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L32
            java.util.HashMap<java.lang.Integer, com.apple.android.music.model.CollectionItemView> r4 = r4.f58017V
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            return r4
        L32:
            java.util.List<java.lang.Integer> r0 = r4.f58016U
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            int r0 = java.util.Collections.binarySearch(r0, r2)
            if (r0 >= 0) goto L43
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 - r1
        L43:
            int r0 = r5 - r0
            int r1 = r4.f58018W
            int r0 = r0 - r1
            com.apple.android.music.model.CollectionItemView r0 = super.getItemAtIndex(r0)
            if (r0 != 0) goto L50
            r4 = 0
            return r4
        L50:
            boolean r1 = r4.r(r0)
            if (r1 == 0) goto L5c
            boolean r1 = r4.f58013M
            r0.setPlaying(r1)
            goto L60
        L5c:
            r1 = 0
            r0.setPlaying(r1)
        L60:
            long r1 = r0.getPersistentId()
            F.a<java.lang.Long, java.lang.Integer> r3 = r4.f58021Z
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            r3.put(r1, r2)
            java.lang.String r1 = r0.getId()
            F.a<java.lang.String, java.lang.Integer> r4 = r4.f58022a0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r1, r5)
            return r0
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r2 = this;
            int r0 = super.getItemCount()
            int r1 = r2.f58015T
            int r0 = r0 + r1
            int r2 = r2.f58018W
            int r0 = r0 + r2
            return r0
    }

    @Override // p120f9.b, com.apple.android.music.common.w0
    public final void release() {
            r1 = this;
            super.release()
            r0 = 0
            r1.f58015T = r0
            return
    }

    @Override // p120f9.b
    public final boolean t(int r3) {
            r2 = this;
            r0 = 1
            if (r3 != 0) goto L7
            int r1 = r2.f58018W
            if (r1 == r0) goto L13
        L7:
            java.util.List<java.lang.Integer> r2 = r2.f58016U
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto L14
        L13:
            return r0
        L14:
            r2 = 0
            return r2
    }

    public final void v() {
            r1 = this;
            boolean r0 = r1.f58041b0
            if (r0 == 0) goto L26
            com.apple.android.medialibrary.results.l r0 = r1.f58023c
            if (r0 == 0) goto L26
            java.util.Vector r0 = r0.n()
            if (r0 == 0) goto L26
            com.apple.android.medialibrary.results.l r0 = r1.f58023c
            java.util.Vector r0 = r0.n()
            java.util.ArrayList r0 = r1.n(r0)
            r1.f58016U = r0
            com.apple.android.medialibrary.results.l r0 = r1.f58023c
            java.util.Vector r0 = r0.n()
            int r0 = r0.size()
            r1.f58015T = r0
        L26:
            return
    }
}
