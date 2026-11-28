package p049c3;

import K2.C1574b;
import K2.d0;
import K2.o0;
import androidx.glance.appwidget.protobuf.A;
import androidx.glance.appwidget.protobuf.AbstractC2889l;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.logging.Logger;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements d0<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f36559a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f36560b;

    static {
        f fVarU = f.u();
        kotlin.jvm.internal.l.f(fVarU, "getDefaultInstance(...)");
        f36560b = fVarU;
    }

    @Override // K2.d0
    public final Unit a(Object obj, o0 o0Var) throws IOException {
        f fVar = (f) obj;
        fVar.getClass();
        int iE = fVar.e(null);
        Logger logger = AbstractC2889l.f31335b;
        if (iE > 4096) {
            iE = 4096;
        }
        AbstractC2889l.d dVar = new AbstractC2889l.d(o0Var, iE);
        fVar.b(dVar);
        if (dVar.f31340f > 0) {
            dVar.I();
        }
        return Unit.f62964a;
    }

    @Override // K2.d0
    public final f b() {
        return f36560b;
    }

    @Override // K2.d0
    public final Object c(FileInputStream fileInputStream) throws C1574b {
        try {
            return f.x(fileInputStream);
        } catch (A e10) {
            throw new C1574b("Cannot read proto.", e10);
        }
    }
}
