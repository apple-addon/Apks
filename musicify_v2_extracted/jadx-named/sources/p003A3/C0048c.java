package p003A3;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import p047C3.C0503Q;
import p047C3.InterfaceC0546t;

/* JADX INFO: renamed from: A3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0048c {

    /* JADX INFO: renamed from: a */
    public final Context f126a;

    /* JADX INFO: renamed from: b */
    public final a f127b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0546t f128c;

    /* JADX INFO: renamed from: d */
    public boolean f129d;

    /* JADX INFO: renamed from: A3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final b f130a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0546t f131b;

        public a(InterfaceC0546t interfaceC0546t, b bVar) {
            this.f131b = interfaceC0546t;
            this.f130a = bVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f131b.post(new RunnableC0047b(this, 0));
            }
        }
    }

    /* JADX INFO: renamed from: A3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    public C0048c(Context context, Looper looper, Looper looper2, b bVar, C0503Q c0503q) {
        this.f126a = context.getApplicationContext();
        this.f128c = c0503q.createHandler(looper, null);
        this.f127b = new a(c0503q.createHandler(looper2, null), bVar);
    }

    @SuppressLint({"UnprotectedReceiver"})
    /* JADX INFO: renamed from: a */
    public final void m130a() {
        if (this.f129d) {
            this.f128c.post(new RunnableC0046a(this, 0));
            this.f129d = false;
        }
    }
}
