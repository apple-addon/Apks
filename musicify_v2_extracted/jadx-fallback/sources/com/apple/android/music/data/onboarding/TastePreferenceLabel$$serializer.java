package com.apple.android.music.data.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/data/onboarding/TastePreferenceLabel.$serializer", "Lfk/C;", "Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/data/onboarding/TastePreferenceLabel;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class TastePreferenceLabel$$serializer implements fk.C<com.apple.android.music.data.onboarding.TastePreferenceLabel> {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer r0 = new com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer
            r0.<init>()
            com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.INSTANCE = r0
            r1 = 8
            com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.$stable = r1
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.data.onboarding.TastePreferenceLabel"
            r3 = 7
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "id"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "name"
            r1.j(r0, r2)
            java.lang.String r0 = "score"
            r1.j(r0, r2)
            java.lang.String r0 = "userPreference"
            r1.j(r0, r2)
            java.lang.String r0 = "x"
            r1.j(r0, r2)
            java.lang.String r0 = "y"
            r1.j(r0, r2)
            java.lang.String r0 = "imageUri"
            r1.j(r0, r2)
            com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.descriptor = r1
            return
    }

    private TastePreferenceLabel$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r4 = this;
            fk.o0 r4 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r4)
            bk.c r4 = p066ck.a.b(r4)
            r1 = 7
            bk.c[] r1 = new p044bk.c[r1]
            fk.J r2 = fk.J.f58272a
            r3 = 0
            r1[r3] = r2
            r3 = 1
            r1[r3] = r0
            r0 = 2
            r1[r0] = r2
            r0 = 3
            r1[r0] = r2
            fk.t r0 = fk.C4976t.f58353a
            r2 = 4
            r1[r2] = r0
            r2 = 5
            r1[r2] = r0
            r0 = 6
            r1[r0] = r4
            return r1
    }

    @Override // p044bk.b
    public final com.apple.android.music.data.onboarding.TastePreferenceLabel deserialize(ek.c r20) {
            r19 = this;
            r0 = r20
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            dk.e r1 = com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.descriptor
            ek.a r0 = r0.e(r1)
            r2 = 1
            r3 = 0
            r4 = 0
            r5 = 0
            r8 = r3
            r9 = r8
            r11 = r9
            r12 = r11
            r10 = r4
            r13 = r5
            r15 = r13
            r5 = r2
        L1a:
            if (r5 == 0) goto L6a
            int r6 = r0.v0(r1)
            switch(r6) {
                case -1: goto L68;
                case 0: goto L61;
                case 1: goto L55;
                case 2: goto L4d;
                case 3: goto L45;
                case 4: goto L3d;
                case 5: goto L35;
                case 6: goto L29;
                default: goto L23;
            }
        L23:
            bk.k r0 = new bk.k
            r0.<init>(r6)
            throw r0
        L29:
            fk.o0 r6 = fk.o0.f58340a
            r7 = 6
            java.lang.Object r4 = r0.z0(r1, r7, r6, r4)
            java.lang.String r4 = (java.lang.String) r4
            r8 = r8 | 64
            goto L1a
        L35:
            r6 = 5
            double r15 = r0.Q(r1, r6)
            r8 = r8 | 32
            goto L1a
        L3d:
            r6 = 4
            double r13 = r0.Q(r1, r6)
            r8 = r8 | 16
            goto L1a
        L45:
            r6 = 3
            int r12 = r0.C(r1, r6)
            r8 = r8 | 8
            goto L1a
        L4d:
            r6 = 2
            int r11 = r0.C(r1, r6)
            r8 = r8 | 4
            goto L1a
        L55:
            fk.o0 r6 = fk.o0.f58340a
            java.lang.Object r6 = r0.z0(r1, r2, r6, r10)
            r10 = r6
            java.lang.String r10 = (java.lang.String) r10
            r8 = r8 | 2
            goto L1a
        L61:
            int r9 = r0.C(r1, r3)
            r8 = r8 | 1
            goto L1a
        L68:
            r5 = r3
            goto L1a
        L6a:
            r0.c(r1)
            com.apple.android.music.data.onboarding.TastePreferenceLabel r7 = new com.apple.android.music.data.onboarding.TastePreferenceLabel
            r18 = 0
            r17 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13, r15, r17, r18)
            return r7
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.data.onboarding.TastePreferenceLabel r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.data.onboarding.TastePreferenceLabel r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.data.onboarding.TastePreferenceLabel$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.data.onboarding.TastePreferenceLabel.write$Self$app_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.data.onboarding.TastePreferenceLabel r2 = (com.apple.android.music.data.onboarding.TastePreferenceLabel) r2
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
