package com.apple.android.music.playback.player.kotlinlease.lease;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/apple/android/music/playback/player/kotlinlease/lease/Sinf.$serializer", "Lfk/C;", "Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/playback/player/kotlinlease/lease/Sinf;", "", "Lbk/c;", "childSerializers", "()[Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p020ai.InterfaceC2824d
public /* synthetic */ class Sinf$$serializer implements fk.C<com.apple.android.music.playback.player.kotlinlease.lease.Sinf> {
    public static final com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer r0 = new com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer
            r0.<init>()
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer.INSTANCE = r0
            fk.b0 r1 = new fk.b0
            java.lang.String r2 = "com.apple.android.music.playback.player.kotlinlease.lease.Sinf"
            r3 = 3
            r1.<init>(r2, r0, r3)
            java.lang.String r0 = "id"
            r2 = 1
            r1.j(r0, r2)
            java.lang.String r0 = "sinf"
            r2 = 0
            r1.j(r0, r2)
            java.lang.String r0 = "sinf2"
            r1.j(r0, r2)
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer.descriptor = r1
            return
    }

    private Sinf$$serializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // fk.C
    public final p044bk.c<?>[] childSerializers() {
            r2 = this;
            fk.J r2 = fk.J.f58272a
            bk.c r2 = p066ck.a.b(r2)
            r0 = 3
            bk.c[] r0 = new p044bk.c[r0]
            r1 = 0
            r0[r1] = r2
            fk.j r2 = fk.C4967j.f58324c
            r1 = 1
            r0[r1] = r2
            r1 = 2
            r0[r1] = r2
            return r0
    }

    @Override // p044bk.b
    public final com.apple.android.music.playback.player.kotlinlease.lease.Sinf deserialize(ek.c r10) {
            r9 = this;
            java.lang.String r9 = "decoder"
            kotlin.jvm.internal.l.g(r10, r9)
            dk.e r9 = com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer.descriptor
            ek.a r10 = r10.e(r9)
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r1
            r5 = r2
            r6 = r5
            r7 = r6
            r2 = r0
        L13:
            if (r2 == 0) goto L4f
            int r3 = r10.v0(r9)
            r8 = -1
            if (r3 == r8) goto L4d
            if (r3 == 0) goto L41
            if (r3 == r0) goto L35
            r8 = 2
            if (r3 != r8) goto L2f
            fk.j r3 = fk.C4967j.f58324c
            java.lang.Object r3 = r10.i0(r9, r8, r3, r7)
            r7 = r3
            byte[] r7 = (byte[]) r7
            r4 = r4 | 4
            goto L13
        L2f:
            bk.k r9 = new bk.k
            r9.<init>(r3)
            throw r9
        L35:
            fk.j r3 = fk.C4967j.f58324c
            java.lang.Object r3 = r10.i0(r9, r0, r3, r6)
            r6 = r3
            byte[] r6 = (byte[]) r6
            r4 = r4 | 2
            goto L13
        L41:
            fk.J r3 = fk.J.f58272a
            java.lang.Object r3 = r10.z0(r9, r1, r3, r5)
            r5 = r3
            java.lang.Integer r5 = (java.lang.Integer) r5
            r4 = r4 | 1
            goto L13
        L4d:
            r2 = r1
            goto L13
        L4f:
            r10.c(r9)
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf r3 = new com.apple.android.music.playback.player.kotlinlease.lease.Sinf
            r8 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer.descriptor
            return r0
    }

    public final void serialize(ek.d r1, com.apple.android.music.playback.player.kotlinlease.lease.Sinf r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            dk.e r0 = com.apple.android.music.playback.player.kotlinlease.lease.Sinf$$serializer.descriptor
            ek.b r1 = r1.mo562e(r0)
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf.write$Self$SV_MediaPlayback_fuseRelease(r2, r1, r0)
            r1.c(r0)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.playback.player.kotlinlease.lease.Sinf r2 = (com.apple.android.music.playback.player.kotlinlease.lease.Sinf) r2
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
