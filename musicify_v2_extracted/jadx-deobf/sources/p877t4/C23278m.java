package p877t4;

import com.google.android.exoplayer2.C16311C;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;
import p174I3.C2212d;
import p521Z3.InterfaceC8183M;

/* JADX INFO: renamed from: t4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23278m {

    /* JADX INFO: renamed from: a */
    public final boolean f77774a;

    /* JADX INFO: renamed from: b */
    public final String f77775b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8183M.a f77776c;

    /* JADX INFO: renamed from: d */
    public final int f77777d;

    /* JADX INFO: renamed from: e */
    public final byte[] f77778e;

    /* JADX WARN: Code duplicated, block: B:15:0x0062 A[FALL_THROUGH] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C23278m(boolean z10, String str, int i10, byte[] bArr, int i11, int i12, byte[] bArr2) {
        int i13 = 2;
        byte b10 = 0;
        C1255m.m2200n((i10 == 0) ^ (bArr2 == null));
        StringBuilder sb2 = new StringBuilder("TrackEncryptionBox() isEncrypted: ");
        sb2.append(z10);
        sb2.append(" schemeType: ");
        sb2.append(str);
        sb2.append(" perSampleIvSize: ");
        sb2.append(i10);
        sb2.append(" keyIdSize: ");
        C2212d.m3579f(sb2, bArr.length, " defaultEncryptedBlocks: ", i11, " defaultClearBlocks: ");
        sb2.append(i12);
        sb2.append(" defaultInitializationVector: ");
        sb2.append(bArr2 != null ? C0519d0.m987c0(bArr2) : "-1");
        C0550x.m1057b(sb2.toString());
        this.f77774a = z10;
        this.f77775b = str;
        this.f77777d = i10;
        this.f77778e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals(C16311C.CENC_TYPE_cbc1)) {
                        b10 = -1;
                    }
                    break;
                case 3046671:
                    b10 = !str.equals(C16311C.CENC_TYPE_cbcs) ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b10 = !str.equals(C16311C.CENC_TYPE_cenc) ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b10 = !str.equals(C16311C.CENC_TYPE_cens) ? (byte) -1 : (byte) 3;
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
                    C0550x.m1062g("Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                case 2:
                case 3:
                    i13 = 1;
                    break;
            }
        } else {
            i13 = 1;
        }
        this.f77776c = new InterfaceC8183M.a(i13, bArr, i11, i12);
    }
}
