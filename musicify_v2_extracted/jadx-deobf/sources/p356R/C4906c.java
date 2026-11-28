package p356R;

import android.os.Parcel;
import p295O1.C4302p;
import p295O1.C4304r;

/* JADX INFO: renamed from: R.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4906c {

    /* JADX INFO: renamed from: a */
    public Parcel f16482a;

    /* JADX INFO: renamed from: a */
    public final void m7136a(byte b10) {
        this.f16482a.writeByte(b10);
    }

    /* JADX INFO: renamed from: b */
    public final void m7137b(float f10) {
        this.f16482a.writeFloat(f10);
    }

    /* JADX INFO: renamed from: c */
    public final void m7138c(long j10) {
        long jM6499b = C4302p.m6499b(j10);
        byte b10 = 0;
        if (!C4304r.m6523a(jM6499b, 0L)) {
            if (C4304r.m6523a(jM6499b, 4294967296L)) {
                b10 = 1;
            } else if (C4304r.m6523a(jM6499b, 8589934592L)) {
                b10 = 2;
            }
        }
        m7136a(b10);
        if (C4304r.m6523a(C4302p.m6499b(j10), 0L)) {
            return;
        }
        m7137b(C4302p.m6500c(j10));
    }
}
