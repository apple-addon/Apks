package androidx.emoji2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.emoji2.text.c.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.emoji2.text.c.h f30837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.ThreadPoolExecutor f30838b;

    public d(androidx.emoji2.text.c.h r1, java.util.concurrent.ThreadPoolExecutor r2) {
            r0 = this;
            r0.<init>()
            r0.f30837a = r1
            r0.f30838b = r2
            return
    }

    @Override // androidx.emoji2.text.c.h
    public final void a(java.lang.Throwable r2) {
            r1 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r1.f30838b
            androidx.emoji2.text.c$h r1 = r1.f30837a     // Catch: java.lang.Throwable -> Lb
            r1.a(r2)     // Catch: java.lang.Throwable -> Lb
            r0.shutdown()
            return
        Lb:
            r1 = move-exception
            r0.shutdown()
            throw r1
    }

    @Override // androidx.emoji2.text.c.h
    public final void b(R2.l r2) {
            r1 = this;
            java.util.concurrent.ThreadPoolExecutor r0 = r1.f30838b
            androidx.emoji2.text.c$h r1 = r1.f30837a     // Catch: java.lang.Throwable -> Lb
            r1.b(r2)     // Catch: java.lang.Throwable -> Lb
            r0.shutdown()
            return
        Lb:
            r1 = move-exception
            r0.shutdown()
            throw r1
    }
}
