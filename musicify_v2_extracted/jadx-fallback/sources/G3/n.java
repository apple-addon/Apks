package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements java.util.Comparator {
    @Override // java.util.Comparator
    public final int compare(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            G3.h r9 = (G3.h) r9
            G3.h r10 = (G3.h) r10
            long r0 = r9.f4586f
            long r2 = r10.f4586f
            long r4 = r0 - r2
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L15
            int r8 = r9.a(r10)
            return r8
        L15:
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 >= 0) goto L1b
            r8 = -1
            return r8
        L1b:
            r8 = 1
            return r8
    }
}
