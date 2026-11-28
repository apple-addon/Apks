package p453w7;

/* JADX INFO: renamed from: w7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6569f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f80478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f80479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.viewmodel.o f80480c;

    public C6569f() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C6569f(java.lang.String r1, java.lang.String r2, com.apple.android.music.collection.mediaapi.viewmodel.o r3) {
            r0 = this;
            r0.<init>()
            r0.f80478a = r1
            r0.f80479b = r2
            r0.f80480c = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof p453w7.C6569f
            if (r0 != 0) goto L8
            goto L2a
        L8:
            w7.f r3 = (p453w7.C6569f) r3
            java.lang.String r0 = r3.f80478a
            java.lang.String r1 = r2.f80478a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            java.lang.String r0 = r2.f80479b
            java.lang.String r1 = r3.f80479b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            com.apple.android.music.collection.mediaapi.viewmodel.o r2 = r2.f80480c
            com.apple.android.music.collection.mediaapi.viewmodel.o r3 = r3.f80480c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f80478a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f80479b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            com.apple.android.music.collection.mediaapi.viewmodel.o r3 = r3.f80480c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            int r1 = r1 * 31
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IdeasUIData(title="
            r0.<init>(r1)
            java.lang.String r1 = r2.f80478a
            r0.append(r1)
            java.lang.String r1 = ", queryText="
            r0.append(r1)
            java.lang.String r1 = r2.f80479b
            r0.append(r1)
            java.lang.String r1 = ", onClick="
            r0.append(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.o r2 = r2.f80480c
            r0.append(r2)
            java.lang.String r2 = ", id=null)"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
