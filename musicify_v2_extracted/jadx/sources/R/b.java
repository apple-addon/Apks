package R;

import O1.p;
import O1.q;
import O1.r;
import V0.C2558y;
import android.os.Parcel;
import android.util.Base64;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Parcel f16281a;

    public b(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.f16281a = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public final long a() {
        int i10 = C2558y.f23312j;
        long j10 = this.f16281a.readLong();
        long j11 = 63 & j10;
        return j11 < 16 ? j10 : (j10 & (-64)) | (j11 + 1);
    }

    public final long b() {
        long j10;
        Parcel parcel = this.f16281a;
        byte b10 = parcel.readByte();
        if (b10 == 1) {
            j10 = 4294967296L;
        } else {
            j10 = b10 == 2 ? 8589934592L : 0L;
        }
        return r.a(j10, 0L) ? p.f14409c : q.p(j10, parcel.readFloat());
    }
}
