package hk;

/* JADX INFO: renamed from: hk.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5039v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fk.C4978v f59374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59375b;

    /* JADX INFO: renamed from: hk.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<p088dk.e, java.lang.Integer, java.lang.Boolean> {
        @Override // p308oi.p
        public final java.lang.Boolean invoke(p088dk.e r2, java.lang.Integer r3) {
                r1 = this;
                dk.e r2 = (p088dk.e) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r1 = r1.receiver
                hk.v r1 = (hk.C5039v) r1
                r1.getClass()
                boolean r0 = r2.i(r3)
                if (r0 != 0) goto L26
                dk.e r2 = r2.g(r3)
                boolean r2 = r2.b()
                if (r2 == 0) goto L26
                r2 = 1
                goto L27
            L26:
                r2 = 0
            L27:
                r1.f59375b = r2
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
                return r1
        }
    }

    public C5039v(p088dk.e r9) {
            r8 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r9, r0)
            r8.<init>()
            fk.v r0 = new fk.v
            hk.v$a r1 = new hk.v$a
            java.lang.String r6 = "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z"
            r7 = 0
            r2 = 2
            java.lang.Class<hk.v> r4 = hk.C5039v.class
            java.lang.String r5 = "readIfAbsent"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r9, r1)
            r3.f59374a = r0
            return
    }
}
