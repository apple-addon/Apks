package nk;

import java.net.Socket;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f66224e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, String str) {
        super(str, true);
        this.f66224e = kVar;
    }

    @Override // mk.a
    public final long a() {
        k kVar = this.f66224e;
        long jNanoTime = System.nanoTime();
        int i10 = 0;
        long j10 = Long.MIN_VALUE;
        g gVar = null;
        int i11 = 0;
        for (g connection : kVar.f66229e) {
            kotlin.jvm.internal.l.f(connection, "connection");
            synchronized (connection) {
                if (kVar.b(connection, jNanoTime) > 0) {
                    i11++;
                } else {
                    i10++;
                    long j11 = jNanoTime - connection.f66218q;
                    if (j11 > j10) {
                        gVar = connection;
                        j10 = j11;
                    }
                    Unit unit = Unit.f62964a;
                }
            }
        }
        long j12 = kVar.f66226b;
        if (j10 < j12 && i10 <= kVar.f66225a) {
            if (i10 > 0) {
                return j12 - j10;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        kotlin.jvm.internal.l.d(gVar);
        synchronized (gVar) {
            if (!gVar.f66217p.isEmpty()) {
                return 0L;
            }
            if (gVar.f66218q + j10 != jNanoTime) {
                return 0L;
            }
            gVar.f66212j = true;
            kVar.f66229e.remove(gVar);
            Socket socket = gVar.f66206d;
            kotlin.jvm.internal.l.d(socket);
            kk.b.e(socket);
            if (kVar.f66229e.isEmpty()) {
                kVar.f66227c.a();
            }
            return 0L;
        }
    }
}
