package p196J4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p003A3.RunnableC0046a;
import p047C3.C0514b;

/* JADX INFO: renamed from: J4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2686d {

    /* JADX INFO: renamed from: g */
    public static final Uri f8561g = Uri.parse("content://androidx.car.app.connection");

    /* JADX INFO: renamed from: a */
    public final Context f8562a;

    /* JADX INFO: renamed from: b */
    public final RunnableC0046a f8563b;

    /* JADX INFO: renamed from: c */
    public final Executor f8564c;

    /* JADX INFO: renamed from: d */
    public final a f8565d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f8566e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f8567f;

    /* JADX INFO: renamed from: J4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C2686d c2686d = C2686d.this;
            c2686d.f8564c.execute(new RunnableC2680c(c2686d, 0));
        }
    }

    public C2686d(Context context, RunnableC0046a runnableC0046a) {
        this.f8562a = context.getApplicationContext();
        this.f8563b = runnableC0046a;
        Executor executorM947e = C0514b.m947e();
        this.f8564c = executorM947e;
        this.f8565d = new a();
        this.f8566e = new AtomicBoolean();
        this.f8567f = new AtomicBoolean();
        executorM947e.execute(new RunnableC2674b(this, 0));
    }

    /* JADX INFO: renamed from: a */
    public final void m4320a() {
        AtomicBoolean atomicBoolean = this.f8566e;
        boolean z10 = atomicBoolean.get();
        boolean z11 = false;
        try {
            Cursor cursorQuery = this.f8562a.getContentResolver().query(f8561g, new String[]{"CarConnectionState"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    int columnIndex = cursorQuery.getColumnIndex("CarConnectionState");
                    if (columnIndex != -1 && cursorQuery.moveToNext()) {
                        boolean z12 = cursorQuery.getInt(columnIndex) != 0;
                        cursorQuery.close();
                        z11 = z12;
                    } else {
                        cursorQuery.close();
                    }
                } catch (Throwable th2) {
                    try {
                        cursorQuery.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } else if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception unused) {
        }
        atomicBoolean.set(z11);
        if (z10 == z11 || this.f8567f.get()) {
            return;
        }
        this.f8563b.run();
    }
}
