package p882ta;

import com.google.android.exoplayer2.appleextersion.AppCryptoInfo;
import com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper;
import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: ta.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23306b implements DecryptoProxyWrapper {

    /* JADX INFO: renamed from: a */
    public final int f77915a;

    /* JADX INFO: renamed from: b */
    public C23307c f77916b;

    public C23306b(int i10) {
        this.f77915a = i10;
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final void createDecryptoProxy(AppCryptoInfo appCryptoInfo) {
        int i10 = appCryptoInfo.protectionType;
        int i11 = this.f77915a;
        if (i10 == 3) {
            this.f77916b = new C23307c(3, appCryptoInfo.data1, appCryptoInfo.data2, false, i11);
            return;
        }
        if (i10 == 2) {
            this.f77916b = new C23307c(2, appCryptoInfo.data1, null, false, i11);
            return;
        }
        if (i10 == 6) {
            this.f77916b = new C23307c(6, appCryptoInfo.data1, null, false, i11);
        } else if (i10 == 5 || i10 == 7) {
            this.f77916b = new C23307c(i10, appCryptoInfo.data1, null, appCryptoInfo.persistentKey, i11);
        }
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final int decryptSample(ByteBuffer byteBuffer) {
        Assertions.checkNotNull(this.f77916b);
        return this.f77916b.decryptSample(byteBuffer);
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final void destroyDecryptoProxy() {
        C23307c c23307c = this.f77916b;
        if (c23307c != null) {
            c23307c.release();
            this.f77916b = null;
        }
    }

    @Override // com.google.android.exoplayer2.appleextersion.DecryptoProxyWrapper
    public final boolean isDecryptoProxyValid() {
        return this.f77916b != null;
    }
}
