package p119f8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends androidx.recyclerview.widget.m.e<java.util.List<com.apple.android.music.model.CollectionItemView>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p119f8.d f58007a = null;

    static {
            f8.d r0 = new f8.d
            r0.<init>()
            p119f8.d.f58007a = r0
            return
    }

    @Override // androidx.recyclerview.widget.m.e
    public final boolean a(java.util.List<com.apple.android.music.model.CollectionItemView> r5, java.util.List<com.apple.android.music.model.CollectionItemView> r6) {
            r4 = this;
            java.util.List r5 = (java.util.List) r5
            java.util.List r6 = (java.util.List) r6
            r4 = 0
            if (r5 != 0) goto La
            if (r6 != 0) goto La
            goto L3b
        La:
            r0 = 1
            if (r5 != 0) goto Lf
            r1 = r0
            goto L10
        Lf:
            r1 = r4
        L10:
            if (r6 != 0) goto L14
            r2 = r0
            goto L15
        L14:
            r2 = r4
        L15:
            r1 = r1 ^ r2
            if (r1 == 0) goto L19
            return r0
        L19:
            r0 = r4
        L1a:
            int r1 = r5.size()
            if (r0 >= r1) goto L3b
            f8.c r1 = p119f8.c.f58006a
            java.lang.Object r2 = r5.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            java.lang.Object r3 = r6.get(r0)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r1.getClass()
            boolean r1 = p119f8.c.d(r2, r3)
            if (r1 != 0) goto L38
            goto L3b
        L38:
            int r0 = r0 + 1
            goto L1a
        L3b:
            return r4
    }

    @Override // androidx.recyclerview.widget.m.e
    public final boolean b(java.util.List<com.apple.android.music.model.CollectionItemView> r5, java.util.List<com.apple.android.music.model.CollectionItemView> r6) {
            r4 = this;
            java.util.List r5 = (java.util.List) r5
            java.util.List r6 = (java.util.List) r6
            r4 = 0
            if (r5 != 0) goto La
            if (r6 != 0) goto La
            goto L3c
        La:
            if (r5 == 0) goto L3c
            if (r6 != 0) goto Lf
            goto L3c
        Lf:
            int r0 = r5.size()
            int r1 = r6.size()
            if (r0 == r1) goto L1a
            goto L3c
        L1a:
            r0 = r4
        L1b:
            int r1 = r5.size()
            if (r0 >= r1) goto L3c
            f8.c r1 = p119f8.c.f58006a
            java.lang.Object r2 = r5.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            java.lang.Object r3 = r6.get(r0)
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r1.getClass()
            boolean r1 = p119f8.c.e(r2, r3)
            if (r1 != 0) goto L39
            goto L3c
        L39:
            int r0 = r0 + 1
            goto L1b
        L3c:
            return r4
    }
}
