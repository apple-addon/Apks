package p037bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public abstract class g<Z> extends p037bd.a<Z> {
    public g() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p037bd.i
    public final void e(p015ad.i r1) {
            r0 = this;
            return
    }

    @Override // p037bd.i
    public final void h(p015ad.i r2) {
            r1 = this;
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r0 = p103ed.l.i(r1, r1)
            if (r0 == 0) goto Lc
            r2.c(r1, r1)
            return
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648, either provide dimensions in the constructor or call override()"
            r1.<init>(r2)
            throw r1
    }
}
