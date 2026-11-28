package p882ta;

import com.apple.android.music.playback.foothill.FootHillContextProviderImpl;
import com.apple.android.music.renderer.javanative.SVDecryptor;
import com.apple.android.music.renderer.javanative.SVDecryptorFactory;
import com.google.android.exoplayer2.appleextersion.DecryptorProxy;
import java.nio.ByteBuffer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: renamed from: ta.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23307c implements DecryptorProxy {

    /* JADX INFO: renamed from: a */
    public final int f77917a;

    /* JADX INFO: renamed from: b */
    public final int f77918b;

    /* JADX INFO: renamed from: c */
    public SVDecryptor.SVDecryptorPtr f77919c;

    /* JADX INFO: renamed from: d */
    public final IntPointer f77920d;

    public C23307c(int i10, byte[] bArr, byte[] bArr2, boolean z10, int i11) {
        this.f77918b = i10;
        this.f77919c = SVDecryptorFactory.create(i10, bArr != null ? bArr : null, bArr != null ? bArr.length : 0, bArr2 != null ? bArr2 : null, bArr2 != null ? bArr2.length : 0, i11, true, z10, new FootHillContextProviderImpl().contextIdentitifer());
        IntPointer intPointer = new IntPointer(1L);
        this.f77920d = intPointer;
        intPointer.put(0);
        this.f77917a = i11;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int decryptSample(ByteBuffer byteBuffer) {
        if (this.f77919c == null || byteBuffer.position() <= 0) {
            return -1;
        }
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        SVDecryptor.SVDecryptorNative sVDecryptorNative = this.f77919c.get();
        IntPointer intPointer = this.f77920d;
        sVDecryptorNative.decryptSample(byteBuffer, iPosition, intPointer);
        int i10 = intPointer.get();
        if (i10 > iPosition || i10 <= 0) {
            byteBuffer.position(iPosition);
        } else {
            byteBuffer.position(i10);
        }
        intPointer.put(0);
        return 0;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int protectionType() {
        return this.f77918b;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final void release() {
        SVDecryptor.SVDecryptorPtr sVDecryptorPtr = this.f77919c;
        if (sVDecryptorPtr != null) {
            sVDecryptorPtr.deallocate();
            this.f77919c = null;
        }
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int trackType() {
        return this.f77917a;
    }
}
