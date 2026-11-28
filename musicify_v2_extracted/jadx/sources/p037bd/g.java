package p037bd;

import p015ad.i;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class g<Z> extends a<Z> {
    @Override // p037bd.i
    public final void h(i iVar) throws Throwable {
        if (!l.i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648, either provide dimensions in the constructor or call override()");
        }
        iVar.c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // p037bd.i
    public final void e(i iVar) {
    }
}
