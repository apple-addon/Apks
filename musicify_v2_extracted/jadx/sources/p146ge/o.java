package p146ge;

import G.b;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import p082de.C4929h;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f58792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f58793b;

    public o(q qVar, r rVar) {
        this.f58792a = rVar;
        Objects.requireNonNull(qVar);
        this.f58793b = qVar;
    }

    @Override // p146ge.r
    public void a(String str, long j10, int i10, b bVar, long j11, long j12) {
        r rVar = (r) this.f58792a;
        if (rVar != null) {
            if (i10 == 2001) {
                q qVar = (q) this.f58793b;
                qVar.f58823a.c("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", Integer.valueOf(qVar.f58799i));
                Iterator it = qVar.f58798h.f56751a.f56840j.iterator();
                while (it.hasNext()) {
                    ((C4929h.a) it.next()).zzh();
                }
                i10 = 2001;
            }
            rVar.a(str, j10, i10, bVar, j11, j12);
        }
    }

    @Override // p146ge.r
    public void b(String str, long j10, long j11, long j12) {
        r rVar = (r) this.f58792a;
        if (rVar != null) {
            rVar.b(str, j10, j11, j12);
        }
    }

    public o(l lVar) {
        this.f58792a = lVar;
        this.f58793b = new ConcurrentHashMap();
    }
}
