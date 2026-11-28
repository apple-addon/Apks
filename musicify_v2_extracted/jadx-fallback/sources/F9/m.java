package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements Dh.c<java.lang.Integer, java.lang.Integer, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4126a;

    public m(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f4126a = r1
            return
    }

    @Override // Dh.c
    public final java.lang.Boolean apply(java.lang.Integer r2, java.lang.Integer r3) throws java.lang.Throwable {
            r1 = this;
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r0 = r2.intValue()
            if (r0 != 0) goto L14
            boolean r1 = r1.f4126a
            if (r1 != 0) goto L11
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
        L11:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
        L14:
            boolean r1 = r2.equals(r3)
            if (r1 == 0) goto L22
            int r1 = r2.intValue()
            if (r1 == 0) goto L22
            r1 = 1
            goto L23
        L22:
            r1 = 0
        L23:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
