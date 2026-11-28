package Vi;

/* JADX INFO: renamed from: Vi.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2609f implements Fi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f24309a;

    public C2609f(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqNameToMatch"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f24309a = r2
            return
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c r1) {
            r0 = this;
            boolean r0 = Fi.g.b.b(r0, r1)
            return r0
    }

    @Override // Fi.g
    public final boolean isEmpty() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<Fi.b> iterator() {
            r0 = this;
            bi.w r0 = p042bi.w.f36257a
            return r0
    }

    @Override // Fi.g
    public final Fi.b x(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.c r1 = r1.f24309a
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L10
            Vi.e r1 = Vi.C2608e.f24308a
            return r1
        L10:
            r1 = 0
            return r1
    }
}
