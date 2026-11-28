package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T implements Je.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Je.C1503f f9348a = null;

    static {
            int r0 = Je.AbstractC1515s.f9366c
            java.lang.Object[] r0 = Je.C1518v.f9373j
            Je.w r0 = new Je.w
            java.lang.String r1 = "FIDO"
            r0.<init>(r1)
            Je.f r0 = new Je.f
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r1)
            Je.T.f9348a = r0
            return
    }

    @Override // Je.S
    public final boolean a() {
            r1 = this;
            Je.f r1 = Je.T.f9348a
            r1.getClass()
            Je.d r1 = Je.C1502e.f9352b
            if (r1 != 0) goto L10
            Je.d r1 = new Je.d
            r1.<init>()
            Je.C1502e.f9352b = r1
        L10:
            java.lang.Object r1 = Je.C1502e.f9351a
            monitor-enter(r1)
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Must call PhenotypeContext.setContext() first"
            r1.<init>(r0)
            throw r1
        L1c:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1c
            throw r0
    }
}
