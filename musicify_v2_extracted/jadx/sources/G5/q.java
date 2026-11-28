package G5;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K5.a f5058b;

    public q() {
        this.f5058b = Build.VERSION.SDK_INT >= 34 ? K5.b.f10688a : K5.c.f10689a;
        p042bi.o.p(1, 2, 4, 8, 16, 32, 64, 128);
    }

    @Override // G5.p
    public final o a(Context context) {
        return (Build.VERSION.SDK_INT >= 34 ? K5.f.f10691a : K5.e.f10690a).a(context, this.f5058b);
    }
}
