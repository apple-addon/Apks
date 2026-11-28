package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class f extends p120f9.b {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f58043b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f58044c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public java.lang.String f58045d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public java.lang.String f58046e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public p120f9.e f58047f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public p141g9.a f58048g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final java.lang.String f58049h0;

    public f(android.content.Context r1, com.apple.android.medialibrary.results.l r2, boolean r3, boolean r4, boolean r5, java.lang.String r6, int r7) {
            r0 = this;
            r0.<init>(r1, r2, r6, r7)
            r0.f58028h = r1
            r1 = 0
            r7 = 1
            if (r2 == 0) goto L11
            int r2 = r2.getItemCount()
            if (r2 <= 0) goto L11
            r2 = r7
            goto L12
        L11:
            r2 = r1
        L12:
            if (r3 == 0) goto L17
            if (r2 == 0) goto L17
            r1 = r7
        L17:
            r0.f58018W = r1
            r0.f58043b0 = r4
            r0.f58049h0 = r6
            if (r5 == 0) goto L41
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            if (r1 == 0) goto L41
            java.util.Vector r1 = r1.n()
            if (r1 == 0) goto L41
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            java.util.Vector r1 = r1.n()
            java.util.ArrayList r1 = r0.n(r1)
            r0.f58016U = r1
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            java.util.Vector r1 = r1.n()
            int r1 = r1.size()
            r0.f58015T = r1
        L41:
            return
    }

    public f(android.content.Context r1, java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r2, boolean r3, boolean r4, boolean r5, java.lang.String r6, int r7) {
            r0 = this;
            r0.<init>(r7, r1, r6, r2)
            r0.f58028h = r1
            r1 = 0
            r7 = 1
            if (r2 == 0) goto L11
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L11
            r2 = r7
            goto L12
        L11:
            r2 = r1
        L12:
            if (r3 == 0) goto L17
            if (r2 == 0) goto L17
            r1 = r7
        L17:
            r0.f58018W = r1
            r0.f58043b0 = r4
            r0.f58049h0 = r6
            if (r5 == 0) goto L41
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            if (r1 == 0) goto L41
            java.util.Vector r1 = r1.n()
            if (r1 == 0) goto L41
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            java.util.Vector r1 = r1.n()
            java.util.ArrayList r1 = r0.n(r1)
            r0.f58016U = r1
            com.apple.android.medialibrary.results.l r1 = r0.f58023c
            java.util.Vector r1 = r1.n()
            int r1 = r1.size()
            r0.f58015T = r1
        L41:
            return
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r4) {
            r3 = this;
            com.apple.android.medialibrary.results.l r0 = r3.f58023c
            if (r0 != 0) goto L8
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f58025e
            if (r1 == 0) goto L6d
        L8:
            if (r0 == 0) goto L12
            boolean r0 = r0.h()
            if (r0 == 0) goto L12
            r0 = 0
            goto L14
        L12:
            int r0 = r3.f58029j
        L14:
            if (r4 != 0) goto L2f
            int r1 = r3.f58018W
            r2 = 1
            if (r1 != r2) goto L2f
            g9.a r4 = r3.f58048g0
            if (r4 != 0) goto L2c
            g9.a r4 = new g9.a
            int r0 = r3.f58029j
            java.lang.String r1 = r3.f58031x
            int r2 = r3.l
            r4.<init>(r1, r2, r0)
            r3.f58048g0 = r4
        L2c:
            g9.a r3 = r3.f58048g0
            return r3
        L2f:
            int r1 = r3.f58018W
            int r0 = r0 + r1
            if (r4 >= r0) goto L3a
            int r4 = r4 - r1
            com.apple.android.music.model.CollectionItemView r3 = super.getItemAtIndex(r4)
            return r3
        L3a:
            if (r4 != r0) goto L6d
            f9.e r4 = r3.f58047f0
            if (r4 != 0) goto L6a
            r4 = 27
            int r0 = r3.l
            if (r0 == r4) goto L5a
            android.content.Context r4 = r3.f58028h
            java.lang.String r0 = r3.f58046e0
            if (r0 != 0) goto L4e
            java.lang.String r0 = r3.f58049h0
        L4e:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2132019461(0x7f140905, float:1.9677258E38)
            java.lang.String r4 = r4.getString(r1, r0)
            goto L63
        L5a:
            android.content.Context r4 = r3.f58028h
            r0 = 2132019674(0x7f1409da, float:1.967769E38)
            java.lang.String r4 = r4.getString(r0)
        L63:
            f9.e r0 = new f9.e
            r0.<init>(r3, r4)
            r3.f58047f0 = r0
        L6a:
            f9.e r3 = r3.f58047f0
            return r3
        L6d:
            r3 = 0
            return r3
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r3 = this;
            com.apple.android.medialibrary.results.l r0 = r3.f58023c
            r1 = 0
            if (r0 == 0) goto Lb
            boolean r0 = r0.h()
            if (r0 == 0) goto Lf
        Lb:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r3.f58025e
            if (r0 == 0) goto L30
        Lf:
            int r0 = r3.f58029j
            if (r0 <= 0) goto L30
            int r2 = r3.f58018W
            int r0 = r0 + r2
            boolean r2 = r3.f58043b0
            if (r2 != 0) goto L2f
            java.lang.String r2 = r3.f58045d0
            if (r2 == 0) goto L2f
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L2f
            java.lang.String r2 = "0"
            java.lang.String r3 = r3.f58045d0
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L2f
            r1 = 1
        L2f:
            int r1 = r1 + r0
        L30:
            return r1
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // p120f9.b
    public boolean t(int r4) {
            r3 = this;
            int r0 = r3.f58018W
            r1 = 1
            if (r0 != r1) goto L8
            if (r4 != 0) goto L8
            goto L27
        L8:
            boolean r0 = r3.f58043b0
            if (r0 != 0) goto L28
            java.lang.String r0 = r3.f58045d0
            if (r0 == 0) goto L28
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L28
            java.lang.String r0 = "0"
            java.lang.String r2 = r3.f58045d0
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L28
            int r3 = r3.getItemCount()
            int r3 = r3 - r1
            if (r4 != r3) goto L28
        L27:
            return r1
        L28:
            r3 = 0
            return r3
    }
}
