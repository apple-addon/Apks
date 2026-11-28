package com.apple.android.music.player.bookkeeper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BookKeeperSyncWorker extends androidx.work.Worker {
    public BookKeeperSyncWorker(android.content.Context r1, androidx.work.WorkerParameters r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.work.Worker
    public final androidx.work.c.a doWork() {
            r3 = this;
            U9.d r0 = new U9.d
            android.content.Context r3 = r3.getApplicationContext()
            r0.<init>(r3)
            U9.a r3 = r0.f22235c
            r3.b()
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.getName()
            U9.c r3 = new U9.c
            r3.<init>()
            com.apple.android.music.storeapi.model.BagConfig r1 = H.C1151a.b()
            if (r1 == 0) goto L3e
            gc.d r2 = p144gc.d.d()
            r2.getClass()
            android.content.Context r2 = r0.f22233a
            boolean r2 = p144gc.d.f(r2)
            if (r2 == 0) goto L3e
            r1.getBookkeeperSyncUrl()
            U9.d$b r1 = new U9.d$b
            U9.a r2 = r0.f22235c
            r1.<init>(r0, r2, r3)
            java.util.concurrent.ExecutorService r3 = r0.f22234b
            r3.submit(r1)
        L3e:
            androidx.work.c$a$c r3 = new androidx.work.c$a$c
            r3.<init>()
            return r3
    }
}
