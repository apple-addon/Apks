package p783nk;

import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mk.C20710c;
import mk.C20711d;
import p195J3.C2446B;
import p721jk.C19580a;
import p739kk.C19958b;
import sk.C23242h;

/* JADX INFO: renamed from: nk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20919k {

    /* JADX INFO: renamed from: a */
    public final int f67888a;

    /* JADX INFO: renamed from: b */
    public final long f67889b;

    /* JADX INFO: renamed from: c */
    public final C20710c f67890c;

    /* JADX INFO: renamed from: d */
    public final C20918j f67891d;

    /* JADX INFO: renamed from: e */
    public final ConcurrentLinkedQueue<C20915g> f67892e;

    public C20919k(C20711d taskRunner, int i10, TimeUnit timeUnit) {
        C19981l.m26525g(taskRunner, "taskRunner");
        C19981l.m26525g(timeUnit, "timeUnit");
        this.f67888a = i10;
        this.f67889b = timeUnit.toNanos(5L);
        this.f67890c = taskRunner.m27277e();
        this.f67891d = new C20918j(this, C2446B.m3847a(new StringBuilder(), C19958b.f64581g, " ConnectionPool"));
        this.f67892e = new ConcurrentLinkedQueue<>();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m27497a(C19580a c19580a, C20913e call, ArrayList arrayList, boolean z10) {
        C19981l.m26525g(call, "call");
        Iterator<C20915g> it = this.f67892e.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            C20915g connection = it.next();
            C19981l.m26524f(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    if (connection.f67871g != null) {
                    }
                    Unit unit = Unit.f64582a;
                }
                if (connection.m27492h(c19580a, arrayList)) {
                    call.m27476a(connection);
                    return true;
                }
                Unit unit2 = Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m27498b(C20915g c20915g, long j10) {
        byte[] bArr = C19958b.f64575a;
        ArrayList arrayList = c20915g.f67880p;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                String message = "A connection to " + c20915g.f67866b.f62911a.f62922i + " was leaked. Did you forget to close a response body?";
                C23242h c23242h = C23242h.f77556a;
                C23242h c23242h2 = C23242h.f77556a;
                Throwable th2 = ((C20913e.b) reference).f67864a;
                c23242h2.getClass();
                C19981l.m26525g(message, "message");
                if (th2 == null) {
                    message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
                }
                C23242h.m29543g(5, message, th2);
                arrayList.remove(i10);
                c20915g.f67874j = true;
                if (arrayList.isEmpty()) {
                    c20915g.f67881q = j10 - this.f67889b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
