package p399ta;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p399ta.c f76171b;

    public b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f76170a = r1
            return
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final void createDecryptoProxy(com.google.android.exoplayer2.appleextersion.AppCryptoInfo r9) {
            r8 = this;
            int r1 = r9.protectionType
            int r7 = r8.f76170a
            r3 = 3
            if (r1 != r3) goto L14
            byte[] r4 = r9.data1
            byte[] r5 = r9.data2
            ta.c r2 = new ta.c
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f76171b = r2
            return
        L14:
            r5 = 0
            r3 = 2
            if (r1 != r3) goto L23
            ta.c r2 = new ta.c
            byte[] r4 = r9.data1
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f76171b = r2
            return
        L23:
            r3 = 6
            if (r1 != r3) goto L31
            ta.c r2 = new ta.c
            byte[] r4 = r9.data1
            r6 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f76171b = r2
            return
        L31:
            r0 = 5
            if (r1 == r0) goto L39
            r0 = 7
            if (r1 != r0) goto L38
            goto L39
        L38:
            return
        L39:
            byte[] r2 = r9.data1
            ta.c r0 = new ta.c
            boolean r4 = r9.persistentKey
            r3 = 0
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r8.f76171b = r0
            return
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final int decryptSample(java.nio.ByteBuffer r2) {
            r1 = this;
            ta.c r0 = r1.f76171b
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)
            ta.c r1 = r1.f76171b
            int r1 = r1.decryptSample(r2)
            return r1
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final void destroyDecryptoProxy() {
            r1 = this;
            ta.c r0 = r1.f76171b
            if (r0 == 0) goto La
            r0.release()
            r0 = 0
            r1.f76171b = r0
        La:
            return
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final boolean isDecryptoProxyValid() {
            r0 = this;
            ta.c r0 = r0.f76171b
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }
}
