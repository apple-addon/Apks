package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class u {

    /* JADX INFO: compiled from: MusicApp */
    @com.google.auto.value.AutoValue.Builder
    public static abstract class a {
    }

    public u() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Hd.l.a a() {
            Hd.l$a r0 = new Hd.l$a
            r0.<init>()
            Ed.e r1 = Ed.e.DEFAULT
            if (r1 == 0) goto Lc
            r0.f6278c = r1
            return r0
        Lc:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null priority"
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.String b();

    public abstract byte[] c();

    public abstract Ed.e d();

    public final Hd.l e(Ed.e r3) {
            r2 = this;
            Hd.l$a r0 = a()
            java.lang.String r1 = r2.b()
            r0.b(r1)
            if (r3 == 0) goto L1a
            r0.f6278c = r3
            byte[] r2 = r2.c()
            r0.f6277b = r2
            Hd.l r2 = r0.a()
            return r2
        L1a:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "Null priority"
            r2.<init>(r3)
            throw r2
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.b()
            Ed.e r1 = r4.d()
            byte[] r2 = r4.c()
            if (r2 != 0) goto L11
            java.lang.String r4 = ""
            goto L1a
        L11:
            byte[] r4 = r4.c()
            r2 = 2
            java.lang.String r4 = android.util.Base64.encodeToString(r4, r2)
        L1a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "TransportContext("
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", "
            r2.append(r0)
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
