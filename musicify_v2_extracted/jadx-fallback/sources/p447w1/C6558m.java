package p447w1;

/* JADX INFO: renamed from: w1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6558m implements java.util.Comparator<p447w1.y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p447w1.C6558m f80146a = null;

    static {
            w1.m r0 = new w1.m
            r0.<init>()
            p447w1.C6558m.f80146a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(p447w1.y r2, p447w1.y r3) {
            r1 = this;
            w1.y r2 = (p447w1.y) r2
            w1.y r3 = (p447w1.y) r3
            U0.d r1 = r2.h()
            U0.d r2 = r3.h()
            float r3 = r2.f21747c
            float r0 = r1.f21747c
            int r3 = java.lang.Float.compare(r3, r0)
            if (r3 == 0) goto L17
            return r3
        L17:
            float r3 = r1.f21746b
            float r0 = r2.f21746b
            int r3 = java.lang.Float.compare(r3, r0)
            if (r3 == 0) goto L22
            return r3
        L22:
            float r3 = r1.f21748d
            float r0 = r2.f21748d
            int r3 = java.lang.Float.compare(r3, r0)
            if (r3 == 0) goto L2d
            return r3
        L2d:
            float r2 = r2.f21745a
            float r1 = r1.f21745a
            int r1 = java.lang.Float.compare(r2, r1)
            return r1
    }
}
