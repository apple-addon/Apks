package Oa;

import android.os.Process;
import androidx.fragment.app.ActivityC2871t;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14909b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f14908a = i10;
        this.f14909b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.f14908a) {
            case 0:
                o.a((ActivityC2871t) this.f14909b);
                break;
            default:
                Process.setThreadPriority(0);
                ((Runnable) this.f14909b).run();
                break;
        }
    }
}
