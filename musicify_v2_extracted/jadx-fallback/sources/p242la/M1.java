package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.internals.Relationship f63644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f63645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rb.A f63646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p242la.S f63647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ta.V f63648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final R4.i f63649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G5.f f63650g;

    public M1(com.apple.android.music.mediaapi.models.internals.Relationship r1, java.lang.String r2, Rb.A r3, p242la.S r4, Ta.V r5, R4.i r6, G5.f r7) {
            r0 = this;
            r0.<init>()
            r0.f63644a = r1
            r0.f63645b = r2
            r0.f63646c = r3
            r0.f63647d = r4
            r0.f63648e = r5
            r0.f63649f = r6
            r0.f63650g = r7
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L58
        L3:
            boolean r0 = r3 instanceof p242la.M1
            if (r0 != 0) goto L8
            goto L56
        L8:
            la.M1 r3 = (p242la.M1) r3
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = r3.f63644a
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r2.f63644a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L56
        L15:
            java.lang.String r0 = r2.f63645b
            java.lang.String r1 = r3.f63645b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L56
        L20:
            Rb.A r0 = r2.f63646c
            Rb.A r1 = r3.f63646c
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2b
            goto L56
        L2b:
            la.S r0 = r2.f63647d
            la.S r1 = r3.f63647d
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L36
            goto L56
        L36:
            Ta.V r0 = r2.f63648e
            Ta.V r1 = r3.f63648e
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L41
            goto L56
        L41:
            R4.i r0 = r2.f63649f
            R4.i r1 = r3.f63649f
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4c
            goto L56
        L4c:
            G5.f r2 = r2.f63650g
            G5.f r3 = r3.f63650g
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L58
        L56:
            r2 = 0
            return r2
        L58:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r3.f63644a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f63645b
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r0 = r2.hashCode()
        L16:
            int r1 = r1 + r0
            int r1 = r1 * 31
            Rb.A r0 = r3.f63646c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            la.S r1 = r3.f63647d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            Ta.V r0 = r3.f63648e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            R4.i r1 = r3.f63649f
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            G5.f r3 = r3.f63650g
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SpotlightCallbacks(latestReleaseRelationship="
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = r2.f63644a
            r0.append(r1)
            java.lang.String r1 = ", caption="
            r0.append(r1)
            java.lang.String r1 = r2.f63645b
            r0.append(r1)
            java.lang.String r1 = ", shelfDisplay="
            r0.append(r1)
            Rb.A r1 = r2.f63646c
            r0.append(r1)
            java.lang.String r1 = ", onSpotlightClicked="
            r0.append(r1)
            la.S r1 = r2.f63647d
            r0.append(r1)
            java.lang.String r1 = ", onSpotlightLongClicked="
            r0.append(r1)
            Ta.V r1 = r2.f63648e
            r0.append(r1)
            java.lang.String r1 = ", onSpotlightActionButtonClicked="
            r0.append(r1)
            R4.i r1 = r2.f63649f
            r0.append(r1)
            java.lang.String r1 = ", onProgressClick="
            r0.append(r1)
            G5.f r2 = r2.f63650g
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
