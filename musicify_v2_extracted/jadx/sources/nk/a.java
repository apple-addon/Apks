package nk;

import java.io.IOException;
import jk.D;
import jk.v;
import jk.y;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f66152a = new a();

    @Override // jk.v
    public final D a(ok.f fVar) throws IOException {
        e eVar = fVar.f67434a;
        eVar.getClass();
        synchronized (eVar) {
            if (!eVar.f66198y) {
                throw new IllegalStateException("released");
            }
            if (eVar.f66197x) {
                throw new IllegalStateException("Check failed.");
            }
            if (eVar.l) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f62964a;
        }
        d dVar = eVar.f66194h;
        kotlin.jvm.internal.l.d(dVar);
        y client = eVar.f66187a;
        kotlin.jvm.internal.l.g(client, "client");
        try {
            c cVar = new c(eVar, eVar.f66190d, dVar, dVar.a(fVar.f67439f, fVar.f67440g, fVar.f67441h, client.f61513f, !kotlin.jvm.internal.l.c(fVar.f67438e.f61279b, "GET")).j(client, fVar));
            eVar.f66196k = cVar;
            eVar.f66185L = cVar;
            synchronized (eVar) {
                eVar.l = true;
                eVar.f66197x = true;
            }
            if (eVar.f66184H) {
                throw new IOException("Canceled");
            }
            return ok.f.e(fVar, 0, cVar, null, 0, 0, 0, 61).b(fVar.f67438e);
        } catch (IOException e10) {
            dVar.c(e10);
            throw new l(e10);
        } catch (l e11) {
            dVar.c(e11.f66231b);
            throw e11;
        }
    }
}
