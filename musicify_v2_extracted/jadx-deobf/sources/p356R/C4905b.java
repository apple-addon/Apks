package p356R;

import android.os.Parcel;
import android.util.Base64;
import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.C4304r;
import p438V0.C7017y;

/* JADX INFO: renamed from: R.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4905b {

    /* JADX INFO: renamed from: a */
    public final Parcel f16481a;

    public C4905b(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.f16481a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    /* JADX INFO: renamed from: a */
    public final long m7134a() {
        int i10 = C7017y.f23613j;
        long j10 = this.f16481a.readLong();
        long j11 = 63 & j10;
        return j11 < 16 ? j10 : (j10 & (-64)) | (j11 + 1);
    }

    /* JADX INFO: renamed from: b */
    public final long m7135b() {
        long j10;
        Parcel parcel = this.f16481a;
        byte b10 = parcel.readByte();
        if (b10 == 1) {
            j10 = 4294967296L;
        } else {
            j10 = b10 == 2 ? 8589934592L : 0L;
        }
        return C4304r.m6523a(j10, 0L) ? C4302p.f14592c : C4303q.m6517p(j10, parcel.readFloat());
    }
}
