package O3;

import C3.C1005x;
import C3.d0;
import android.content.Context;
import android.os.Build;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14474a;

    public i(Context context) {
        this.f14474a = context;
    }

    @Override // O3.o.b
    public final o a(o.a aVar) throws IOException {
        Context context;
        if (Build.VERSION.SDK_INT < 31 && ((context = this.f14474a) == null || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new A.a().a(aVar);
        }
        int iH = p509z3.A.h(aVar.f14482c.f86915o);
        C1005x.f("Creating an asynchronous MediaCodec adapter for track type " + d0.D(iH));
        e.a aVar2 = new e.a(new c(iH), new d(iH));
        aVar2.f14443c = true;
        return aVar2.a(aVar);
    }
}
