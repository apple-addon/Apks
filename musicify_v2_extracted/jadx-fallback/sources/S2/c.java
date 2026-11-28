package S2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.nio.ByteBuffer f19099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19101d;

    public c() {
            r0 = this;
            r0.<init>()
            com.google.android.gms.internal.measurement.h0 r0 = com.google.android.gms.internal.measurement.C4609h0.f53766b
            if (r0 != 0) goto Le
            com.google.android.gms.internal.measurement.h0 r0 = new com.google.android.gms.internal.measurement.h0
            r0.<init>()
            com.google.android.gms.internal.measurement.C4609h0.f53766b = r0
        Le:
            return
    }

    public final int a(int r2) {
            r1 = this;
            int r0 = r1.f19101d
            if (r2 >= r0) goto Le
            java.nio.ByteBuffer r0 = r1.f19099b
            int r1 = r1.f19100c
            int r1 = r1 + r2
            short r1 = r0.getShort(r1)
            return r1
        Le:
            r1 = 0
            return r1
    }
}
