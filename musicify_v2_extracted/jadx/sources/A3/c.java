package A3;

import C3.InterfaceC1001t;
import C3.Q;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1001t f167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f168d;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC1001t f170b;

        public a(InterfaceC1001t interfaceC1001t, b bVar) {
            this.f170b = interfaceC1001t;
            this.f169a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f170b.post(new A3.b(this, 0));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    public c(Context context, Looper looper, Looper looper2, b bVar, Q q2) {
        this.f165a = context.getApplicationContext();
        this.f167c = q2.createHandler(looper, null);
        this.f166b = new a(q2.createHandler(looper2, null), bVar);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public final void a() {
        if (this.f168d) {
            this.f167c.post(new A3.a(this, 0));
            this.f168d = false;
        }
    }
}
