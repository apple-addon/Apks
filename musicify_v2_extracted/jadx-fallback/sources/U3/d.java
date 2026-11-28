package U3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r1 = r2.intValue()
            r0 = -1
            if (r1 != r0) goto L14
            int r1 = r3.intValue()
            if (r1 != r0) goto L13
            r1 = 0
            return r1
        L13:
            return r0
        L14:
            int r1 = r3.intValue()
            if (r1 != r0) goto L1c
            r1 = 1
            return r1
        L1c:
            int r1 = r2.intValue()
            int r2 = r3.intValue()
            int r1 = r1 - r2
            return r1
    }
}
