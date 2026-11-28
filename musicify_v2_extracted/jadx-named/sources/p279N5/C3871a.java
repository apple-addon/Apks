package p279N5;

import androidx.room.AbstractC9504w;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: N5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3871a extends AbstractC9504w.b {

    /* JADX INFO: renamed from: a */
    public final C0558f f13183a;

    public C3871a(C0558f clock) {
        C19981l.m26525g(clock, "clock");
        this.f13183a = clock;
    }

    @Override // androidx.room.AbstractC9504w.b
    /* JADX INFO: renamed from: a */
    public final void mo5955a(InterfaceC21518b db2) {
        C19981l.m26525g(db2, "db");
        db2.mo28210D();
        try {
            StringBuilder sb2 = new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < ");
            this.f13183a.getClass();
            sb2.append(System.currentTimeMillis() - C3849D.f13148a);
            sb2.append(" AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            db2.mo28212F(sb2.toString());
            db2.mo28214K();
        } finally {
            db2.mo28217Q();
        }
    }
}
