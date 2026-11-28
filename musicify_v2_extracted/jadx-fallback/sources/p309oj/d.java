package p309oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p309oj.f, p309oj.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.InterfaceC1072e f67428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.InterfaceC1072e f67429b;

    public d(Ei.InterfaceC1072e r2) {
            r1 = this;
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f67428a = r2
            r1.f67429b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p309oj.d
            r1 = 0
            if (r0 == 0) goto L8
            oj.d r3 = (p309oj.d) r3
            goto L9
        L8:
            r3 = r1
        L9:
            if (r3 == 0) goto Ld
            Ei.e r1 = r3.f67428a
        Ld:
            Ei.e r2 = r2.f67428a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r1)
            return r2
    }

    @Override // p309oj.f
    public final p426uj.AbstractC6333z getType() {
            r1 = this;
            Ei.e r1 = r1.f67428a
            uj.H r1 = r1.m()
            java.lang.String r0 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Ei.e r0 = r0.f67428a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p309oj.h
    public final Ei.InterfaceC1072e r() {
            r0 = this;
            Ei.e r0 = r0.f67428a
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Class{"
            r0.<init>(r1)
            Ei.e r2 = r2.f67428a
            uj.H r2 = r2.m()
            java.lang.String r1 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
