package J4;

import J4.B;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D<T extends B> extends Zf.b<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f8025h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public T f8026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8027k;

    public D(Looper looper) {
        this.f8025h = new Handler(looper);
    }
}
