package com.apple.android.music.download;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.apple.android.music.common.w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.download.d f43043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.download.e.a f43044d;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.common.w0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.ArrayList f43045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.e f43046d;

        public a(com.apple.android.music.download.e r1, java.util.ArrayList r2) {
                r0 = this;
                r0.f43046d = r1
                r0.<init>()
                r0.f43045c = r2
                android.util.LruCache r0 = new android.util.LruCache
                r1 = 100
                r0.<init>(r1)
                return
        }

        @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView, Z6.f
        public final com.apple.android.music.model.CollectionItemView clone() {
                r2 = this;
                com.apple.android.music.model.CollectionItemView r0 = super.clone()
                com.apple.android.music.download.e$a r0 = (com.apple.android.music.download.e.a) r0
                java.util.ArrayList r1 = r2.f43045c
                if (r1 == 0) goto L14
                java.util.ArrayList r1 = new java.util.ArrayList
                java.util.ArrayList r2 = r2.f43045c
                r1.<init>(r2)
                r0.f43045c = r1
                return r0
            L14:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                r0.f43045c = r2
                return r0
        }

        @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.model.CollectionItemView r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r2) {
                r1 = this;
                java.util.ArrayList r1 = r1.f43045c
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
                if (r1 == 0) goto L16
                float r2 = r1.getProgress()
                r0 = 0
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 >= 0) goto L16
                r1.setProgress(r0)
            L16:
                return r1
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final int getItemCount() {
                r0 = this;
                java.util.ArrayList r0 = r0.f43045c
                if (r0 == 0) goto L9
                int r0 = r0.size()
                return r0
            L9:
                r0 = 0
                return r0
        }

        public final synchronized int n(long r5) {
                r4 = this;
                monitor-enter(r4)
                java.util.ArrayList r0 = r4.f43045c     // Catch: java.lang.Throwable -> L2b
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2b
                r1 = 0
            L8:
                boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2b
                if (r2 == 0) goto L2d
                java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2b
                H8.b r2 = (H8.b) r2     // Catch: java.lang.Throwable -> L2b
                long r2 = r2.f6179a     // Catch: java.lang.Throwable -> L2b
                int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r2 == 0) goto L1d
                int r1 = r1 + 1
                goto L8
            L1d:
                r0.remove()     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.download.e r5 = r4.f43046d     // Catch: java.lang.Throwable -> L2b
                com.apple.android.music.download.d r5 = r5.f43043c     // Catch: java.lang.Throwable -> L2b
                r5.getClass()     // Catch: java.lang.Throwable -> L2b
                int r1 = r1 + 1
                monitor-exit(r4)
                return r1
            L2b:
                r5 = move-exception
                goto L30
            L2d:
                monitor-exit(r4)
                r4 = -1
                return r4
            L30:
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L2b
                throw r5
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final void removeItemAt(int r2) {
                r1 = this;
                java.util.ArrayList r0 = r1.f43045c
                if (r0 == 0) goto L10
                int r0 = r0.size()
                if (r2 < r0) goto Lb
                goto L10
            Lb:
                java.util.ArrayList r1 = r1.f43045c
                r1.remove(r2)
            L10:
                return
        }
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView, Z6.f
    public final com.apple.android.music.model.CollectionItemView clone() {
            r2 = this;
            com.apple.android.music.model.CollectionItemView r0 = super.clone()
            com.apple.android.music.download.e r0 = (com.apple.android.music.download.e) r0
            com.apple.android.music.download.e$a r1 = r2.f43044d
            com.apple.android.music.model.CollectionItemView r1 = r1.clone()
            com.apple.android.music.download.e$a r1 = (com.apple.android.music.download.e.a) r1
            r0.f43044d = r1
            com.apple.android.music.download.d r2 = r2.f43043c
            com.apple.android.music.model.CollectionItemView r2 = r2.clone()
            com.apple.android.music.download.d r2 = (com.apple.android.music.download.d) r2
            r0.f43043c = r2
            return r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r2) {
            r1 = this;
            com.apple.android.music.download.d r0 = r1.f43043c
            r0.getClass()
            r0 = 1
            if (r2 >= r0) goto Lf
            com.apple.android.music.download.d r1 = r1.f43043c
            r1.getClass()
            r1 = 2
            return r1
        Lf:
            com.apple.android.music.download.e$a r2 = r1.f43044d
            com.apple.android.music.download.d r1 = r1.f43043c
            r1.getClass()
            r2.getClass()
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r3) {
            r2 = this;
            com.apple.android.music.download.d r0 = r2.f43043c
            r0.getClass()
            r0 = 1
            if (r3 >= r0) goto Ld
            com.apple.android.music.download.d r2 = r2.f43043c
            com.apple.android.music.download.c r2 = r2.f43042d
            return r2
        Ld:
            com.apple.android.music.download.e$a r1 = r2.f43044d
            com.apple.android.music.download.d r2 = r2.f43043c
            r2.getClass()
            int r3 = r3 - r0
            com.apple.android.music.model.CollectionItemView r2 = r1.getItemAtIndex(r3)
            r2.setInLibrary(r0)
            return r2
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r1 = this;
            com.apple.android.music.download.d r0 = r1.f43043c
            r0.getClass()
            com.apple.android.music.download.e$a r1 = r1.f43044d
            int r1 = r1.getItemCount()
            int r1 = r1 + 1
            return r1
    }

    public final synchronized com.apple.android.music.model.BaseContentItem n(int r5, long r6) {
            r4 = this;
            monitor-enter(r4)
            com.apple.android.music.download.d r0 = r4.f43043c     // Catch: java.lang.Throwable -> L2a
            r0.getClass()     // Catch: java.lang.Throwable -> L2a
            int r5 = r5 + (-1)
            r0 = 0
            if (r5 < 0) goto L39
            com.apple.android.music.download.e$a r1 = r4.f43044d     // Catch: java.lang.Throwable -> L2a
            int r1 = r1.getItemCount()     // Catch: java.lang.Throwable -> L2a
            if (r5 >= r1) goto L39
            com.apple.android.music.download.e$a r1 = r4.f43044d     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.model.CollectionItemView r1 = r1.getItemAtIndex(r5)     // Catch: java.lang.Throwable -> L2a
            com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1     // Catch: java.lang.Throwable -> L2a
            long r2 = r1.getPersistentId()     // Catch: java.lang.Throwable -> L2a
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L2c
            com.apple.android.music.download.e$a r6 = r4.f43044d     // Catch: java.lang.Throwable -> L2a
            r6.removeItemAt(r5)     // Catch: java.lang.Throwable -> L2a
            r0 = r1
            goto L37
        L2a:
            r5 = move-exception
            goto L43
        L2c:
            r1.getPersistentId()     // Catch: java.lang.Throwable -> L2a
            java.lang.Throwable r5 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L2a
            r5.<init>()     // Catch: java.lang.Throwable -> L2a
            r5.fillInStackTrace()     // Catch: java.lang.Throwable -> L2a
        L37:
            monitor-exit(r4)
            return r0
        L39:
            java.lang.Throwable r5 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L2a
            r5.<init>()     // Catch: java.lang.Throwable -> L2a
            r5.fillInStackTrace()     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r4)
            return r0
        L43:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2a
            throw r5
    }
}
