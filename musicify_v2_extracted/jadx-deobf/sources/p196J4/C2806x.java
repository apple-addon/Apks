package p196J4;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: renamed from: J4.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2806x extends C2544B {

    /* JADX INFO: renamed from: J4.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends C2544B.a {
    }

    @Override // p196J4.C2544B
    /* JADX INFO: renamed from: d */
    public final C2544B.b mo4102d(Context context, C2805w4 c2805w4, Bundle bundle, Looper looper, C2692e c2692e) {
        if (!c2805w4.f9207a.mo4659B()) {
            return new C2812y(context, this, c2805w4, bundle, looper);
        }
        c2692e.getClass();
        return new C2539A(context, this, c2805w4, bundle, looper, c2692e);
    }
}
