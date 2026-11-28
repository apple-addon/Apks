package p248lh;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f64478a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f64479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f64480c;

    public a(b bVar) {
        this.f64479b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVarB;
        while (true) {
            try {
                try {
                    h hVar = this.f64478a;
                    synchronized (hVar) {
                        try {
                            if (hVar.f64513a == null) {
                                hVar.wait(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                            }
                            gVarB = hVar.b();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (gVarB == null) {
                        synchronized (this) {
                            gVarB = this.f64478a.b();
                            if (gVarB == null) {
                                this.f64480c = false;
                                this.f64480c = false;
                                return;
                            }
                        }
                    }
                    this.f64479b.c(gVarB);
                } catch (Throwable th3) {
                    this.f64480c = false;
                    throw th3;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().getName();
                this.f64480c = false;
                return;
            }
        }
    }
}
