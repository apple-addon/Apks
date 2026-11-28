package p245le;

import android.os.Looper;
import p283ne.C5538m;

/* JADX INFO: renamed from: le.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5404i {
    public static C5403h a(Looper looper, Object obj, String str) {
        C5538m.i(obj, "Listener must not be null");
        C5538m.i(looper, "Looper must not be null");
        return new C5403h(looper, obj, str);
    }
}
