package p558b0;

import p356R.C4907d;

/* JADX INFO: renamed from: b0.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9606I0 {
    /* JADX INFO: renamed from: a */
    public static final void m13970a(int i10, int i11) {
        if (!(i10 > 0 && i11 > 0)) {
            C4907d.m7139a("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            return;
        }
        C4907d.m7139a("minLines " + i10 + " must be less than or equal to maxLines " + i11);
    }
}
