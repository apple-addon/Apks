package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class C implements java.lang.Comparable<p020ai.C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short f29093a;

    public /* synthetic */ C(short r1) {
            r0 = this;
            r0.<init>()
            r0.f29093a = r1
            return
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(p020ai.C r2) {
            r1 = this;
            ai.C r2 = (p020ai.C) r2
            short r2 = r2.f29093a
            short r1 = r1.f29093a
            r0 = 65535(0xffff, float:9.1834E-41)
            r1 = r1 & r0
            r2 = r2 & r0
            int r1 = kotlin.jvm.internal.l.h(r1, r2)
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.C
            if (r0 != 0) goto L5
            goto Ld
        L5:
            ai.C r2 = (p020ai.C) r2
            short r2 = r2.f29093a
            short r1 = r1.f29093a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            short r0 = r0.f29093a
            int r0 = java.lang.Short.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            r0 = 65535(0xffff, float:9.1834E-41)
            short r1 = r1.f29093a
            r1 = r1 & r0
            java.lang.String r1 = java.lang.String.valueOf(r1)
            return r1
    }
}
