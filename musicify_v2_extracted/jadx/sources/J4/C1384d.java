package J4;

import C3.C0984b;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: J4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1384d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Uri f8466g = Uri.parse("content://androidx.car.app.connection");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A3.a f8468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f8469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f8470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f8471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f8472f;

    /* JADX INFO: renamed from: J4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            C1384d c1384d = C1384d.this;
            c1384d.f8469c.execute(new RunnableC1379c(c1384d, 0));
        }
    }

    public C1384d(Context context, A3.a aVar) {
        this.f8467a = context.getApplicationContext();
        this.f8468b = aVar;
        Executor executorE = C0984b.e();
        this.f8469c = executorE;
        this.f8470d = new a();
        this.f8471e = new AtomicBoolean();
        this.f8472f = new AtomicBoolean();
        executorE.execute(new RunnableC1374b(this, 0));
    }

    public final void a() {
        AtomicBoolean atomicBoolean = this.f8471e;
        boolean z10 = atomicBoolean.get();
        boolean z11 = false;
        try {
            Cursor cursorQuery = this.f8467a.getContentResolver().query(f8466g, new String[]{"CarConnectionState"}, null, null, null);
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
        if (z10 == z11 || this.f8472f.get()) {
            return;
        }
        this.f8468b.run();
    }
}
