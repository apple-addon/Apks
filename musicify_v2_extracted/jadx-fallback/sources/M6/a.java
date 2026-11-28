package M6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M6.d f12298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f12299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.music.model.AudioCapability f12302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M6.b f12303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12304g;

    public a(M6.d r4, java.lang.String r5, long r6, long r8, com.apple.android.music.model.AudioCapability r10, M6.b r11, long r12, int r14) {
            r3 = this;
            r0 = r14 & 2
            if (r0 == 0) goto L6
            java.lang.String r5 = ""
        L6:
            r0 = r14 & 4
            r1 = 0
            if (r0 == 0) goto Ld
            r6 = r1
        Ld:
            r0 = r14 & 8
            if (r0 == 0) goto L12
            r8 = r1
        L12:
            r0 = r14 & 16
            if (r0 == 0) goto L18
            com.apple.android.music.model.AudioCapability r10 = com.apple.android.music.model.AudioCapability.Undefined
        L18:
            r0 = r14 & 32
            if (r0 == 0) goto L1e
            M6.b r11 = M6.b.ASSET
        L1e:
            r14 = r14 & 64
            if (r14 == 0) goto L23
            r12 = r1
        L23:
            java.lang.String r14 = "filePath"
            kotlin.jvm.internal.l.g(r5, r14)
            java.lang.String r14 = "audioCapability"
            kotlin.jvm.internal.l.g(r10, r14)
            java.lang.String r14 = "assetInfoType"
            kotlin.jvm.internal.l.g(r11, r14)
            r3.<init>()
            r3.f12298a = r4
            r3.f12299b = r5
            r3.f12300c = r6
            r3.f12301d = r8
            r3.f12302e = r10
            r3.f12303f = r11
            r3.f12304g = r12
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof M6.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            M6.a r8 = (M6.a) r8
            M6.d r1 = r8.f12298a
            M6.d r3 = r7.f12298a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.f12299b
            java.lang.String r3 = r8.f12299b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f12300c
            long r5 = r8.f12300c
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L2b
            return r2
        L2b:
            long r3 = r7.f12301d
            long r5 = r8.f12301d
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L34
            return r2
        L34:
            com.apple.android.music.model.AudioCapability r1 = r7.f12302e
            com.apple.android.music.model.AudioCapability r3 = r8.f12302e
            if (r1 == r3) goto L3b
            return r2
        L3b:
            M6.b r1 = r7.f12303f
            M6.b r3 = r8.f12303f
            if (r1 == r3) goto L42
            return r2
        L42:
            long r3 = r7.f12304g
            long r7 = r8.f12304g
            int r7 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r7 == 0) goto L4b
            return r2
        L4b:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            M6.d r0 = r4.f12298a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.f12299b
            int r0 = J3.C.a(r0, r1, r2)
            long r2 = r4.f12300c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f12301d
            int r0 = F9.h.b(r0, r1, r2)
            com.apple.android.music.model.AudioCapability r2 = r4.f12302e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            M6.b r0 = r4.f12303f
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            long r1 = r4.f12304g
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DownloadedAssetInfo(itemInfo="
            r0.<init>(r1)
            M6.d r1 = r3.f12298a
            r0.append(r1)
            java.lang.String r1 = ", filePath="
            r0.append(r1)
            java.lang.String r1 = r3.f12299b
            r0.append(r1)
            java.lang.String r1 = ", fileSizeInKB="
            r0.append(r1)
            long r1 = r3.f12300c
            r0.append(r1)
            java.lang.String r1 = ", containerPersistentId="
            r0.append(r1)
            long r1 = r3.f12301d
            r0.append(r1)
            java.lang.String r1 = ", audioCapability="
            r0.append(r1)
            com.apple.android.music.model.AudioCapability r1 = r3.f12302e
            r0.append(r1)
            java.lang.String r1 = ", assetInfoType="
            r0.append(r1)
            M6.b r1 = r3.f12303f
            r0.append(r1)
            java.lang.String r1 = ", expirationDate="
            r0.append(r1)
            long r1 = r3.f12304g
            java.lang.String r3 = ")"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
