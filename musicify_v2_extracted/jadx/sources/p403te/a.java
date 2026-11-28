package p403te;

import Ie.k;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f76247a;

    public a(Looper looper) {
        this.f76247a = new k(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f76247a.post(runnable);
    }
}
