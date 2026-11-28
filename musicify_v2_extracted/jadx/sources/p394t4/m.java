package p394t4;

import C3.C1005x;
import C3.d0;
import I3.C1283d;
import Z3.M;
import com.google.android.exoplayer2.C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f76032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M.a f76033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f76035e;

    /* JADX WARN: Code duplicated, block: B:15:0x0062 A[FALL_THROUGH] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public m(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        int i13 = 2;
        byte b10 = 0;
        F3.m.n((i10 == 0) ^ (bArr2 == null));
        StringBuilder sb2 = new StringBuilder("TrackEncryptionBox() isEncrypted: ");
        sb2.append(z10);
        sb2.append(" schemeType: ");
        sb2.append(str);
        sb2.append(" perSampleIvSize: ");
        sb2.append(i10);
        sb2.append(" keyIdSize: ");
        C1283d.f(sb2, bArr.length, " defaultEncryptedBlocks: ", i11, " defaultClearBlocks: ");
        sb2.append(i12);
        sb2.append(" defaultInitializationVector: ");
        sb2.append(bArr2 != null ? d0.c0(bArr2) : "-1");
        C1005x.b(sb2.toString());
        this.f76031a = z10;
        this.f76032b = str;
        this.f76034d = i10;
        this.f76035e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals(C.CENC_TYPE_cbc1)) {
                        b10 = -1;
                    }
                    break;
                case 3046671:
                    b10 = !str.equals(C.CENC_TYPE_cbcs) ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b10 = !str.equals(C.CENC_TYPE_cenc) ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b10 = !str.equals(C.CENC_TYPE_cens) ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    break;
                default:
                    C1005x.g("Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                case 2:
                case 3:
                    i13 = 1;
                    break;
            }
        } else {
            i13 = 1;
        }
        this.f76033c = new M.a(i13, bArr, i11, i12);
    }
}
