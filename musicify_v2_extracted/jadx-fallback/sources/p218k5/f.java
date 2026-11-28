package p218k5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class f {
    public static final void a(java.lang.String r1, android.os.Bundle r2) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            r2.putString(r1, r0)
            return
    }

    public static final void b(android.os.Bundle r1, java.lang.String r2, android.os.Bundle r3) {
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.putBundle(r2, r3)
            return
    }

    public static final void c(java.lang.String r1, java.util.List r2, android.os.Bundle r3) {
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r2 = (java.util.List) r2
            boolean r0 = r2 instanceof java.util.ArrayList
            if (r0 == 0) goto Lb
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            goto L11
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r2)
            r2 = r0
        L11:
            r3.putStringArrayList(r1, r2)
            return
    }
}
