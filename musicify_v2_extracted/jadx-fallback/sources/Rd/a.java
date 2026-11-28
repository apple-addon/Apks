package Rd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.util.SparseArray<Ed.e> f17169a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashMap<Ed.e, java.lang.Integer> f17170b = null;

    static {
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            Rd.a.f17169a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Rd.a.f17170b = r0
            Ed.e r1 = Ed.e.DEFAULT
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            Ed.e r1 = Ed.e.VERY_LOW
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            Ed.e r1 = Ed.e.HIGHEST
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        L34:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L52
            java.lang.Object r1 = r0.next()
            Ed.e r1 = (Ed.e) r1
            android.util.SparseArray<Ed.e> r2 = Rd.a.f17169a
            java.util.HashMap<Ed.e, java.lang.Integer> r3 = Rd.a.f17170b
            java.lang.Object r3 = r3.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.append(r3, r1)
            goto L34
        L52:
            return
    }

    public static int a(Ed.e r3) {
            java.util.HashMap<Ed.e, java.lang.Integer> r0 = Rd.a.f17170b
            java.lang.Object r0 = r0.get(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lf
            int r3 = r0.intValue()
            return r3
        Lf:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "PriorityMapping is missing known Priority value "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static Ed.e b(int r2) {
            android.util.SparseArray<Ed.e> r0 = Rd.a.f17169a
            java.lang.Object r0 = r0.get(r2)
            Ed.e r0 = (Ed.e) r0
            if (r0 == 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unknown Priority for value "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
    }
}
