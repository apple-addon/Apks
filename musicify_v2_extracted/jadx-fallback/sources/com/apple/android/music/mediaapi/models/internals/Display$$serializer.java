package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/mediaapi/models/internals/Display.$serializer", "Lfk/C;", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Display;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Display;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Display$$serializer implements fk.C<com.apple.android.music.mediaapi.models.internals.Display> {
    public static final com.apple.android.music.mediaapi.models.internals.Display$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.Display$$serializer r0 = new com.apple.android.music.mediaapi.models.internals.Display$$serializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.Display$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.mediaapi.models.internals.Display"
            r3 = 7
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "kind"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "style"
            r1.j(r0, r2)
            java.lang.String r0 = "layoutDirection"
            r1.j(r0, r2)
            java.lang.String r0 = "variants"
            r1.j(r0, r2)
            java.lang.String r0 = "decorations"
            r1.j(r0, r2)
            java.lang.String r0 = "serviceTypeData"
            r1.j(r0, r2)
            java.lang.String r0 = "templateParameters"
            r1.j(r0, r2)
            com.apple.android.music.mediaapi.models.internals.Display$$serializer.descriptor = r1
            return
    }

    private Display$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r10 = this;
            bk.c[] r10 = com.apple.android.music.mediaapi.models.internals.Display.access$get$childSerializers$cp()
            fk.o0 r0 = fk.o0.f58340a
            bk.c r1 = p066ck.a.b(r0)
            bk.c r2 = p066ck.a.b(r0)
            bk.c r0 = p066ck.a.b(r0)
            r3 = 3
            r4 = r10[r3]
            bk.c r4 = p066ck.a.b(r4)
            r5 = 4
            r10 = r10[r5]
            bk.c r10 = p066ck.a.b(r10)
            com.apple.android.music.mediaapi.models.internals.ServiceTypeData$$serializer r6 = com.apple.android.music.mediaapi.models.internals.ServiceTypeData$$serializer.INSTANCE
            bk.c r6 = p066ck.a.b(r6)
            com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer r7 = com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.INSTANCE
            bk.c r7 = p066ck.a.b(r7)
            r8 = 7
            bk.c[] r8 = new p044bk.c[r8]
            r9 = 0
            r8[r9] = r1
            r1 = 1
            r8[r1] = r2
            r1 = 2
            r8[r1] = r0
            r8[r3] = r4
            r8[r5] = r10
            r10 = 5
            r8[r10] = r6
            r10 = 6
            r8[r10] = r7
            return r8
    }

    @Override // p044bk.b
    public final com.apple.android.music.mediaapi.models.internals.Display deserialize(ek.c r15) {
            r14 = this;
            java.lang.String r14 = "decoder"
            kotlin.jvm.internal.l.g(r15, r14)
            dk.e r14 = com.apple.android.music.mediaapi.models.internals.Display$$serializer.descriptor
            ek.a r15 = r15.e(r14)
            bk.c[] r0 = com.apple.android.music.mediaapi.models.internals.Display.access$get$childSerializers$cp()
            r1 = 1
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r3
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
            r12 = r11
            r3 = r1
        L1b:
            if (r3 == 0) goto L85
            int r4 = r15.v0(r14)
            switch(r4) {
                case -1: goto L83;
                case 0: goto L77;
                case 1: goto L6b;
                case 2: goto L5e;
                case 3: goto L51;
                case 4: goto L44;
                case 5: goto L37;
                case 6: goto L2a;
                default: goto L24;
            }
        L24:
            bk.k r14 = new bk.k
            r14.<init>(r4)
            throw r14
        L2a:
            com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer r4 = com.apple.android.music.mediaapi.models.internals.TemplateParameters$$serializer.INSTANCE
            r13 = 6
            java.lang.Object r4 = r15.z0(r14, r13, r4, r12)
            r12 = r4
            com.apple.android.music.mediaapi.models.internals.TemplateParameters r12 = (com.apple.android.music.mediaapi.models.internals.TemplateParameters) r12
            r5 = r5 | 64
            goto L1b
        L37:
            com.apple.android.music.mediaapi.models.internals.ServiceTypeData$$serializer r4 = com.apple.android.music.mediaapi.models.internals.ServiceTypeData$$serializer.INSTANCE
            r13 = 5
            java.lang.Object r4 = r15.z0(r14, r13, r4, r11)
            r11 = r4
            com.apple.android.music.mediaapi.models.internals.ServiceTypeData r11 = (com.apple.android.music.mediaapi.models.internals.ServiceTypeData) r11
            r5 = r5 | 32
            goto L1b
        L44:
            r4 = 4
            r13 = r0[r4]
            java.lang.Object r4 = r15.z0(r14, r4, r13, r10)
            r10 = r4
            java.lang.String[] r10 = (java.lang.String[]) r10
            r5 = r5 | 16
            goto L1b
        L51:
            r4 = 3
            r13 = r0[r4]
            java.lang.Object r4 = r15.z0(r14, r4, r13, r9)
            r9 = r4
            java.util.Map r9 = (java.util.Map) r9
            r5 = r5 | 8
            goto L1b
        L5e:
            fk.o0 r4 = fk.o0.f58340a
            r13 = 2
            java.lang.Object r4 = r15.z0(r14, r13, r4, r8)
            r8 = r4
            java.lang.String r8 = (java.lang.String) r8
            r5 = r5 | 4
            goto L1b
        L6b:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r15.z0(r14, r1, r4, r7)
            r7 = r4
            java.lang.String r7 = (java.lang.String) r7
            r5 = r5 | 2
            goto L1b
        L77:
            fk.o0 r4 = fk.o0.f58340a
            java.lang.Object r4 = r15.z0(r14, r2, r4, r6)
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            r5 = r5 | 1
            goto L1b
        L83:
            r3 = r2
            goto L1b
        L85:
            r15.c(r14)
            com.apple.android.music.mediaapi.models.internals.Display r4 = new com.apple.android.music.mediaapi.models.internals.Display
            r13 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r4
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Display r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Display$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Display r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.Display$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.mediaapi.models.internals.Display.write$Self$SV_MediaApi_release(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Display r2 = (com.apple.android.music.mediaapi.models.internals.Display) r2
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
