package Xi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends Xi.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Xi.b.d f26458b;

    public f(Xi.b.d r1) {
            r0 = this;
            r0.f26458b = r1
            r0.<init>()
            return
    }

    @Override // Xi.b.a
    public final void f(java.lang.String[] r1) {
            r0 = this;
            if (r1 == 0) goto L9
            Xi.b$d r0 = r0.f26458b
            Xi.b r0 = r0.f26454a
            r0.f26446d = r1
            return
        L9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null"
            r0.<init>(r1)
            throw r0
    }
}
