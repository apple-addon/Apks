package Bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements java.io.FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(java.io.File r1, java.lang.String r2) {
            r0 = this;
            java.lang.String r0 = "event"
            boolean r0 = r2.startsWith(r0)
            if (r0 == 0) goto L12
            java.lang.String r0 = "_"
            boolean r0 = r2.endsWith(r0)
            if (r0 != 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }
}
