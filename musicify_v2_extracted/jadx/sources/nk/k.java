package nk;

import J3.B;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import jk.C5162a;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f66225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f66226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mk.c f66227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f66228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedQueue<g> f66229e;

    public k(mk.d taskRunner, int i10, TimeUnit timeUnit) {
        kotlin.jvm.internal.l.g(taskRunner, "taskRunner");
        kotlin.jvm.internal.l.g(timeUnit, "timeUnit");
        this.f66225a = i10;
        this.f66226b = timeUnit.toNanos(5L);
        this.f66227c = taskRunner.e();
        this.f66228d = new j(this, B.a(new StringBuilder(), kk.b.f62963g, " ConnectionPool"));
        this.f66229e = new ConcurrentLinkedQueue<>();
    }

    public final boolean a(C5162a c5162a, e call, ArrayList arrayList, boolean z10) {
        kotlin.jvm.internal.l.g(call, "call");
        Iterator<g> it = this.f66229e.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            g connection = it.next();
            kotlin.jvm.internal.l.f(connection, "connection");
            synchronized (connection) {
                if (z10) {
                    if (connection.f66209g != null) {
                    }
                    Unit unit = Unit.f62964a;
                }
                if (connection.h(c5162a, arrayList)) {
                    call.a(connection);
                    return true;
                }
                Unit unit2 = Unit.f62964a;
            }
        }
    }

    public final int b(g gVar, long j10) {
        byte[] bArr = kk.b.f62957a;
        ArrayList arrayList = gVar.f66217p;
        int i10 = 0;
        while (i10 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i10);
            if (reference.get() != null) {
                i10++;
            } else {
                String message = "A connection to " + gVar.f66204b.f61320a.f61331i + " was leaked. Did you forget to close a response body?";
                sk.h hVar = sk.h.f75819a;
                sk.h hVar2 = sk.h.f75819a;
                Throwable th2 = ((e.b) reference).f66202a;
                hVar2.getClass();
                kotlin.jvm.internal.l.g(message, "message");
                if (th2 == null) {
                    message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
                }
                sk.h.g(5, message, th2);
                arrayList.remove(i10);
                gVar.f66212j = true;
                if (arrayList.isEmpty()) {
                    gVar.f66218q = j10 - this.f66226b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }
}
