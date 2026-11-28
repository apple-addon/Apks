package com.apple.android.music.player.bookkeeper;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.apple.android.music.storeapi.model.BagConfig;
import p150H.C1787a;
import p428U9.C6674c;
import p428U9.C6675d;
import p428U9.C6675d.b;
import p658gc.C18715d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class BookKeeperSyncWorker extends Worker {
    public BookKeeperSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() {
        C6675d c6675d = new C6675d(getApplicationContext());
        c6675d.f22521c.m9034b();
        Thread.currentThread().getName();
        C6674c c6674c = new C6674c();
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
            C18715d.m24829d().getClass();
            if (C18715d.m24831f(c6675d.f22519a)) {
                bagConfigM3016b.getBookkeeperSyncUrl();
                c6675d.f22520b.submit(c6675d.new b(c6675d.f22521c, c6674c));
            }
        }
        return new AbstractC9554c.a.c();
    }
}
