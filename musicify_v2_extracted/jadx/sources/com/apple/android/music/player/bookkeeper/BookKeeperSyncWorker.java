package com.apple.android.music.player.bookkeeper;

import H.C1151a;
import U9.d;
import U9.d.b;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import com.apple.android.music.storeapi.model.BagConfig;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BookKeeperSyncWorker extends Worker {
    public BookKeeperSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final c.a doWork() {
        d dVar = new d(getApplicationContext());
        dVar.f22235c.b();
        Thread.currentThread().getName();
        U9.c cVar = new U9.c();
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB != null) {
            p144gc.d.d().getClass();
            if (p144gc.d.f(dVar.f22233a)) {
                bagConfigB.getBookkeeperSyncUrl();
                dVar.f22234b.submit(dVar.new b(dVar.f22235c, cVar));
            }
        }
        return new c.a.C0409c();
    }
}
