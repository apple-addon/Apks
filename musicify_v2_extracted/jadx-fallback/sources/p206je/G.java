package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends p206je.H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p206je.w f61133d;

    public /* synthetic */ G(p206je.w r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r0, r1, r1)
            r2.f61133d = r3
            return
    }

    @Override // p206je.H
    public final void a() {
            r1 = this;
            je.w r1 = r1.f61133d     // Catch: java.lang.Exception -> L6
            r1.call()     // Catch: java.lang.Exception -> L6
            return
        L6:
            r1 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            throw r0
    }
}
