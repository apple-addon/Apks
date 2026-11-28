package Ah;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<T> extends java.util.concurrent.atomic.AtomicReference<T> implements Ah.b {
    private static final long serialVersionUID = 6537757548749041217L;

    @Override // Ah.b
    public final void dispose() {
            r1 = this;
            java.lang.Object r0 = r1.get()
            if (r0 == 0) goto L12
            r0 = 0
            java.lang.Object r1 = r1.getAndSet(r0)
            if (r1 == 0) goto L12
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r1.run()
        L12:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }
}
