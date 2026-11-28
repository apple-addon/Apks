package R;

import O1.p;
import O1.r;
import android.os.Parcel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Parcel f16282a;

    public final void a(byte b10) {
        this.f16282a.writeByte(b10);
    }

    public final void b(float f10) {
        this.f16282a.writeFloat(f10);
    }

    public final void c(long j10) {
        long jB = p.b(j10);
        byte b10 = 0;
        if (!r.a(jB, 0L)) {
            if (r.a(jB, 4294967296L)) {
                b10 = 1;
            } else if (r.a(jB, 8589934592L)) {
                b10 = 2;
            }
        }
        a(b10);
        if (r.a(p.b(j10), 0L)) {
            return;
        }
        b(p.c(j10));
    }
}
