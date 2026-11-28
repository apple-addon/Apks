package p753lh;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;

/* JADX INFO: renamed from: lh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20389a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C20396h f66123a = new C20396h();

    /* JADX INFO: renamed from: b */
    public final C20390b f66124b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f66125c;

    public RunnableC20389a(C20390b c20390b) {
        this.f66124b = c20390b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C20395g c20395gM26876b;
        while (true) {
            try {
                try {
                    C20396h c20396h = this.f66123a;
                    synchronized (c20396h) {
                        try {
                            if (c20396h.f66159a == null) {
                                c20396h.wait(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                            }
                            c20395gM26876b = c20396h.m26876b();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (c20395gM26876b == null) {
                        synchronized (this) {
                            c20395gM26876b = this.f66123a.m26876b();
                            if (c20395gM26876b == null) {
                                this.f66125c = false;
                                this.f66125c = false;
                                return;
                            }
                        }
                    }
                    this.f66124b.m26864c(c20395gM26876b);
                } catch (Throwable th3) {
                    this.f66125c = false;
                    throw th3;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().getName();
                this.f66125c = false;
                return;
            }
        }
    }
}
