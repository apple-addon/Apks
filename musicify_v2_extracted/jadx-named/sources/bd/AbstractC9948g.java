package bd;

import ad.C8489i;
import p622ed.C18279l;

/* JADX INFO: renamed from: bd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC9948g<Z> extends AbstractC9942a<Z> {
    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: h */
    public final void mo11000h(C8489i c8489i) throws Throwable {
        if (!C18279l.m24296i(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648, either provide dimensions in the constructor or call override()");
        }
        c8489i.mo11004c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: e */
    public final void mo10998e(C8489i c8489i) {
    }
}
