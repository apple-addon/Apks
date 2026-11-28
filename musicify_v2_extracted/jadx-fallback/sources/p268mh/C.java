package p268mh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E5.b f65476a = null;

    static {
            E5.b r0 = new E5.b
            r1 = 5
            r0.<init>(r1)
            p268mh.C.f65476a = r0
            return
    }

    public static final V0.W a(E5.b r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.f3194a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L15
            r0 = 0
            java.lang.Object r1 = r1.remove(r0)
            goto L16
        L15:
            r1 = 0
        L16:
            V0.W r1 = (V0.W) r1
            if (r1 != 0) goto L1e
            V0.i r1 = V0.C2544j.a()
        L1e:
            return r1
    }
}
