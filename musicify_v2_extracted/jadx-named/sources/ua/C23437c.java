package ua;

import com.apple.android.music.playback.renderer.SVAudioRendererObserver;
import java.util.ArrayList;

/* JADX INFO: renamed from: ua.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23437c {

    /* JADX INFO: renamed from: d */
    public static final C23437c f78255d;

    /* JADX INFO: renamed from: a */
    public SVAudioRendererObserver f78256a;

    /* JADX INFO: renamed from: b */
    public ArrayList<C23435a> f78257b;

    /* JADX INFO: renamed from: c */
    public int f78258c;

    static {
        C23437c c23437c = new C23437c();
        c23437c.f78257b = null;
        c23437c.f78256a = null;
        c23437c.f78258c = 0;
        f78255d = c23437c;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C23435a m29724a() {
        m29725b();
        this.f78257b.size();
        return this.f78257b.get(0);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m29725b() {
        int i10;
        ArrayList<C23435a> arrayList;
        if (this.f78257b == null) {
            this.f78257b = new ArrayList<>();
            i10 = 0;
            while (i10 < 2) {
                arrayList = this.f78257b;
                synchronized (this) {
                    try {
                        if (this.f78256a == null) {
                            this.f78256a = new SVAudioRendererObserver();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        this.f78258c++;
        this.f78257b.size();
        return;
        arrayList.add(i10, new C23435a(this.f78256a));
        i10++;
    }
}
