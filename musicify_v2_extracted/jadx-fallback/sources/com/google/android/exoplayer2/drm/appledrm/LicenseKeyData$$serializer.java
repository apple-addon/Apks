package com.google.android.exoplayer2.drm.appledrm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/google/android/exoplayer2/drm/appledrm/LicenseKeyData.$serializer", "Lfk/C;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class LicenseKeyData$$serializer implements fk.C<com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> {
    public static final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer r0 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer
            r0.<init>()
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.google.android.exoplayer2.drm.appledrm.LicenseKeyData"
            r3 = 15
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "assetId"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "serverUrl"
            r1.j(r0, r2)
            java.lang.String r0 = "keyUri"
            r1.j(r0, r2)
            java.lang.String r0 = "key"
            r1.j(r0, r2)
            java.lang.String r0 = "keyServerProtocol"
            r1.j(r0, r2)
            java.lang.String r0 = "keyFormatVersion"
            r1.j(r0, r2)
            java.lang.String r0 = "certificateUrl"
            r1.j(r0, r2)
            java.lang.String r0 = "isOffline"
            r1.j(r0, r2)
            java.lang.String r0 = "renewAfterInSecs"
            r1.j(r0, r2)
            java.lang.String r0 = "creationTimeInMillis"
            r1.j(r0, r2)
            java.lang.String r0 = "expiryTimeInMillis"
            r1.j(r0, r2)
            java.lang.String r0 = "sourceReleasedTimeMillis"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "previousLicenseKeyData"
            r1.j(r0, r2)
            java.lang.String r0 = "MAX_LICENSE_DURATION_TO_RENEW_MILLIS"
            r1.j(r0, r2)
            java.lang.String r0 = "usedForRendering"
            r1.j(r0, r2)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.descriptor = r1
            return
    }

    private LicenseKeyData$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r4 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer r4 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.INSTANCE
            bk.c r4 = p066ck.a.b(r4)
            r0 = 15
            bk.c[] r0 = new p044bk.c[r0]
            fk.o0 r1 = fk.o0.f58340a
            r2 = 0
            r0[r2] = r1
            r2 = 1
            r0[r2] = r1
            r2 = 2
            r0[r2] = r1
            r2 = 3
            r0[r2] = r1
            r2 = 4
            r0[r2] = r1
            r2 = 5
            r0[r2] = r1
            r2 = 6
            r0[r2] = r1
            fk.h r1 = fk.C4965h.f58317a
            r2 = 7
            r0[r2] = r1
            fk.S r2 = fk.S.f58280a
            r3 = 8
            r0[r3] = r2
            r3 = 9
            r0[r3] = r2
            r3 = 10
            r0[r3] = r2
            r3 = 11
            r0[r3] = r2
            r2 = 12
            r0[r2] = r4
            fk.J r4 = fk.J.f58272a
            r2 = 13
            r0[r2] = r4
            r4 = 14
            r0[r4] = r1
            return r0
    }

    @Override // p044bk.b
    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData deserialize(ek.c r30) {
            r29 = this;
            r0 = r30
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = r3
            r16 = r8
            r26 = r16
            r27 = r26
            r9 = r4
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
            r14 = r13
            r15 = r14
            r17 = r5
            r19 = r17
            r21 = r19
            r23 = r21
            r5 = r2
        L29:
            if (r5 == 0) goto Lbf
            int r6 = r0.v0(r1)
            switch(r6) {
                case -1: goto Lbc;
                case 0: goto Lb4;
                case 1: goto Lac;
                case 2: goto La3;
                case 3: goto L9b;
                case 4: goto L93;
                case 5: goto L8b;
                case 6: goto L83;
                case 7: goto L7b;
                case 8: goto L72;
                case 9: goto L69;
                case 10: goto L60;
                case 11: goto L57;
                case 12: goto L4a;
                case 13: goto L41;
                case 14: goto L38;
                default: goto L32;
            }
        L32:
            bk.k r0 = new bk.k
            r0.<init>(r6)
            throw r0
        L38:
            r6 = 14
            boolean r27 = r0.K(r1, r6)
            r8 = r8 | 16384(0x4000, float:2.2959E-41)
            goto L29
        L41:
            r6 = 13
            int r26 = r0.C(r1, r6)
            r8 = r8 | 8192(0x2000, float:1.148E-41)
            goto L29
        L4a:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer r6 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.INSTANCE
            r7 = 12
            java.lang.Object r4 = r0.z0(r1, r7, r6, r4)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r4 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r4
            r8 = r8 | 4096(0x1000, float:5.74E-42)
            goto L29
        L57:
            r6 = 11
            long r23 = r0.C0(r1, r6)
            r8 = r8 | 2048(0x800, float:2.87E-42)
            goto L29
        L60:
            r6 = 10
            long r21 = r0.C0(r1, r6)
            r8 = r8 | 1024(0x400, float:1.435E-42)
            goto L29
        L69:
            r6 = 9
            long r19 = r0.C0(r1, r6)
            r8 = r8 | 512(0x200, float:7.17E-43)
            goto L29
        L72:
            r6 = 8
            long r17 = r0.C0(r1, r6)
            r8 = r8 | 256(0x100, float:3.59E-43)
            goto L29
        L7b:
            r6 = 7
            boolean r16 = r0.K(r1, r6)
            r8 = r8 | 128(0x80, float:1.8E-43)
            goto L29
        L83:
            r6 = 6
            java.lang.String r15 = r0.M(r1, r6)
            r8 = r8 | 64
            goto L29
        L8b:
            r6 = 5
            java.lang.String r14 = r0.M(r1, r6)
            r8 = r8 | 32
            goto L29
        L93:
            r6 = 4
            java.lang.String r13 = r0.M(r1, r6)
            r8 = r8 | 16
            goto L29
        L9b:
            r6 = 3
            java.lang.String r12 = r0.M(r1, r6)
            r8 = r8 | 8
            goto L29
        La3:
            r6 = 2
            java.lang.String r11 = r0.M(r1, r6)
            r8 = r8 | 4
            goto L29
        Lac:
            java.lang.String r10 = r0.M(r1, r2)
            r8 = r8 | 2
            goto L29
        Lb4:
            java.lang.String r9 = r0.M(r1, r3)
            r8 = r8 | 1
            goto L29
        Lbc:
            r5 = r3
            goto L29
        Lbf:
            r0.c(r1)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r7 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData
            r28 = 0
            r25 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r21, r23, r25, r26, r27, r28)
            return r7
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.write$Self$ExoPlayerCore_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r2
            r0.serialize(r1, r2)
            return
    }

    @Override // fk.C
    public /* bridge */ /* synthetic */ p044bk.c[] typeParametersSerializers() {
            r0 = this;
            bk.c<?>[] r0 = fk.C4960c0.f58308a
            return r0
    }
}
