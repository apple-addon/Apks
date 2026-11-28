package p783nk;

import java.net.Socket;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mk.AbstractC20708a;
import p739kk.C19958b;

/* JADX INFO: renamed from: nk.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20918j extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C20919k f67887e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20918j(C20919k c20919k, String str) {
        super(str, true);
        this.f67887e = c20919k;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        C20919k c20919k = this.f67887e;
        long jNanoTime = System.nanoTime();
        int i10 = 0;
        long j10 = Long.MIN_VALUE;
        C20915g c20915g = null;
        int i11 = 0;
        for (C20915g connection : c20919k.f67892e) {
            C19981l.m26524f(connection, "connection");
            synchronized (connection) {
                if (c20919k.m27498b(connection, jNanoTime) > 0) {
                    i11++;
                } else {
                    i10++;
                    long j11 = jNanoTime - connection.f67881q;
                    if (j11 > j10) {
                        c20915g = connection;
                        j10 = j11;
                    }
                    Unit unit = Unit.f64582a;
                }
            }
        }
        long j12 = c20919k.f67889b;
        if (j10 < j12 && i10 <= c20919k.f67888a) {
            if (i10 > 0) {
                return j12 - j10;
            }
            if (i11 > 0) {
                return j12;
            }
            return -1L;
        }
        C19981l.m26522d(c20915g);
        synchronized (c20915g) {
            if (!c20915g.f67880p.isEmpty()) {
                return 0L;
            }
            if (c20915g.f67881q + j10 != jNanoTime) {
                return 0L;
            }
            c20915g.f67874j = true;
            c20919k.f67892e.remove(c20915g);
            Socket socket = c20915g.f67868d;
            C19981l.m26522d(socket);
            C19958b.m26463e(socket);
            if (c20919k.f67892e.isEmpty()) {
                c20919k.f67890c.m27268a();
            }
            return 0L;
        }
    }
}
