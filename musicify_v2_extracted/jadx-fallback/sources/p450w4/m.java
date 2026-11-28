package p450w4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class m extends H3.g implements p450w4.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p450w4.h f80231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f80232e;

    public m() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // H3.g
    public final void g() {
            r1 = this;
            super.g()
            r0 = 0
            r1.f80231d = r0
            return
    }

    @Override // p450w4.h
    public final java.util.List<B3.a> getCues(long r4) {
            r3 = this;
            w4.h r0 = r3.f80231d
            r0.getClass()
            long r1 = r3.f80232e
            long r4 = r4 - r1
            java.util.List r3 = r0.getCues(r4)
            return r3
    }

    @Override // p450w4.h
    public final long getEventTime(int r3) {
            r2 = this;
            w4.h r0 = r2.f80231d
            r0.getClass()
            long r0 = r0.getEventTime(r3)
            long r2 = r2.f80232e
            long r0 = r0 + r2
            return r0
    }

    @Override // p450w4.h
    public final int getEventTimeCount() {
            r0 = this;
            w4.h r0 = r0.f80231d
            r0.getClass()
            int r0 = r0.getEventTimeCount()
            return r0
    }

    @Override // p450w4.h
    public final int getNextEventTimeIndex(long r4) {
            r3 = this;
            w4.h r0 = r3.f80231d
            r0.getClass()
            long r1 = r3.f80232e
            long r4 = r4 - r1
            int r3 = r0.getNextEventTimeIndex(r4)
            return r3
    }
}
