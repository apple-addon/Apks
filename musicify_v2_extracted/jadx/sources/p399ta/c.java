package p399ta;

import com.apple.android.music.playback.foothill.FootHillContextProviderImpl;
import com.apple.android.music.renderer.javanative.SVDecryptor;
import com.apple.android.music.renderer.javanative.SVDecryptorFactory;
import com.google.android.exoplayer2.appleextersion.DecryptorProxy;
import java.nio.ByteBuffer;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements DecryptorProxy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SVDecryptor.SVDecryptorPtr f76174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IntPointer f76175d;

    public c(int i10, byte[] bArr, byte[] bArr2, boolean z10, int i11) {
        this.f76173b = i10;
        this.f76174c = SVDecryptorFactory.create(i10, bArr != null ? bArr : null, bArr != null ? bArr.length : 0, bArr2 != null ? bArr2 : null, bArr2 != null ? bArr2.length : 0, i11, true, z10, new FootHillContextProviderImpl().contextIdentitifer());
        IntPointer intPointer = new IntPointer(1L);
        this.f76175d = intPointer;
        intPointer.put(0);
        this.f76172a = i11;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int decryptSample(ByteBuffer byteBuffer) {
        if (this.f76174c == null || byteBuffer.position() <= 0) {
            return -1;
        }
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        SVDecryptor.SVDecryptorNative sVDecryptorNative = this.f76174c.get();
        IntPointer intPointer = this.f76175d;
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
        return this.f76173b;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final void release() {
        SVDecryptor.SVDecryptorPtr sVDecryptorPtr = this.f76174c;
        if (sVDecryptorPtr != null) {
            sVDecryptorPtr.deallocate();
            this.f76174c = null;
        }
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptorProxy
    public final int trackType() {
        return this.f76172a;
    }
}
