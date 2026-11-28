package Oi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f15175a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Object f15176b = null;

    static {
            java.lang.Class<Fi.q> r0 = Fi.q.class
            java.util.EnumSet r0 = java.util.EnumSet.noneOf(r0)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "PACKAGE"
            r1.<init>(r2, r0)
            Fi.q r0 = Fi.q.CLASS
            Fi.q r2 = Fi.q.FILE
            java.util.EnumSet r0 = java.util.EnumSet.of(r0, r2)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "TYPE"
            r2.<init>(r3, r0)
            Fi.q r0 = Fi.q.ANNOTATION_CLASS
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "ANNOTATION_TYPE"
            r3.<init>(r4, r0)
            Fi.q r0 = Fi.q.TYPE_PARAMETER
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "TYPE_PARAMETER"
            r4.<init>(r5, r0)
            Fi.q r0 = Fi.q.FIELD
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "FIELD"
            r5.<init>(r6, r0)
            Fi.q r0 = Fi.q.LOCAL_VARIABLE
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "LOCAL_VARIABLE"
            r6.<init>(r7, r0)
            Fi.q r0 = Fi.q.VALUE_PARAMETER
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "PARAMETER"
            r7.<init>(r8, r0)
            Fi.q r0 = Fi.q.CONSTRUCTOR
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "CONSTRUCTOR"
            r8.<init>(r9, r0)
            Fi.q r0 = Fi.q.FUNCTION
            Fi.q r9 = Fi.q.PROPERTY_GETTER
            Fi.q r10 = Fi.q.PROPERTY_SETTER
            java.util.EnumSet r0 = java.util.EnumSet.of(r0, r9, r10)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "METHOD"
            r9.<init>(r10, r0)
            Fi.q r0 = Fi.q.TYPE
            java.util.EnumSet r0 = java.util.EnumSet.of(r0)
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.String r11 = "TYPE_USE"
            r10.<init>(r11, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
            java.util.Map r0 = p042bi.H.s(r0)
            Oi.f.f15175a = r0
            Fi.p r0 = Fi.p.RUNTIME
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "RUNTIME"
            r1.<init>(r2, r0)
            Fi.p r0 = Fi.p.BINARY
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "CLASS"
            r2.<init>(r3, r0)
            Fi.p r0 = Fi.p.SOURCE
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "SOURCE"
            r3.<init>(r4, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2, r3}
            java.util.Map r0 = p042bi.H.s(r0)
            Oi.f.f15176b = r0
            return
    }

    public static p190ij.C5079b a(java.util.List r6) {
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L10:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r6.next()
            boolean r2 = r1 instanceof Ui.m
            if (r2 == 0) goto L10
            r0.add(r1)
            goto L10
        L22:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r0 = r0.iterator()
        L2b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L52
            java.lang.Object r1 = r0.next()
            Ui.m r1 = (Ui.m) r1
            dj.f r1 = r1.d()
            java.lang.String r1 = r1.e()
            java.lang.Object r2 = Oi.f.f15175a
            java.lang.Object r1 = r2.get(r1)
            java.util.EnumSet r1 = (java.util.EnumSet) r1
            if (r1 == 0) goto L4a
            goto L4c
        L4a:
            bi.z r1 = p042bi.z.f36260a
        L4c:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            p042bi.s.D(r1, r6)
            goto L2b
        L52:
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r6, r1)
            r0.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L61:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L94
            java.lang.Object r1 = r6.next()
            Fi.q r1 = (Fi.q) r1
            ij.j r2 = new ij.j
            dj.c r3 = Bi.s.a.f1542u
            java.lang.String r4 = "topLevelFqName"
            kotlin.jvm.internal.l.g(r3, r4)
            dj.b r4 = new dj.b
            dj.c r5 = r3.b()
            dj.d r3 = r3.f56897a
            dj.f r3 = r3.f()
            r4.<init>(r5, r3)
            java.lang.String r1 = r1.name()
            dj.f r1 = p087dj.f.o(r1)
            r2.<init>(r4, r1)
            r0.add(r2)
            goto L61
        L94:
            ij.b r6 = new ij.b
            Oi.e r1 = Oi.e.f15174a
            r6.<init>(r0, r1)
            return r6
    }
}
