package p100ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends androidx.recyclerview.widget.m.e<p121fa.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p100ea.c f57199a = null;

    static {
            ea.c r0 = new ea.c
            r0.<init>()
            p100ea.c.f57199a = r0
            return
    }

    @Override // androidx.recyclerview.widget.m.e
    public final boolean a(p121fa.a r3, p121fa.a r4) {
            r2 = this;
            fa.a r3 = (p121fa.a) r3
            fa.a r4 = (p121fa.a) r4
            java.lang.String r2 = "oldItem"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "newItem"
            kotlin.jvm.internal.l.g(r4, r2)
            boolean r2 = r3 instanceof p121fa.e
            if (r2 == 0) goto L42
            boolean r2 = r4 instanceof p121fa.e
            if (r2 == 0) goto L42
            fa.e r3 = (p121fa.e) r3
            fa.e r4 = (p121fa.e) r4
            z3.w r2 = r3.f58065b
            z3.y r2 = r2.f86992d
            java.lang.CharSequence r3 = r2.f87169a
            z3.w r4 = r4.f58065b
            z3.y r4 = r4.f86992d
            java.lang.CharSequence r0 = r4.f87169a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto Lca
            java.lang.CharSequence r3 = r2.f87170b
            java.lang.CharSequence r0 = r4.f87170b
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto Lca
            android.net.Uri r3 = r4.f87181n
            android.net.Uri r2 = r2.f87181n
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto Lca
            goto Lc8
        L42:
            boolean r2 = r3 instanceof p121fa.d
            if (r2 == 0) goto L7d
            boolean r2 = r4 instanceof p121fa.d
            if (r2 == 0) goto L7d
            fa.d r3 = (p121fa.d) r3
            fa.d r4 = (p121fa.d) r4
            com.apple.android.music.model.CollectionItemView r2 = r3.f58064b
            java.lang.String r3 = r2.getTitle()
            com.apple.android.music.model.CollectionItemView r4 = r4.f58064b
            java.lang.String r0 = r4.getTitle()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto Lca
            java.lang.String r3 = r2.getSubTitle()
            java.lang.String r0 = r4.getSubTitle()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r0)
            if (r3 == 0) goto Lca
            java.lang.String r2 = r2.getImageUrl()
            java.lang.String r3 = r4.getImageUrl()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto Lca
            goto Lc8
        L7d:
            boolean r2 = r3 instanceof p121fa.c
            int r0 = r3.f58061a
            int r1 = r4.f58061a
            if (r2 == 0) goto L8c
            boolean r2 = r4 instanceof p121fa.c
            if (r2 == 0) goto L8c
            if (r0 != r1) goto Lca
            goto Lc8
        L8c:
            boolean r2 = r3 instanceof p121fa.g
            if (r2 == 0) goto La9
            boolean r2 = r4 instanceof p121fa.g
            if (r2 == 0) goto La9
            fa.g r3 = (p121fa.g) r3
            androidx.lifecycle.H<java.lang.String> r2 = r3.f58067b
            java.lang.Object r2 = r2.getValue()
            fa.g r4 = (p121fa.g) r4
            androidx.lifecycle.H<java.lang.String> r3 = r4.f58067b
            java.lang.Object r3 = r3.getValue()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        La9:
            boolean r2 = r3 instanceof p121fa.f
            if (r2 == 0) goto Lc6
            boolean r2 = r4 instanceof p121fa.f
            if (r2 == 0) goto Lc6
            fa.f r3 = (p121fa.f) r3
            androidx.lifecycle.H<java.lang.String> r2 = r3.f58066b
            java.lang.Object r2 = r2.getValue()
            fa.f r4 = (p121fa.f) r4
            androidx.lifecycle.H<java.lang.String> r3 = r4.f58066b
            java.lang.Object r3 = r3.getValue()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            return r2
        Lc6:
            if (r0 != r1) goto Lca
        Lc8:
            r2 = 1
            return r2
        Lca:
            r2 = 0
            return r2
    }

    @Override // androidx.recyclerview.widget.m.e
    public final boolean b(p121fa.a r4, p121fa.a r5) {
            r3 = this;
            fa.a r4 = (p121fa.a) r4
            fa.a r5 = (p121fa.a) r5
            java.lang.String r3 = "oldItem"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "newItem"
            kotlin.jvm.internal.l.g(r5, r3)
            boolean r3 = r4 instanceof p121fa.e
            if (r3 == 0) goto L44
            boolean r3 = r5 instanceof p121fa.e
            if (r3 == 0) goto L44
            fa.e r4 = (p121fa.e) r4
            z3.w r3 = r4.f58065b
            z3.y r3 = r3.f86992d
            android.os.Bundle r3 = r3.f87167J
            r4 = 0
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            if (r3 == 0) goto L2c
            long r1 = r3.getLong(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r1)
            goto L2d
        L2c:
            r3 = r4
        L2d:
            fa.e r5 = (p121fa.e) r5
            z3.w r5 = r5.f58065b
            z3.y r5 = r5.f86992d
            android.os.Bundle r5 = r5.f87167J
            if (r5 == 0) goto L3f
            long r4 = r5.getLong(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
        L3f:
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            return r3
        L44:
            boolean r3 = r4 instanceof p121fa.d
            if (r3 == 0) goto L61
            boolean r3 = r5 instanceof p121fa.d
            if (r3 == 0) goto L61
            fa.d r4 = (p121fa.d) r4
            com.apple.android.music.model.CollectionItemView r3 = r4.f58064b
            java.lang.String r3 = r3.getId()
            fa.d r5 = (p121fa.d) r5
            com.apple.android.music.model.CollectionItemView r4 = r5.f58064b
            java.lang.String r4 = r4.getId()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            return r3
        L61:
            boolean r3 = r4 instanceof p121fa.c
            if (r3 == 0) goto L74
            boolean r3 = r5 instanceof p121fa.c
            if (r3 == 0) goto L74
            fa.c r4 = (p121fa.c) r4
            fa.c r5 = (p121fa.c) r5
            int r3 = r4.f58063b
            int r4 = r5.f58063b
            if (r3 != r4) goto L7c
            goto L7a
        L74:
            int r3 = r4.f58061a
            int r4 = r5.f58061a
            if (r3 != r4) goto L7c
        L7a:
            r3 = 1
            return r3
        L7c:
            r3 = 0
            return r3
    }
}
