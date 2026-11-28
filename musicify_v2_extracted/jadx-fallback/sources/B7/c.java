package B7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Aa.f f927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.collection2.fragment.c f928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f931e;

    public c(Aa.f r2, com.apple.android.music.collection2.fragment.c r3, p308oi.a r4, p308oi.a r5, p308oi.a r6) {
            r1 = this;
            java.lang.String r0 = "onPlayClick"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onShuffleClick"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onActionButtonClick"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f927a = r2
            r1.f928b = r3
            r1.f929c = r4
            r1.f930d = r5
            r1.f931e = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L42
        L3:
            boolean r0 = r3 instanceof B7.c
            if (r0 != 0) goto L8
            goto L40
        L8:
            B7.c r3 = (B7.c) r3
            Aa.f r0 = r3.f927a
            Aa.f r1 = r2.f927a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L40
        L15:
            com.apple.android.music.collection2.fragment.c r0 = r2.f928b
            com.apple.android.music.collection2.fragment.c r1 = r3.f928b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L40
        L20:
            oi.a<kotlin.Unit> r0 = r2.f929c
            oi.a<kotlin.Unit> r1 = r3.f929c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L40
        L2b:
            oi.a<kotlin.Unit> r0 = r2.f930d
            oi.a<kotlin.Unit> r1 = r3.f930d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L36
            goto L40
        L36:
            oi.a<kotlin.Unit> r2 = r2.f931e
            oi.a<kotlin.Unit> r3 = r3.f931e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L42
        L40:
            r2 = 0
            return r2
        L42:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            Aa.f r0 = r2.f927a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.android.music.collection2.fragment.c r1 = r2.f928b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            oi.a<kotlin.Unit> r0 = r2.f929c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            oi.a<kotlin.Unit> r1 = r2.f930d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            oi.a<kotlin.Unit> r2 = r2.f931e
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CollectionHeaderCallbacks(onSubtitleClick="
            r0.<init>(r1)
            Aa.f r1 = r2.f927a
            r0.append(r1)
            java.lang.String r1 = ", onNotesClick="
            r0.append(r1)
            com.apple.android.music.collection2.fragment.c r1 = r2.f928b
            r0.append(r1)
            java.lang.String r1 = ", onPlayClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f929c
            r0.append(r1)
            java.lang.String r1 = ", onShuffleClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f930d
            r0.append(r1)
            java.lang.String r1 = ", onActionButtonClick="
            r0.append(r1)
            oi.a<kotlin.Unit> r2 = r2.f931e
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
