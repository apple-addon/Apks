package O2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.a<java.io.File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.io.File> f14421a;

    public d(p308oi.a<? extends java.io.File> r1) {
            r0 = this;
            r0.f14421a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.io.File invoke() {
            r3 = this;
            oi.a<java.io.File> r3 = r3.f14421a
            java.lang.Object r3 = r3.invoke()
            java.io.File r3 = (java.io.File) r3
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r3.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r1 = 46
            java.lang.String r2 = ""
            java.lang.String r0 = Gj.A.f0(r1, r0, r2)
            java.lang.String r1 = "preferences_pb"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L30
            java.io.File r3 = r3.getAbsoluteFile()
            java.lang.String r0 = "file.absoluteFile"
            kotlin.jvm.internal.l.f(r3, r0)
            return r3
        L30:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "File extension for file: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " does not match required extension for Preferences file: preferences_pb"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
