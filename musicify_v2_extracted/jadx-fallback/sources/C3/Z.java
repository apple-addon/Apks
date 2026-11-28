package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f1704a;

    public /* synthetic */ Z(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f1704a = r1
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r2) {
            r1 = this;
            java.lang.Thread r0 = new java.lang.Thread
            java.lang.String r1 = r1.f1704a
            r0.<init>(r2, r1)
            return r0
    }
}
