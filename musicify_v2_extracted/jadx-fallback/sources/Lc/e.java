package Lc;

import Lc.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<K extends Lc.i, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.e.a<K, V> f11660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f11661b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.i f11662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayList f11663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Lc.e.a<K, V> f11664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Lc.e.a<K, V> f11665d;

        public a() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public a(Lc.i r1) {
                r0 = this;
                r0.<init>()
                r0.f11665d = r0
                r0.f11664c = r0
                r0.f11662a = r1
                return
        }
    }

    public e() {
            r1 = this;
            r1.<init>()
            Lc.e$a r0 = new Lc.e$a
            r0.<init>()
            r1.f11660a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f11661b = r0
            return
    }

    public final V a(K r3) {
            r2 = this;
            java.util.HashMap r0 = r2.f11661b
            java.lang.Object r1 = r0.get(r3)
            Lc.e$a r1 = (Lc.e.a) r1
            if (r1 != 0) goto L13
            Lc.e$a r1 = new Lc.e$a
            r1.<init>(r3)
            r0.put(r3, r1)
            goto L16
        L13:
            r3.a()
        L16:
            Lc.e$a<K, V> r3 = r1.f11665d
            Lc.e$a<K, V> r0 = r1.f11664c
            r3.f11664c = r0
            Lc.e$a<K, V> r0 = r1.f11664c
            r0.f11665d = r3
            Lc.e$a<K extends Lc.i, V> r2 = r2.f11660a
            r1.f11665d = r2
            Lc.e$a<K, V> r2 = r2.f11664c
            r1.f11664c = r2
            r2.f11665d = r1
            Lc.e$a<K, V> r2 = r1.f11665d
            r2.f11664c = r1
            java.util.ArrayList r2 = r1.f11663b
            if (r2 == 0) goto L37
            int r2 = r2.size()
            goto L38
        L37:
            r2 = 0
        L38:
            if (r2 <= 0) goto L43
            java.util.ArrayList r3 = r1.f11663b
            int r2 = r2 + (-1)
            java.lang.Object r2 = r3.remove(r2)
            return r2
        L43:
            r2 = 0
            return r2
    }

    public final void b(K r4, V r5) {
            r3 = this;
            java.util.HashMap r0 = r3.f11661b
            java.lang.Object r1 = r0.get(r4)
            Lc.e$a r1 = (Lc.e.a) r1
            if (r1 != 0) goto L25
            Lc.e$a r1 = new Lc.e$a
            r1.<init>(r4)
            r1.f11664c = r1
            r1.f11665d = r1
            Lc.e$a<K extends Lc.i, V> r3 = r3.f11660a
            Lc.e$a<K, V> r2 = r3.f11665d
            r1.f11665d = r2
            r1.f11664c = r3
            r3.f11665d = r1
            Lc.e$a<K, V> r3 = r1.f11665d
            r3.f11664c = r1
            r0.put(r4, r1)
            goto L28
        L25:
            r4.a()
        L28:
            java.util.ArrayList r3 = r1.f11663b
            if (r3 != 0) goto L33
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f11663b = r3
        L33:
            java.util.ArrayList r3 = r1.f11663b
            r3.add(r5)
            return
    }

    public final V c() {
            r4 = this;
            Lc.e$a<K extends Lc.i, V> r0 = r4.f11660a
            Lc.e$a<K, V> r1 = r0.f11665d
        L4:
            boolean r2 = r1.equals(r0)
            r3 = 0
            if (r2 != 0) goto L39
            java.util.ArrayList r2 = r1.f11663b
            if (r2 == 0) goto L14
            int r2 = r2.size()
            goto L15
        L14:
            r2 = 0
        L15:
            if (r2 <= 0) goto L1f
            java.util.ArrayList r3 = r1.f11663b
            int r2 = r2 + (-1)
            java.lang.Object r3 = r3.remove(r2)
        L1f:
            if (r3 == 0) goto L22
            return r3
        L22:
            Lc.e$a<K, V> r2 = r1.f11665d
            Lc.e$a<K, V> r3 = r1.f11664c
            r2.f11664c = r3
            Lc.e$a<K, V> r3 = r1.f11664c
            r3.f11665d = r2
            java.util.HashMap r2 = r4.f11661b
            Lc.i r3 = r1.f11662a
            r2.remove(r3)
            r3.a()
            Lc.e$a<K, V> r1 = r1.f11665d
            goto L4
        L39:
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "GroupedLinkedMap( "
            r0.<init>(r1)
            Lc.e$a<K extends Lc.i, V> r5 = r5.f11660a
            Lc.e$a<K, V> r1 = r5.f11664c
            r2 = 0
            r3 = r2
        Ld:
            boolean r4 = r1.equals(r5)
            if (r4 != 0) goto L38
            r3 = 123(0x7b, float:1.72E-43)
            r0.append(r3)
            Lc.i r3 = r1.f11662a
            r0.append(r3)
            r3 = 58
            r0.append(r3)
            java.util.ArrayList r3 = r1.f11663b
            if (r3 == 0) goto L2b
            int r3 = r3.size()
            goto L2c
        L2b:
            r3 = r2
        L2c:
            r0.append(r3)
            java.lang.String r3 = "}, "
            r0.append(r3)
            Lc.e$a<K, V> r1 = r1.f11664c
            r3 = 1
            goto Ld
        L38:
            if (r3 == 0) goto L47
            int r5 = r0.length()
            int r5 = r5 + (-2)
            int r1 = r0.length()
            r0.delete(r5, r1)
        L47:
            java.lang.String r5 = " )"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
