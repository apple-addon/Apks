package p399ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements com.google.android.exoplayer2.appleextersion.DecryptorProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.renderer.javanative.SVDecryptor.SVDecryptorPtr f76174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final org.bytedeco.javacpp.IntPointer f76175d;

    public c(int r11, byte[] r12, byte[] r13, boolean r14, int r15) {
            r10 = this;
            r10.<init>()
            r10.f76173b = r11
            r3 = 0
            if (r12 == 0) goto La
            r4 = r12
            goto Lb
        La:
            r4 = r3
        Lb:
            r9 = 0
            if (r12 == 0) goto L10
            int r0 = r12.length
            goto L11
        L10:
            r0 = r9
        L11:
            if (r13 == 0) goto L14
            r3 = r13
        L14:
            if (r13 == 0) goto L18
            int r1 = r13.length
            goto L19
        L18:
            r1 = r9
        L19:
            com.apple.android.music.playback.foothill.FootHillContextProviderImpl r5 = new com.apple.android.music.playback.foothill.FootHillContextProviderImpl
            r5.<init>()
            int r8 = r5.contextIdentitifer()
            r6 = 1
            r2 = r4
            r4 = r1
            r1 = r2
            r7 = r14
            r5 = r15
            r2 = r0
            r0 = r11
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorPtr r0 = com.apple.android.music.renderer.javanative.SVDecryptorFactory.create(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r10.f76174c = r0
            org.bytedeco.javacpp.IntPointer r0 = new org.bytedeco.javacpp.IntPointer
            r1 = 1
            r0.<init>(r1)
            r10.f76175d = r0
            r0.put(r9)
            r10.f76172a = r5
            return
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int decryptSample(java.nio.ByteBuffer r4) {
            r3 = this;
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorPtr r0 = r3.f76174c
            if (r0 == 0) goto L30
            int r0 = r4.position()
            if (r0 <= 0) goto L30
            int r0 = r4.position()
            r1 = 0
            r4.position(r1)
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorPtr r2 = r3.f76174c
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorNative r2 = r2.get()
            org.bytedeco.javacpp.IntPointer r3 = r3.f76175d
            r2.decryptSample(r4, r0, r3)
            int r2 = r3.get()
            if (r2 > r0) goto L29
            if (r2 <= 0) goto L29
            r4.position(r2)
            goto L2c
        L29:
            r4.position(r0)
        L2c:
            r3.put(r1)
            return r1
        L30:
            r3 = -1
            return r3
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int protectionType() {
            r0 = this;
            int r0 = r0.f76173b
            return r0
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final void release() {
            r1 = this;
            com.apple.android.music.renderer.javanative.SVDecryptor$SVDecryptorPtr r0 = r1.f76174c
            if (r0 == 0) goto La
            r0.deallocate()
            r0 = 0
            r1.f76174c = r0
        La:
            return
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int trackType() {
            r0 = this;
            int r0 = r0.f76172a
            return r0
    }
}
