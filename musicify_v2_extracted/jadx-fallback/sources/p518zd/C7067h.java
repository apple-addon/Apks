package p518zd;

/* JADX INFO: renamed from: zd.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7067h extends p518zd.AbstractC7071l<java.util.Calendar> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p518zd.C7067h f87411f = null;

    static {
            zd.h r0 = new zd.h
            r1 = 0
            r0.<init>(r1, r1)
            p518zd.C7067h.f87411f = r0
            return
    }

    public C7067h(java.lang.Boolean r2, java.text.DateFormat r3) {
            r1 = this;
            java.lang.Class<java.util.Calendar> r0 = java.util.Calendar.class
            r1.<init>(r0, r2, r3)
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            java.util.Calendar r2 = (java.util.Calendar) r2
            boolean r0 = r1.o(r4)
            if (r0 == 0) goto L15
            if (r2 != 0) goto Ld
            r1 = 0
            goto L11
        Ld:
            long r1 = r2.getTimeInMillis()
        L11:
            r3.v(r1)
            return
        L15:
            java.util.Date r2 = r2.getTime()
            r1.p(r2, r3, r4)
            return
    }

    @Override // p518zd.AbstractC7071l
    public final p518zd.AbstractC7071l<java.util.Calendar> q(java.lang.Boolean r1, java.text.DateFormat r2) {
            r0 = this;
            zd.h r0 = new zd.h
            r0.<init>(r1, r2)
            return r0
    }
}
