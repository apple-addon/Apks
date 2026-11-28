package Bf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends Bf.m.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f1382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.graphics.Matrix f1383d;

    public l(java.util.ArrayList r1, android.graphics.Matrix r2) {
            r0 = this;
            r0.f1382c = r1
            r0.f1383d = r2
            r0.<init>()
            return
    }

    @Override // Bf.m.g
    public final void a(android.graphics.Matrix r3, Af.a r4, int r5, android.graphics.Canvas r6) {
            r2 = this;
            java.util.ArrayList r3 = r2.f1382c
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r3.next()
            Bf.m$g r0 = (Bf.m.g) r0
            android.graphics.Matrix r1 = r2.f1383d
            r0.a(r1, r4, r5, r6)
            goto L6
        L18:
            return
    }
}
