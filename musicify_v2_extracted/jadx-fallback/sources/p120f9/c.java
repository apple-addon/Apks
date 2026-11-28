package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends p120f9.f {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final boolean f58033i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f58034j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f58035k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f58036l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final java.util.ArrayList f58037m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public android.util.SparseArray<com.apple.android.music.model.CollectionItemView> f58038n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final java.util.ArrayList f58039o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final java.util.ArrayList f58040p0;

    public c(android.content.Context r10, boolean r11, java.lang.String r12, int r13, com.apple.android.medialibrary.results.l... r14) {
            r9 = this;
            r0 = 0
            r3 = r14[r0]
            r6 = 0
            r5 = 1
            r1 = r9
            r2 = r10
            r4 = r11
            r7 = r12
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1.f58033i0 = r5
            r1.f58028h = r2
            r9 = r14[r0]
            int r10 = r14.length
            r11 = r0
        L15:
            r12 = 1
            if (r11 >= r10) goto L38
            r13 = r14[r11]
            if (r13 == 0) goto L30
            boolean r2 = r13.h()
            if (r2 != 0) goto L30
            int r2 = r13.getItemCount()
            if (r2 != 0) goto L29
            goto L30
        L29:
            int r9 = r1.f58036l0
            int r9 = r9 + r12
            r1.f58036l0 = r9
            r9 = r13
            goto L35
        L30:
            if (r13 == 0) goto L35
            r13.release()
        L35:
            int r11 = r11 + 1
            goto L15
        L38:
            if (r9 == 0) goto L42
            int r10 = r9.getItemCount()
            if (r10 <= 0) goto L42
            r10 = r12
            goto L43
        L42:
            r10 = r0
        L43:
            if (r4 == 0) goto L49
            if (r10 == 0) goto L49
            r10 = r12
            goto L4a
        L49:
            r10 = r0
        L4a:
            r1.f58018W = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r1.f58039o0 = r10
            int r11 = r1.f58036l0
            r13 = 0
            if (r11 <= r12) goto L79
            r9 = r14[r0]
            com.apple.android.medialibrary.results.l r10 = r1.f58023c
            if (r10 == 0) goto L63
            if (r10 == r9) goto L63
            r10.release()
        L63:
            r1.f58023c = r9
            if (r9 == 0) goto L6e
            int r9 = r9.getItemCount()
            r1.f58029j = r9
            goto L72
        L6e:
            r1.f58029j = r0
            r1.f58030k = r13
        L72:
            java.util.ArrayList r9 = r1.v(r14)
            r1.f58037m0 = r9
            goto L9c
        L79:
            com.apple.android.medialibrary.results.l r11 = r1.f58023c
            if (r11 == 0) goto L82
            if (r11 == r9) goto L82
            r11.release()
        L82:
            r1.f58023c = r9
            if (r9 == 0) goto L8d
            int r9 = r9.getItemCount()
            r1.f58029j = r9
            goto L91
        L8d:
            r1.f58029j = r0
            r1.f58030k = r13
        L91:
            java.util.ArrayList r9 = r1.v(r14)
            r1.f58037m0 = r9
            com.apple.android.medialibrary.results.l r9 = r1.f58023c
            r10.add(r9)
        L9c:
            int r9 = r1.f58035k0
            int r10 = r1.f58018W
            int r9 = r9 + r10
            r1.f58034j0 = r9
            return
    }

    public c(android.content.Context r10, boolean r11, java.lang.String r12, int r13, java.util.List... r14) {
            r9 = this;
            r0 = 0
            r3 = r14[r0]
            r6 = 0
            r5 = 1
            r1 = r9
            r2 = r10
            r4 = r11
            r7 = r12
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1.f58033i0 = r5
            r1.f58028h = r2
            r9 = r14[r0]
            int r10 = r14.length
            r11 = r0
        L15:
            r12 = 1
            if (r11 >= r10) goto L2c
            r13 = r14[r11]
            if (r13 == 0) goto L29
            int r2 = r13.size()
            if (r2 != 0) goto L23
            goto L29
        L23:
            int r9 = r1.f58036l0
            int r9 = r9 + r12
            r1.f58036l0 = r9
            r9 = r13
        L29:
            int r11 = r11 + 1
            goto L15
        L2c:
            if (r9 == 0) goto L36
            boolean r10 = r9.isEmpty()
            if (r10 != 0) goto L36
            r10 = r12
            goto L37
        L36:
            r10 = r0
        L37:
            if (r4 == 0) goto L3d
            if (r10 == 0) goto L3d
            r10 = r12
            goto L3e
        L3d:
            r10 = r0
        L3e:
            r1.f58018W = r10
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            r1.f58040p0 = r10
            int r11 = r1.f58036l0
            r13 = 0
            if (r11 <= r12) goto L64
            r9 = r14[r0]
            r1.f58025e = r9
            if (r9 == 0) goto L59
            int r9 = r9.size()
            r1.f58029j = r9
            goto L5d
        L59:
            r1.f58029j = r0
            r1.f58030k = r13
        L5d:
            java.util.ArrayList r9 = r1.w(r14)
            r1.f58037m0 = r9
            goto L7e
        L64:
            r1.f58025e = r9
            if (r9 == 0) goto L6f
            int r9 = r9.size()
            r1.f58029j = r9
            goto L73
        L6f:
            r1.f58029j = r0
            r1.f58030k = r13
        L73:
            java.util.ArrayList r9 = r1.w(r14)
            r1.f58037m0 = r9
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r9 = r1.f58025e
            r10.add(r9)
        L7e:
            int r9 = r1.f58035k0
            int r10 = r1.f58018W
            int r9 = r9 + r10
            r1.f58034j0 = r9
            return
    }

    @Override // p120f9.f, p120f9.b, com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r4) {
            r3 = this;
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r3.f58025e
            r1 = 1
            if (r0 != 0) goto L17
            int r0 = r3.f58018W
            if (r0 != r1) goto L17
            if (r4 != 0) goto L17
            g9.a r4 = new g9.a
            int r0 = r3.f58029j
            java.lang.String r1 = r3.f58031x
            int r3 = r3.l
            r4.<init>(r1, r3, r0)
            return r4
        L17:
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r0 = r3.f58038n0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto L2a
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r3 = r3.f58038n0
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            return r3
        L2a:
            java.util.ArrayList r0 = r3.f58037m0
            if (r0 == 0) goto L86
            int r2 = r3.f58034j0
            if (r4 >= r2) goto L86
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            int r0 = java.util.Collections.binarySearch(r0, r2)
            if (r0 >= 0) goto L41
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 - r1
        L41:
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r2 = r3.f58038n0
            int r0 = r0 - r1
            int r2 = r2.keyAt(r0)
            int r2 = r2 + r1
            int r4 = r4 - r2
            java.util.ArrayList r1 = r3.f58040p0
            r2 = 0
            if (r1 != 0) goto L68
            java.util.ArrayList r3 = r3.f58039o0
            java.lang.Object r1 = r3.get(r0)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            int r1 = r1.getItemCount()
            if (r4 >= r1) goto L85
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            com.apple.android.music.model.CollectionItemView r3 = r3.getItemAtIndex(r4)
            return r3
        L68:
            java.lang.Object r3 = r1.get(r0)
            java.util.List r3 = (java.util.List) r3
            int r3 = r3.size()
            if (r4 >= r3) goto L85
            java.lang.Object r3 = r1.get(r0)
            java.util.List r3 = (java.util.List) r3
            java.lang.Object r3 = r3.get(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            com.apple.android.music.model.CollectionItemView r3 = r3.toCollectionItemView(r2)
            return r3
        L85:
            return r2
        L86:
            com.apple.android.music.model.CollectionItemView r3 = super.getItemAtIndex(r4)
            return r3
    }

    @Override // p120f9.b, com.apple.android.music.common.w0
    public final void release() {
            r3 = this;
            super.release()
            java.util.ArrayList r0 = r3.f58039o0
            r1 = 0
            if (r0 != 0) goto Lb
            r3.f58036l0 = r1
            return
        Lb:
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r0.next()
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            r2.release()
            goto Lf
        L1f:
            r3.f58036l0 = r1
            return
    }

    @Override // p120f9.f, p120f9.b
    public final boolean t(int r4) {
            r3 = this;
            int r0 = r3.f58018W
            r1 = 1
            if (r0 != r1) goto L8
            if (r4 != 0) goto L8
            goto L2f
        L8:
            boolean r0 = r3.f58014Q
            if (r0 == 0) goto L18
            com.apple.android.music.model.CollectionItemView r0 = r3.getItemAtIndex(r4)
            int r0 = r0.getContentType()
            r2 = 2
            if (r0 != r2) goto L18
            goto L2f
        L18:
            java.util.ArrayList r0 = r3.f58037m0
            if (r0 == 0) goto L26
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            boolean r0 = r0.contains(r2)
            if (r0 != 0) goto L2f
        L26:
            boolean r0 = r3.f58033i0
            if (r0 != 0) goto L30
            int r3 = r3.f58034j0
            int r3 = r3 - r1
            if (r4 != r3) goto L30
        L2f:
            return r1
        L30:
            r3 = 0
            return r3
    }

    public final java.util.ArrayList v(com.apple.android.medialibrary.results.l... r10) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.length
            r0.<init>(r1)
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r1 = r9.f58038n0
            if (r1 != 0) goto L11
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r9.f58038n0 = r1
        L11:
            int r1 = r9.f58018W
            int r2 = r10.length
            r3 = 0
            r4 = r3
        L16:
            if (r4 >= r2) goto L67
            r5 = r10[r4]
            if (r5 == 0) goto L5f
            boolean r6 = r5.h()
            if (r6 != 0) goto L5f
            int r6 = r5.getItemCount()
            if (r6 != 0) goto L29
            goto L5f
        L29:
            java.util.ArrayList r6 = r9.f58039o0
            r6.add(r5)
            int r6 = r9.f58035k0
            int r7 = r5.getItemCount()
            int r7 = r7 + 1
            int r7 = r7 + r6
            r9.f58035k0 = r7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            r0.add(r6)
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r6 = r9.f58038n0
            com.apple.android.music.model.CollectionItemView r7 = r5.getItemAtIndex(r3)
            int r7 = r7.getContentType()
            java.lang.String r7 = r9.x(r7)
            com.apple.android.music.model.CommonHeaderCollectionItem r8 = new com.apple.android.music.model.CommonHeaderCollectionItem
            r8.<init>(r7)
            r6.put(r1, r8)
            int r5 = r5.getItemCount()
            int r5 = r5 + r1
            int r5 = r5 + 1
            r1 = r5
            goto L64
        L5f:
            if (r5 == 0) goto L64
            r5.release()
        L64:
            int r4 = r4 + 1
            goto L16
        L67:
            int r10 = r9.f58035k0
            r9.f58029j = r10
            return r0
    }

    public final java.util.ArrayList w(java.util.List... r10) {
            r9 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.length
            r0.<init>(r1)
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r1 = r9.f58038n0
            if (r1 != 0) goto L11
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            r9.f58038n0 = r1
        L11:
            int r1 = r9.f58018W
            int r2 = r10.length
            r3 = 0
            r4 = r3
        L16:
            if (r4 >= r2) goto L5d
            r5 = r10[r4]
            if (r5 == 0) goto L5a
            int r6 = r5.size()
            if (r6 != 0) goto L23
            goto L5a
        L23:
            java.util.ArrayList r6 = r9.f58040p0
            r6.add(r5)
            int r6 = r9.f58035k0
            int r7 = r5.size()
            int r7 = r7 + 1
            int r7 = r7 + r6
            r9.f58035k0 = r7
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            r0.add(r6)
            android.util.SparseArray<com.apple.android.music.model.CollectionItemView> r6 = r9.f58038n0
            java.lang.Object r7 = r5.get(r3)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            int r7 = r7.getContentType()
            java.lang.String r7 = r9.x(r7)
            com.apple.android.music.model.CommonHeaderCollectionItem r8 = new com.apple.android.music.model.CommonHeaderCollectionItem
            r8.<init>(r7)
            r6.put(r1, r8)
            int r5 = r5.size()
            int r5 = r5 + r1
            int r5 = r5 + 1
            r1 = r5
        L5a:
            int r4 = r4 + 1
            goto L16
        L5d:
            int r10 = r9.f58035k0
            r9.f58029j = r10
            return r0
    }

    public final java.lang.String x(int r2) {
            r1 = this;
            r0 = 2
            if (r2 == r0) goto L32
            r0 = 3
            if (r2 == r0) goto L28
            r0 = 5
            if (r2 == r0) goto L28
            r0 = 30
            if (r2 == r0) goto L1e
            r0 = 33
            if (r2 == r0) goto L14
            java.lang.String r1 = ""
            return r1
        L14:
            android.content.Context r1 = r1.f58028h
            r2 = 2132019723(0x7f140a0b, float:1.9677789E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L1e:
            android.content.Context r1 = r1.f58028h
            r2 = 2132018948(0x7f140704, float:1.9676217E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L28:
            android.content.Context r1 = r1.f58028h
            r2 = 2132017549(0x7f14018d, float:1.967338E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
        L32:
            android.content.Context r1 = r1.f58028h
            r2 = 2132019972(0x7f140b04, float:1.9678294E38)
            java.lang.String r1 = r1.getString(r2)
            return r1
    }
}
