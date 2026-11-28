package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class C {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static jk.B a(int r7, jk.w r8, byte[] r9) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r9, r0)
                int r0 = r9.length
                long r1 = (long) r0
                r0 = 0
                long r3 = (long) r0
                long r5 = (long) r7
                kk.b.c(r1, r3, r5)
                jk.B r0 = new jk.B
                r0.<init>(r7, r8, r9)
                return r0
        }

        public static jk.B b(java.lang.String r2, jk.w r3) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r2, r0)
                java.nio.charset.Charset r0 = Gj.C1150b.f5517b
                if (r3 == 0) goto L29
                java.util.regex.Pattern r1 = jk.w.f61470e
                r1 = 0
                java.nio.charset.Charset r1 = r3.a(r1)
                if (r1 != 0) goto L28
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                r1.append(r3)
                java.lang.String r3 = "; charset=utf-8"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                jk.w r3 = jk.w.a.b(r3)
                goto L29
            L28:
                r0 = r1
            L29:
                byte[] r2 = r2.getBytes(r0)
                java.lang.String r0 = "this as java.lang.String).getBytes(charset)"
                kotlin.jvm.internal.l.f(r2, r0)
                int r0 = r2.length
                jk.B r2 = a(r0, r3, r2)
                return r2
        }
    }

    public C() {
            r0 = this;
            r0.<init>()
            return
    }

    public long a() throws java.io.IOException {
            r2 = this;
            r0 = -1
            return r0
    }

    public abstract jk.w b();

    public abstract void c(wk.InterfaceC6717g r1) throws java.io.IOException;
}
