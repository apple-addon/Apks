package p518zd;

/* JADX INFO: renamed from: zd.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7082x<T> extends p518zd.T<T> implements p478xd.h {
    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r2, p303od.c r3) throws p303od.i {
            r1 = this;
            java.lang.Class<T> r0 = r1.f87388a
            hd.i$d r2 = p518zd.U.k(r2, r3, r0)
            if (r2 == 0) goto L18
            int[] r3 = p518zd.C7081w.f87443a
            hd.i$c r2 = r2.f59204b
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L16
            goto L18
        L16:
            zd.X r1 = p518zd.X.f87389c
        L18:
            return r1
    }
}
