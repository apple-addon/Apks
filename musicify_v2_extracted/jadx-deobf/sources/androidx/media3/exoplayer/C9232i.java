package androidx.media3.exoplayer;

import android.os.Looper;
import p047C3.C0503Q;
import p047C3.C0550x;
import p112F3.C1255m;
import p174I3.C2226k;
import p987z3.AbstractC25712M;

/* JADX INFO: renamed from: androidx.media3.exoplayer.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9232i {

    /* JADX INFO: renamed from: a */
    public final b f32535a;

    /* JADX INFO: renamed from: b */
    public final a f32536b;

    /* JADX INFO: renamed from: c */
    public int f32537c;

    /* JADX INFO: renamed from: d */
    public Object f32538d;

    /* JADX INFO: renamed from: e */
    public final Looper f32539e;

    /* JADX INFO: renamed from: f */
    public boolean f32540f;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void handleMessage(int i10, Object obj) throws C2226k;
    }

    public C9232i(a aVar, b bVar, AbstractC25712M abstractC25712M, int i10, C0503Q c0503q, Looper looper) {
        this.f32536b = aVar;
        this.f32535a = bVar;
        this.f32539e = looper;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m13037a(boolean z10) {
        notifyAll();
    }

    /* JADX INFO: renamed from: b */
    public final void m13038b() {
        C1255m.m2211y(!this.f32540f);
        this.f32540f = true;
        C9201d c9201d = (C9201d) this.f32536b;
        if (!c9201d.f32278m0 && c9201d.f32274k.getThread().isAlive()) {
            c9201d.f32269h.obtainMessage(14, this).m920b();
        } else {
            C0550x.m1062g("Ignoring messages sent after release.");
            m13037a(false);
        }
    }
}
