package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof Hb.i
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            Hb.i r2 = (Hb.i) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "CreateAccountResponse(result=null)"
            return r0
    }
}
