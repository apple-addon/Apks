package p318p7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity[] f68115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f68116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f68117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView[] f68118d;

    public a(com.apple.android.music.mediaapi.models.MediaEntity[] r1, android.os.Bundle r2, com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r0 = this;
            r0.<init>()
            r0.f68115a = r1
            r0.f68116b = r2
            r0.f68117c = r3
            if (r1 == 0) goto Ld
            int r1 = r1.length
            goto Le
        Ld:
            r1 = 0
        Le:
            com.apple.android.music.model.CollectionItemView[] r1 = new com.apple.android.music.model.CollectionItemView[r1]
            r0.f68118d = r1
            return
    }

    @Override // Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public final com.apple.android.music.model.CollectionItemView clone() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ java.lang.Object m573clone() {
            r0 = this;
            r0.clone()
            r0 = 0
            throw r0
    }

    @Override // Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r3) {
            r2 = this;
            com.apple.android.music.model.CollectionItemView[] r0 = r2.f68118d
            r1 = r0[r3]
            if (r1 != 0) goto L27
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r2.f68115a
            if (r1 == 0) goto L15
            r1 = r1[r3]
            if (r1 == 0) goto L15
            android.os.Bundle r2 = r2.f68116b
            com.apple.android.music.model.CollectionItemView r2 = r1.toCollectionItemView(r2)
            goto L16
        L15:
            r2 = 0
        L16:
            r0[r3] = r2
            if (r2 == 0) goto L1b
            return r2
        L1b:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r0 = "Error invalid item at index: "
            java.lang.String r3 = F9.c.a(r3, r0)
            r2.<init>(r3)
            throw r2
        L27:
            return r1
    }

    @Override // Z6.f
    public final int getItemCount() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.f68115a
            if (r0 == 0) goto L6
            int r0 = r0.length
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public final int getItemPosition(com.apple.android.music.model.CollectionItemView r6) {
            r5 = this;
            r0 = -1
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.f68115a
            if (r5 == 0) goto L21
            int r1 = r5.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L21
            r3 = r5[r2]
            java.lang.String r3 = r3.getId()
            if (r6 == 0) goto L16
            java.lang.String r4 = r6.getId()
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L1e
            return r2
        L1e:
            int r2 = r2 + 1
            goto L7
        L21:
            return r0
    }

    @Override // Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public final void removeItemAt(int r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
