package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C0 f24947a;

    public s() {
            r1 = this;
            r1.<init>()
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r1.f24947a = r0
            return
    }

    public final void a(int r2) {
            r1 = this;
            z0.C0 r0 = r1.f24947a
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto Lb
            goto L15
        Lb:
            int r0 = r0.intValue()
            if (r0 != r2) goto L15
            r2 = 0
            r1.b(r2)
        L15:
            return
    }

    public final void b(java.lang.Integer r1) {
            r0 = this;
            z0.C0 r0 = r0.f24947a
            r0.setValue(r1)
            return
    }
}
