package p024b0;

import R.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 {
    public static final void a(int i10, int i11) {
        if (!(i10 > 0 && i11 > 0)) {
            d.a("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            return;
        }
        d.a("minLines " + i10 + " must be less than or equal to maxLines " + i11);
    }
}
