package Z7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends Z7.d<com.apple.android.music.model.CollectionItemView> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z6.f f28243g;

    public static void s(com.apple.android.music.model.PageModule r7, int r8, int r9, java.util.ArrayList r10) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = r7.getContentIds()
            int r1 = r1.size()
            if (r1 == 0) goto L14
            java.util.List r0 = r7.getContentIds()
            goto L30
        L14:
            java.util.List r1 = r7.getChildren()
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L30
            java.lang.Object r2 = r1.next()
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            java.lang.String r2 = r2.getId()
            r0.add(r2)
            goto L1c
        L30:
            int r1 = r0.size()
            int r9 = java.lang.Math.min(r9, r1)
            int r1 = r0.size()
            if (r1 == 0) goto L89
            if (r9 > r8) goto L41
            goto L89
        L41:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = r8
            r4 = r2
        L49:
            int r5 = r0.size()
            if (r3 >= r5) goto L6b
            int r5 = r9 - r8
            if (r4 >= r5) goto L6b
            java.lang.Object r5 = r0.get(r3)
            java.lang.String r5 = (java.lang.String) r5
            java.util.List r6 = r7.getContentIdsToSkipForPagination()
            boolean r6 = r6.contains(r5)
            if (r6 != 0) goto L66
            r1.add(r5)
        L66:
            int r4 = r4 + 1
            int r3 = r3 + 1
            goto L49
        L6b:
            r10.addAll(r1)
            java.util.List r7 = r7.getChildren()
            java.util.Iterator r7 = r7.iterator()
        L76:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L89
            java.lang.Object r8 = r7.next()
            com.apple.android.music.model.PageModule r8 = (com.apple.android.music.model.PageModule) r8
            r9 = 2147483647(0x7fffffff, float:NaN)
            s(r8, r2, r9, r10)
            goto L76
        L89:
            return
    }

    @Override // Z7.d
    public final void j(java.util.ArrayList r6, int r7, int r8) {
            r5 = this;
            Z6.f r5 = r5.f28243g
            boolean r0 = r5 instanceof com.apple.android.music.model.PageModule
            if (r0 == 0) goto Lc
            com.apple.android.music.model.PageModule r5 = (com.apple.android.music.model.PageModule) r5
            s(r5, r7, r8, r6)
            return
        Lc:
            boolean r0 = r5 instanceof com.apple.android.music.common.w0
            if (r0 == 0) goto L51
            com.apple.android.music.common.w0 r5 = (com.apple.android.music.common.w0) r5
            java.util.List r5 = r5.getContentIds()
            int r0 = r5.size()
            int r8 = java.lang.Math.min(r8, r0)
            int r0 = r5.size()
            if (r0 == 0) goto L51
            if (r8 > r7) goto L27
            goto L51
        L27:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            r2 = r7
        L2e:
            int r3 = r5.size()
            if (r2 >= r3) goto L4e
            int r3 = r8 - r7
            if (r1 >= r3) goto L4e
            java.lang.Object r3 = r5.get(r2)
            java.lang.String r3 = (java.lang.String) r3
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            boolean r4 = r4.contains(r3)
            if (r4 != 0) goto L49
            r0.add(r3)
        L49:
            int r1 = r1 + 1
            int r2 = r2 + 1
            goto L2e
        L4e:
            r6.addAll(r0)
        L51:
            return
    }

    @Override // Z7.d
    public final com.apple.android.music.model.CollectionItemView l(int r1) {
            r0 = this;
            Z6.f r0 = r0.f28243g
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r1)
            return r0
    }

    @Override // Z7.d
    public final int m() {
            r2 = this;
            Z6.f r2 = r2.f28243g
            int r0 = r2.getItemCount()
            boolean r1 = r2 instanceof com.apple.android.music.model.PageModule
            if (r1 == 0) goto L11
            com.apple.android.music.model.PageModule r2 = (com.apple.android.music.model.PageModule) r2
            int r2 = r2.getItemCountForPagination()
            return r2
        L11:
            return r0
    }

    @Override // Z7.d
    public final java.util.List<com.apple.android.music.model.CollectionItemView> r(int r2, int r3, java.util.List<com.apple.android.music.model.CollectionItemView> r4) {
            r1 = this;
            Z6.f r1 = r1.f28243g
            boolean r0 = r1 instanceof com.apple.android.music.model.PageModule
            if (r0 != 0) goto Lc
            boolean r0 = r1 instanceof com.apple.android.music.common.w0
            if (r0 == 0) goto Lb
            goto Lc
        Lb:
            return r4
        Lc:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L11:
            int r0 = r1.getItemCount()
            int r0 = java.lang.Math.min(r3, r0)
            if (r2 >= r0) goto L25
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r2)
            r4.add(r0)
            int r2 = r2 + 1
            goto L11
        L25:
            return r4
    }
}
