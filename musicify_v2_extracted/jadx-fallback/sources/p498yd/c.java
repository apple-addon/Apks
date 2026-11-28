package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p518zd.U<java.lang.Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85208c;

    public c() {
            r1 = this;
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            r1.<init>(r0)
            java.lang.String r0 = "Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)"
            r1.f85208c = r0
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            r3.getClass()
            xd.i r3 = (p478xd.i) r3
            id.a r1 = r3.f83813L
            od.i r2 = new od.i
            r3 = 0
            java.lang.String r0 = r0.f85208c
            r2.<init>(r1, r0, r3)
            throw r2
    }
}
