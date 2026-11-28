package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.apple.android.music.common.C3466g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.content.Context f58050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.common.w0 f58051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.common.w0 f58052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.common.w0 f58053g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.common.w0 f58054h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p120f9.b f58055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f58056k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f58057x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.common.w0 f58058y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.common.w0 {
        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int r1) {
                r0 = this;
                r0 = 52
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends com.apple.android.music.common.w0 {
        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int r1) {
                r0 = this;
                r0 = 100
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.common.w0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p120f9.g f58059c;

        @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
        public final int f(int r1) {
                r0 = this;
                r0 = 101(0x65, float:1.42E-43)
                return r0
        }

        @Override // com.apple.android.music.common.w0
        public final void k(int r1, com.apple.android.music.model.CollectionItemView r2) {
                r0 = this;
                f9.g r0 = r0.f58059c
                if (r0 == 0) goto L14
                if (r2 == 0) goto L14
                boolean r1 = r0.f58056k
                if (r1 != 0) goto L14
                r1 = 1
                r2.setInLibrary(r1)
                com.apple.android.music.common.w0 r0 = r0.f58058y
                r0.f42690a = r2
                r0.f42691b = r1
            L14:
                return
        }

        @Override // com.apple.android.music.common.w0, Z6.f
        public final void removeItemAt(int r2) {
                r1 = this;
                f9.g r1 = r1.f58059c
                if (r1 == 0) goto L1a
                com.apple.android.music.common.w0 r2 = r1.f58058y
                boolean r2 = r2.isEnabled()
                if (r2 == 0) goto L1a
                com.apple.android.music.common.w0 r2 = r1.f58058y
                r0 = 0
                com.apple.android.music.model.CollectionItemView r2 = r2.getItemAtIndex(r0)
                r2.setInLibrary(r0)
                com.apple.android.music.common.w0 r1 = r1.f58058y
                r1.f42691b = r0
            L1a:
                return
        }
    }

    public g(android.content.Context r7, com.apple.android.medialibrary.results.l r8, p120f9.a r9, com.apple.android.music.common.w0 r10) {
            r6 = this;
            r5 = 2132019297(0x7f140861, float:1.9676925E38)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public g(android.content.Context r6, com.apple.android.medialibrary.results.l r7, p120f9.a r8, com.apple.android.music.common.w0 r9, int r10) {
            r5 = this;
            r0 = 0
            r1 = 1
            r5.<init>()
            r5.f58050d = r6
            r5.t(r8)
            r8 = 2132019502(0x7f14092e, float:1.967734E38)
            java.lang.String r8 = r6.getString(r8)
            boolean r2 = r5.f58057x
            if (r2 == 0) goto L1c
            r8 = 2132019188(0x7f1407f4, float:1.9676704E38)
            java.lang.String r8 = r6.getString(r8)
        L1c:
            com.apple.android.music.common.J r2 = new com.apple.android.music.common.J
            com.apple.android.music.model.CommonHeaderCollectionItem r3 = new com.apple.android.music.model.CommonHeaderCollectionItem
            r3.<init>(r8)
            r2.<init>(r3, r1)
            r5.f58051e = r2
            f9.g$a r8 = new f9.g$a
            f9.h r2 = new f9.h
            r2.<init>(r5)
            r8.<init>(r2, r0)
            r5.f58052f = r8
            if (r9 != 0) goto L47
            f9.g$c r8 = new f9.g$c
            com.apple.android.music.model.BaseCollectionItemView r9 = new com.apple.android.music.model.BaseCollectionItemView
            r9.<init>()
            r8.<init>(r9, r1)
            r8.f58059c = r5
            r5.f58058y = r8
            r8.f42691b = r0
            goto L49
        L47:
            r5.f58058y = r9
        L49:
            com.apple.android.music.common.w0 r8 = r5.f58054h
            if (r8 != 0) goto L5d
            f9.g$b r8 = new f9.g$b
            com.apple.android.music.model.CommonHeaderCollectionItem r9 = new com.apple.android.music.model.CommonHeaderCollectionItem
            java.lang.String r10 = r6.getString(r10)
            r9.<init>(r10)
            r8.<init>(r9, r1)
            r5.f58054h = r8
        L5d:
            f9.b r8 = new f9.b
            r9 = 0
            r8.<init>(r6, r7, r9, r0)
            r5.f58055j = r8
            com.apple.android.music.common.w0 r6 = r5.f58054h
            boolean r7 = r8.isEnabled()
            r6.f42691b = r7
            java.util.ArrayList r6 = new java.util.ArrayList
            com.apple.android.music.common.w0 r7 = r5.f58051e
            com.apple.android.music.common.w0 r8 = r5.f58052f
            com.apple.android.music.common.w0 r9 = r5.f58058y
            com.apple.android.music.common.w0 r10 = r5.f58053g
            com.apple.android.music.common.w0 r2 = r5.f58054h
            f9.b r3 = r5.f58055j
            r4 = 6
            com.apple.android.music.common.w0[] r4 = new com.apple.android.music.common.w0[r4]
            r4[r0] = r7
            r4[r1] = r8
            r7 = 2
            r4[r7] = r9
            r7 = 3
            r4[r7] = r10
            r7 = 4
            r4[r7] = r2
            r7 = 5
            r4[r7] = r3
            java.util.List r7 = java.util.Arrays.asList(r4)
            r6.<init>(r7)
            r5.f41620c = r6
            return
    }

    @Override // com.apple.android.music.common.C3466g, com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView, Z6.f
    public final com.apple.android.music.model.CollectionItemView clone() {
            r8 = this;
            com.apple.android.music.model.CollectionItemView r0 = super.clone()
            boolean r1 = r0 instanceof p120f9.g
            if (r1 == 0) goto L5d
            r1 = r0
            f9.g r1 = (p120f9.g) r1
            com.apple.android.music.common.w0 r2 = r8.f58051e
            int r2 = r8.o(r2)
            com.apple.android.music.common.w0 r3 = r8.f58052f
            int r3 = r8.o(r3)
            com.apple.android.music.common.w0 r4 = r8.f58058y
            int r4 = r8.o(r4)
            com.apple.android.music.common.w0 r5 = r8.f58053g
            int r5 = r8.o(r5)
            com.apple.android.music.common.w0 r6 = r8.f58054h
            int r6 = r8.o(r6)
            f9.b r7 = r8.f58055j
            int r8 = r8.o(r7)
            com.apple.android.music.common.w0 r2 = r1.n(r2)
            r1.f58051e = r2
            com.apple.android.music.common.w0 r2 = r1.n(r3)
            r1.f58052f = r2
            com.apple.android.music.common.w0 r2 = r1.n(r4)
            r1.f58058y = r2
            boolean r3 = r2 instanceof f9.g.c
            if (r3 == 0) goto L49
            f9.g$c r2 = (f9.g.c) r2
            r2.f58059c = r1
        L49:
            com.apple.android.music.common.w0 r2 = r1.n(r5)
            r1.f58053g = r2
            com.apple.android.music.common.w0 r2 = r1.n(r6)
            r1.f58054h = r2
            com.apple.android.music.common.w0 r8 = r1.n(r8)
            f9.b r8 = (p120f9.b) r8
            r1.f58055j = r8
        L5d:
            return r0
    }

    @Override // com.apple.android.music.common.C3466g, com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone */
    public final /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    public final int r() {
            r2 = this;
            com.apple.android.music.common.w0 r0 = r2.f58051e
            int r0 = r0.getItemCount()
            com.apple.android.music.common.w0 r1 = r2.f58053g
            int r1 = r1.getItemCount()
            int r1 = r1 + r0
            com.apple.android.music.common.w0 r0 = r2.f58054h
            int r0 = r0.getItemCount()
            int r0 = r0 + r1
            com.apple.android.music.common.w0 r2 = r2.f58058y
            int r2 = r2.getItemCount()
            int r2 = r2 + r0
            return r2
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
            r2 = this;
            f9.b r0 = r2.f58055j
            if (r0 == 0) goto L10
            r0.release()
            f9.b r0 = r2.f58055j
            r1 = 0
            r0.f42691b = r1
            com.apple.android.music.common.w0 r2 = r2.f58054h
            r2.f42691b = r1
        L10:
            return
    }

    @Override // com.apple.android.music.common.w0, p120f9.i
    public final void removeItem(int r1) {
            r0 = this;
            r0.removeItemAt(r1)
            return
    }

    public final void t(p120f9.a r9) {
            r8 = this;
            if (r9 != 0) goto L7
            com.apple.android.music.common.w0 r9 = new com.apple.android.music.common.w0
            r9.<init>()
        L7:
            r8.f58053g = r9
            java.util.ArrayList r9 = new java.util.ArrayList
            com.apple.android.music.common.w0 r0 = r8.f58051e
            com.apple.android.music.common.w0 r1 = r8.f58052f
            com.apple.android.music.common.w0 r2 = r8.f58058y
            com.apple.android.music.common.w0 r3 = r8.f58053g
            com.apple.android.music.common.w0 r4 = r8.f58054h
            f9.b r5 = r8.f58055j
            r6 = 6
            com.apple.android.music.common.w0[] r6 = new com.apple.android.music.common.w0[r6]
            r7 = 0
            r6[r7] = r0
            r0 = 1
            r6[r0] = r1
            r0 = 2
            r6[r0] = r2
            r0 = 3
            r6[r0] = r3
            r0 = 4
            r6[r0] = r4
            r0 = 5
            r6[r0] = r5
            java.util.List r0 = java.util.Arrays.asList(r6)
            r9.<init>(r0)
            r8.f41620c = r9
            return
    }

    public final void v(boolean r5) {
            r4 = this;
            r4.f58056k = r5
            f9.b r0 = r4.f58055j
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L10
            int r3 = r0.getItemCount()
            if (r3 <= 0) goto L10
            r3 = r1
            goto L11
        L10:
            r3 = r2
        L11:
            r0.f42691b = r3
            com.apple.android.music.common.w0 r0 = r4.f58054h
            f9.b r3 = r4.f58055j
            boolean r3 = r3.isEnabled()
            r0.f42691b = r3
            com.apple.android.music.common.w0 r0 = r4.f58058y
            if (r0 == 0) goto L39
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r2)
            if (r0 == 0) goto L39
            com.apple.android.music.common.w0 r4 = r4.f58058y
            if (r5 != 0) goto L36
            com.apple.android.music.model.CollectionItemView r5 = r4.getItemAtIndex(r2)
            boolean r5 = r5.isInLibrary()
            if (r5 == 0) goto L36
            goto L37
        L36:
            r1 = r2
        L37:
            r4.f42691b = r1
        L39:
            return
    }
}
