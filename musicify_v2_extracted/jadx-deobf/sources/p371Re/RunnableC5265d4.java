package p371Re;

import android.database.sqlite.SQLiteDatabase;
import ne.C20856m;
import p093E5.C1000b;

/* JADX INFO: renamed from: Re.d4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5265d4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5259c4 f18038a;

    public RunnableC5265d4(C5259c4 c5259c4, C1000b c1000b) {
        this.f18038a = c5259c4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5259c4 c5259c4 = this.f18038a;
        c5259c4.mo7590k().mo7517g();
        c5259c4.f18007l = new C5124C0(c5259c4);
        C5326o c5326o = new C5326o(c5259c4);
        c5326o.m7640n();
        c5259c4.f17990c = c5326o;
        C5296j c5296jM7683Y = c5259c4.m7683Y();
        C5144G0 c5144g0 = c5259c4.f17986a;
        C20856m.m27427h(c5144g0);
        c5296jM7683Y.f18130d = c5144g0;
        C5360t3 c5360t3 = new C5360t3(c5259c4);
        c5360t3.m7640n();
        c5259c4.f18003j = c5360t3;
        C5355s4 c5355s4 = new C5355s4(c5259c4);
        c5355s4.m7640n();
        c5259c4.f17996f = c5355s4;
        C5116A2 c5116a2 = new C5116A2(c5259c4);
        c5116a2.m7640n();
        c5259c4.f18000h = c5116a2;
        C5197Q3 c5197q3 = new C5197Q3(c5259c4);
        c5197q3.m7640n();
        c5259c4.f17994e = c5197q3;
        c5259c4.f17992d = new C5369v0(c5259c4);
        if (c5259c4.f17979T != c5259c4.f17980U) {
            C5315m0 c5315m0Mo7589j = c5259c4.mo7589j();
            c5315m0Mo7589j.f18224f.m7869c("Not all upload components initialized", Integer.valueOf(c5259c4.f17979T), Integer.valueOf(c5259c4.f17980U));
        }
        c5259c4.f18010y.set(true);
        c5259c4.mo7590k().mo7517g();
        C5326o c5326o2 = c5259c4.f17990c;
        C5259c4.m7656t(c5326o2);
        c5326o2.m7864y0();
        C5326o c5326o3 = c5259c4.f17990c;
        C5259c4.m7656t(c5326o3);
        c5326o3.mo7517g();
        c5326o3.m7639m();
        if (c5326o3.m7825U()) {
            C5202S<Long> c5202s = C5153I.f17623t0;
            if (c5202s.m7600a(null).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseM7845p = c5326o3.m7845p();
                c5326o3.f18376a.f17800H.getClass();
                int iDelete = sQLiteDatabaseM7845p.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(c5202s.m7600a(null))});
                if (iDelete > 0) {
                    C5315m0 c5315m0Mo7589j2 = c5326o3.mo7589j();
                    c5315m0Mo7589j2.f18220H.m7867a(Integer.valueOf(iDelete), "Deleted stale trigger uris. rowsDeleted");
                }
            }
        }
        if (c5259c4.f18003j.f18369h.m7999a() == 0) {
            C5386y0 c5386y0 = c5259c4.f18003j.f18369h;
            c5259c4.mo7586b().getClass();
            c5386y0.m8000b(System.currentTimeMillis());
        }
        c5259c4.m7669K();
    }
}
