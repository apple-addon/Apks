package kk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements java.util.concurrent.ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f62955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f62956b;

    public /* synthetic */ a(java.lang.String r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f62955a = r1
            r0.f62956b = r2
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r3) {
            r2 = this;
            java.lang.String r0 = r2.f62955a
            java.lang.String r1 = "$name"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Thread r1 = new java.lang.Thread
            r1.<init>(r3, r0)
            boolean r2 = r2.f62956b
            r1.setDaemon(r2)
            return r1
    }
}
