package p419ua;

import com.apple.android.music.playback.renderer.SVAudioRendererObserver;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f76507d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SVAudioRendererObserver f76508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<a> f76509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76510c;

    static {
        c cVar = new c();
        cVar.f76509b = null;
        cVar.f76508a = null;
        cVar.f76510c = 0;
        f76507d = cVar;
    }

    public final synchronized a a() {
        b();
        this.f76509b.size();
        return this.f76509b.get(0);
    }

    public final synchronized void b() {
        int i10;
        ArrayList<a> arrayList;
        if (this.f76509b == null) {
            this.f76509b = new ArrayList<>();
            i10 = 0;
            while (i10 < 2) {
                arrayList = this.f76509b;
                synchronized (this) {
                    try {
                        if (this.f76508a == null) {
                            this.f76508a = new SVAudioRendererObserver();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        this.f76510c++;
        this.f76509b.size();
        return;
        arrayList.add(i10, new a(this.f76508a));
        i10++;
    }
}
