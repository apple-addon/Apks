package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements p308oi.l<p087dj.c, java.lang.Boolean> {
    @Override // p308oi.l
    public final java.lang.Boolean invoke(p087dj.c r1) {
            r0 = this;
            dj.c r1 = (p087dj.c) r1
            if (r1 == 0) goto L11
            dj.c r0 = Bi.s.a.f1545y
            boolean r0 = r1.equals(r0)
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L11:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Argument for @NotNull parameter 'name' of kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1.invoke must not be null"
            r0.<init>(r1)
            throw r0
    }
}
