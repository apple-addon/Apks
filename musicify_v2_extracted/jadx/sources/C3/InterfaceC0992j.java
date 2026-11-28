package C3;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: C3.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0992j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f1768a = new Q();

    S createHandler(Looper looper, Handler.Callback callback);

    long elapsedRealtime();
}
