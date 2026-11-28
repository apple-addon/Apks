package J4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: renamed from: J4.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1483x extends B {

    /* JADX INFO: renamed from: J4.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends B.a {
    }

    @Override // J4.B
    public final B.b d(Context context, w4 w4Var, Bundle bundle, Looper looper, C1389e c1389e) {
        if (!w4Var.f9097a.B()) {
            return new C1488y(context, this, w4Var, bundle, looper);
        }
        c1389e.getClass();
        return new A(context, this, w4Var, bundle, looper, c1389e);
    }
}
