package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends p426uj.o0 implements p484xj.h, p484xj.i {
    public H() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p426uj.o0
    public /* bridge */ /* synthetic */ p426uj.o0 L0(boolean r1) {
            r0 = this;
            uj.H r0 = r0.O0(r1)
            return r0
    }

    @Override // p426uj.o0
    public /* bridge */ /* synthetic */ p426uj.o0 N0(p426uj.W r1) {
            r0 = this;
            uj.H r0 = r0.P0(r1)
            return r0
    }

    public abstract p426uj.H O0(boolean r1);

    public abstract p426uj.H P0(p426uj.W r1);

    public java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            Fi.g r0 = r7.getAnnotations()
            java.util.Iterator r0 = r0.iterator()
        Ld:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L34
            java.lang.Object r2 = r0.next()
            Fi.b r2 = (Fi.b) r2
            fj.q r3 = p130fj.n.f58191c
            r4 = 0
            java.lang.String r2 = r3.x(r2, r4)
            java.lang.String r3 = "] "
            java.lang.String r4 = "["
            java.lang.String[] r2 = new java.lang.String[]{r4, r2, r3}
            r3 = 0
        L29:
            r4 = 3
            if (r3 >= r4) goto Ld
            r4 = r2[r3]
            r1.append(r4)
            int r3 = r3 + 1
            goto L29
        L34:
            uj.Y r0 = r7.n0()
            r1.append(r0)
            java.util.List r0 = r7.y()
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L59
            java.util.List r0 = r7.y()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r4 = ">"
            r5 = 0
            java.lang.String r2 = ", "
            java.lang.String r3 = "<"
            r6 = 112(0x70, float:1.57E-43)
            p042bi.v.h0(r0, r1, r2, r3, r4, r5, r6)
        L59:
            boolean r7 = r7.I0()
            if (r7 == 0) goto L64
            java.lang.String r7 = "?"
            r1.append(r7)
        L64:
            java.lang.String r7 = r1.toString()
            return r7
    }
}
