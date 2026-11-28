package p476xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.storeapi.modelprivate.Request f83729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.storeapi.modelprivate.Response f83730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p400tb.g f83732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.commerce.fragments.J f83733e;

    public a(com.apple.android.music.storeapi.modelprivate.Request r2, com.apple.android.music.storeapi.modelprivate.Response r3, int r4, p400tb.g r5, com.apple.android.music.commerce.fragments.J r6) {
            r1 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f83729a = r2
            r1.f83730b = r3
            r1.f83731c = r4
            r1.f83732d = r5
            r1.f83733e = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3e
        L3:
            boolean r0 = r3 instanceof p476xb.a
            if (r0 != 0) goto L8
            goto L3c
        L8:
            xb.a r3 = (p476xb.a) r3
            com.apple.android.music.storeapi.modelprivate.Request r0 = r3.f83729a
            com.apple.android.music.storeapi.modelprivate.Request r1 = r2.f83729a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L3c
        L15:
            com.apple.android.music.storeapi.modelprivate.Response r0 = r2.f83730b
            com.apple.android.music.storeapi.modelprivate.Response r1 = r3.f83730b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L3c
        L20:
            int r0 = r2.f83731c
            int r1 = r3.f83731c
            if (r0 == r1) goto L27
            goto L3c
        L27:
            tb.g r0 = r2.f83732d
            tb.g r1 = r3.f83732d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L32
            goto L3c
        L32:
            com.apple.android.music.commerce.fragments.J r2 = r2.f83733e
            com.apple.android.music.commerce.fragments.J r3 = r3.f83733e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3e
        L3c:
            r2 = 0
            return r2
        L3e:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            com.apple.android.music.storeapi.modelprivate.Request r0 = r4.f83729a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            com.apple.android.music.storeapi.modelprivate.Response r2 = r4.f83730b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r4.f83731c
            int r0 = I.W.a(r0, r2, r1)
            r2 = 0
            tb.g r3 = r4.f83732d
            if (r3 != 0) goto L1e
            r3 = r2
            goto L22
        L1e:
            int r3 = r3.hashCode()
        L22:
            int r0 = r0 + r3
            int r0 = r0 * r1
            com.apple.android.music.commerce.fragments.J r4 = r4.f83733e
            if (r4 != 0) goto L29
            goto L2d
        L29:
            int r2 = r4.hashCode()
        L2d:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OperationContext(request="
            r0.<init>(r1)
            com.apple.android.music.storeapi.modelprivate.Request r1 = r2.f83729a
            r0.append(r1)
            java.lang.String r1 = ", response="
            r0.append(r1)
            com.apple.android.music.storeapi.modelprivate.Response r1 = r2.f83730b
            r0.append(r1)
            java.lang.String r1 = ", reTryCount="
            r0.append(r1)
            int r1 = r2.f83731c
            r0.append(r1)
            java.lang.String r1 = ", failReAuthException="
            r0.append(r1)
            tb.g r1 = r2.f83732d
            r0.append(r1)
            java.lang.String r1 = ", actionListener="
            r0.append(r1)
            com.apple.android.music.commerce.fragments.J r2 = r2.f83733e
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
