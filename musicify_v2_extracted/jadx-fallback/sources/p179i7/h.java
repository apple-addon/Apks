package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p179i7.h f59713b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f59714a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Comparator<p179i7.i> {
        @Override // java.util.Comparator
        public final int compare(p179i7.i r1, p179i7.i r2) {
                r0 = this;
                i7.i r1 = (p179i7.i) r1
                i7.i r2 = (p179i7.i) r2
                int r0 = r2.f59715a
                int r1 = r1.f59715a
                int r0 = r0 - r1
                return r0
        }
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return
    }

    public h() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r1.f59714a = r0
            return
    }

    public static java.io.File a(int r6, int r7, java.lang.String r8) {
            java.io.File r0 = p179i7.a.f59678a
            r0 = 0
            r1 = 0
            if (r8 != 0) goto L8
            goto L2c
        L8:
            java.lang.String r3 = ":"
            int r3 = r8.indexOf(r3)
            int r3 = r3 + 1
            java.lang.String r4 = r8.substring(r0, r3)
            java.lang.String r5 = "offline:"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2c
            int r4 = r8.length()     // Catch: java.lang.NumberFormatException -> L2c
            java.lang.String r8 = r8.substring(r3, r4)     // Catch: java.lang.NumberFormatException -> L2c
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.NumberFormatException -> L2c
            long r1 = r8.longValue()     // Catch: java.lang.NumberFormatException -> L2c
        L2c:
            boolean r8 = p179i7.a.i(r1)
            if (r8 == 0) goto L88
            java.io.File r8 = p179i7.a.d(r1)
            java.io.File[] r8 = r8.listFiles()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            if (r8 == 0) goto L88
            int r2 = r8.length
            if (r2 == 0) goto L88
            i7.i r2 = new i7.i
            r2.<init>()
            r2.f59715a = r6
            r2.f59716b = r7
            int r7 = r8.length
            i7.i[] r2 = new p179i7.i[r7]
            r3 = r0
        L51:
            if (r3 >= r7) goto L6b
            i7.i r4 = new i7.i
            r4.<init>()
            r5 = r8[r3]
            java.lang.String r5 = r5.getName()
            p179i7.a.l(r4, r5)
            r2[r3] = r4
            r5 = r8[r3]
            r1.put(r4, r5)
            int r3 = r3 + 1
            goto L51
        L6b:
            i7.h$a r8 = new i7.h$a
            r8.<init>()
            java.util.Arrays.sort(r2, r8)
            r8 = r2[r0]
        L75:
            if (r0 >= r7) goto L81
            r3 = r2[r0]
            int r4 = r3.f59715a
            if (r4 <= r6) goto L81
            int r0 = r0 + 1
            r8 = r3
            goto L75
        L81:
            java.lang.Object r6 = r1.get(r8)
            java.io.File r6 = (java.io.File) r6
            return r6
        L88:
            r6 = 0
            return r6
    }

    public static p179i7.h b() {
            i7.h r0 = p179i7.h.f59713b
            if (r0 != 0) goto L19
            java.lang.Class<i7.h> r0 = p179i7.h.class
            monitor-enter(r0)
            i7.h r1 = p179i7.h.f59713b     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L15
            i7.h r1 = new i7.h     // Catch: java.lang.Throwable -> L13
            r1.<init>()     // Catch: java.lang.Throwable -> L13
            p179i7.h.f59713b = r1     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r1 = move-exception
            goto L17
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            goto L19
        L17:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r1
        L19:
            i7.h r0 = p179i7.h.f59713b
            return r0
    }
}
