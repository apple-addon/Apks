package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d1 implements K.b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.widget.Magnifier f9653a;

    public d1(android.widget.Magnifier r1) {
            r0 = this;
            r0.<init>()
            r0.f9653a = r1
            return
    }

    @Override // K.b1
    public final long a() {
            r6 = this;
            android.widget.Magnifier r6 = r6.f9653a
            int r0 = r6.getWidth()
            int r6 = r6.getHeight()
            long r0 = (long) r0
            r2 = 32
            long r0 = r0 << r2
            long r2 = (long) r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    @Override // K.b1
    public final void c() {
            r0 = this;
            android.widget.Magnifier r0 = r0.f9653a
            r0.update()
            return
    }

    @Override // K.b1
    public final void dismiss() {
            r0 = this;
            android.widget.Magnifier r0 = r0.f9653a
            r0.dismiss()
            return
    }
}
