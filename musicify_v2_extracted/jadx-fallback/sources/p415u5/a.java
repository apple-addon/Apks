package p415u5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final void a(int r1, java.lang.String r2) {
            java.lang.String r0 = "methodName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = d(r2)
            android.os.Trace.beginAsyncSection(r2, r1)
            return
    }

    public static final void b(java.lang.String r1) {
            java.lang.String r0 = "label"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r1 = d(r1)
            android.os.Trace.beginSection(r1)
            return
    }

    public static final void c(int r1, java.lang.String r2) {
            java.lang.String r0 = "methodName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = d(r2)
            android.os.Trace.endAsyncSection(r2, r1)
            return
    }

    public static java.lang.String d(java.lang.String r2) {
            int r0 = r2.length()
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 > r1) goto La
            r0 = r2
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 != 0) goto L18
            r0 = 0
            java.lang.String r2 = r2.substring(r0, r1)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L18:
            return r0
    }
}
