package I6;

/* JADX INFO: renamed from: I6.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1312h extends I6.V<p472x6.a> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f7302i = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7304g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kotlin.Pair<java.lang.String, java.lang.Boolean>[] f7305h;

    /* JADX INFO: renamed from: I6.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            java.lang.Class<I6.h$a> r0 = I6.C1312h.a.class
            java.lang.String r0 = r0.getSimpleName()
            I6.C1312h.f7302i = r0
            return
    }

    public C1312h(int r2, com.apple.android.medialibrary.library.a r3, com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r4, M6.d r5, kotlin.Pair[] r6) {
            r1 = this;
            java.lang.String r0 = I6.C1312h.f7302i
            r1.<init>(r2, r0, r3)
            r1.f7303f = r4
            r1.f7304g = r5
            r1.f7305h = r6
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super p472x6.a> r10) {
            r9 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.ApproveCollaborationCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.ApproveCollaborationCallback
            Ah.b r1 = r9.f7272d
            G6.g r2 = r9.f7271c
            r0.<init>(r10, r1, r2)
            com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r10 = new com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative
            kotlin.Pair<java.lang.String, java.lang.Boolean>[] r1 = r9.f7305h
            int r2 = r1.length
            long r2 = (long) r2
            r10.<init>(r2)
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r2 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            r2.<init>()
            r3 = 0
            r4 = r3
        L19:
            int r5 = r1.length
            if (r4 >= r5) goto L5d
            r5 = 1
            java.lang.String[] r5 = new java.lang.String[r5]
            r6 = r1[r4]
            java.lang.Object r6 = r6.getFirst()
            r5[r3] = r6
            r10.put(r5)
            r5 = r1[r4]
            java.lang.Object r5 = r5.getSecond()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L3b
            r5 = 1
            goto L3d
        L3b:
            r5 = 0
        L3d:
            r7 = r1[r4]
            java.lang.Object r7 = r7.getFirst()
            r8 = r1[r4]
            java.lang.Object r8 = r8.getSecond()
            java.util.Objects.toString(r7)
            java.util.Objects.toString(r8)
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.Long[] r5 = new java.lang.Long[]{r5}
            r2.put(r5)
            int r4 = r4 + 1
            goto L19
        L5d:
            int r4 = r1.length
        L5e:
            if (r3 >= r4) goto L7c
            r5 = r1[r3]
            java.lang.Object r5 = r5.getFirst()
            r6 = r1[r3]
            java.lang.Object r6 = r6.getSecond()
            long r7 = (long) r3
            r10.get(r7)
            r2.get(r7)
            java.util.Objects.toString(r5)
            java.util.Objects.toString(r6)
            int r3 = r3 + 1
            goto L5e
        L7c:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r9.f7303f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            M6.d r9 = r9.f7304g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r9 = r9.f12307a
            r1.approveCollaboration(r9, r10, r2, r0)
            r0.deallocate()
            return
    }
}
