package Z2;

import Nj.C1699g;
import Uj.C2505d;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {
    @SuppressLint({"VisibleForTests"})
    public static final void a(BroadcastReceiver broadcastReceiver, Nj.C c10, p308oi.p pVar) {
        if (W.f27690a.get()) {
            throw new IllegalStateException("goAsync must never be called when the AsyncRequestWorker is meant to be used");
        }
        C2505d c2505dA = Nj.H.a(c10);
        C1699g.c(c2505dA, null, null, new J(c2505dA, broadcastReceiver.goAsync(), pVar, null), 3);
    }
}
