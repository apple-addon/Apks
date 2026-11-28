package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class v implements java.lang.Comparable<p020ai.v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f29122a;

    public /* synthetic */ v(byte r1) {
            r0 = this;
            r0.<init>()
            r0.f29122a = r1
            return
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(p020ai.v r1) {
            r0 = this;
            ai.v r1 = (p020ai.v) r1
            byte r1 = r1.f29122a
            byte r0 = r0.f29122a
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r0 = kotlin.jvm.internal.l.h(r0, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p020ai.v
            if (r0 != 0) goto L5
            goto Ld
        L5:
            ai.v r2 = (p020ai.v) r2
            byte r2 = r2.f29122a
            byte r1 = r1.f29122a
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
            byte r0 = r0.f29122a
            int r0 = java.lang.Byte.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            byte r0 = r0.f29122a
            r0 = r0 & 255(0xff, float:3.57E-43)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
    }
}
