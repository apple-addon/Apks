package Re;

import android.database.sqlite.SQLiteDatabase;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c4 f17807a;

    public d4(c4 c4Var, E5.b bVar) {
        this.f17807a = c4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c4 c4Var = this.f17807a;
        c4Var.k().g();
        c4Var.l = new C0(c4Var);
        C1956o c1956o = new C1956o(c4Var);
        c1956o.n();
        c4Var.f17760c = c1956o;
        C1931j c1931jY = c4Var.Y();
        G0 g10 = c4Var.f17756a;
        C5538m.h(g10);
        c1931jY.f17898d = g10;
        C1984t3 c1984t3 = new C1984t3(c4Var);
        c1984t3.n();
        c4Var.f17773j = c1984t3;
        s4 s4Var = new s4(c4Var);
        s4Var.n();
        c4Var.f17766f = s4Var;
        A2 a10 = new A2(c4Var);
        a10.n();
        c4Var.f17770h = a10;
        Q3 q10 = new Q3(c4Var);
        q10.n();
        c4Var.f17764e = q10;
        c4Var.f17762d = new C1991v0(c4Var);
        if (c4Var.f17749T != c4Var.f17750U) {
            C1947m0 c1947m0J = c4Var.j();
            c1947m0J.f17991f.c("Not all upload components initialized", Integer.valueOf(c4Var.f17749T), Integer.valueOf(c4Var.f17750U));
        }
        c4Var.f17779y.set(true);
        c4Var.k().g();
        C1956o c1956o2 = c4Var.f17760c;
        c4.t(c1956o2);
        c1956o2.y0();
        C1956o c1956o3 = c4Var.f17760c;
        c4.t(c1956o3);
        c1956o3.g();
        c1956o3.m();
        if (c1956o3.U()) {
            S<Long> s10 = I.f17401t0;
            if (s10.a(null).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseP = c1956o3.p();
                c1956o3.f18141a.f17572H.getClass();
                int iDelete = sQLiteDatabaseP.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(s10.a(null))});
                if (iDelete > 0) {
                    C1947m0 c1947m0J2 = c1956o3.j();
                    c1947m0J2.f17987H.a(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                }
            }
        }
        if (c4Var.f17773j.f18134h.a() == 0) {
            C2006y0 c2006y0 = c4Var.f17773j.f18134h;
            c4Var.b().getClass();
            c2006y0.b(System.currentTimeMillis());
        }
        c4Var.K();
    }
}
