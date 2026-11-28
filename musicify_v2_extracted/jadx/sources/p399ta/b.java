package p399ta;

import com.google.android.exoplayer2.appleextersion.AppCryptoInfo;
import com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements DecryptoProxyWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f76171b;

    public b(int i10) {
        this.f76170a = i10;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final void createDecryptoProxy(AppCryptoInfo appCryptoInfo) {
        int i10 = appCryptoInfo.protectionType;
        int i11 = this.f76170a;
        if (i10 == 3) {
            this.f76171b = new c(3, appCryptoInfo.data1, appCryptoInfo.data2, false, i11);
            return;
        }
        if (i10 == 2) {
            this.f76171b = new c(2, appCryptoInfo.data1, null, false, i11);
            return;
        }
        if (i10 == 6) {
            this.f76171b = new c(6, appCryptoInfo.data1, null, false, i11);
        } else if (i10 == 5 || i10 == 7) {
            this.f76171b = new c(i10, appCryptoInfo.data1, null, appCryptoInfo.persistentKey, i11);
        }
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final int decryptSample(ByteBuffer byteBuffer) {
        Assertions.checkNotNull(this.f76171b);
        return this.f76171b.decryptSample(byteBuffer);
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final void destroyDecryptoProxy() {
        c cVar = this.f76171b;
        if (cVar != null) {
            cVar.release();
            this.f76171b = null;
        }
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final boolean isDecryptoProxyValid() {
        return this.f76171b != null;
    }
}
