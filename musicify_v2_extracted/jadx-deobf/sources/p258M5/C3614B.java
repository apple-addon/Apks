package p258M5;

import androidx.work.AbstractC9554c;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p424U5.C6665z;
import p902ui.C23539j;

/* JADX INFO: renamed from: M5.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3614B extends AbstractC3617E {

    /* JADX INFO: renamed from: M5.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3617E.a<a, C3614B> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends AbstractC9554c> cls, long j10, TimeUnit repeatIntervalTimeUnit) {
            super(cls);
            C19981l.m26525g(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            C6665z c6665z = this.f12396b;
            long millis = repeatIntervalTimeUnit.toMillis(j10);
            c6665z.getClass();
            if (millis < 900000) {
                AbstractC3639r.m5643a().getClass();
            }
            long j11 = millis < 900000 ? 900000L : millis;
            long j12 = millis < 900000 ? 900000L : millis;
            if (j11 < 900000) {
                AbstractC3639r.m5643a().getClass();
            }
            c6665z.f22459h = j11 >= 900000 ? j11 : 900000L;
            if (j12 < 300000) {
                AbstractC3639r.m5643a().getClass();
            }
            if (j12 > c6665z.f22459h) {
                AbstractC3639r.m5643a().getClass();
            }
            c6665z.f22460i = C23539j.m29862j(j12, 300000L, c6665z.f22459h);
        }

        @Override // p258M5.AbstractC3617E.a
        /* JADX INFO: renamed from: b */
        public final AbstractC3617E mo5625b() {
            C6665z c6665z = this.f12396b;
            if (c6665z.f22468q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new C3614B(this.f12395a, c6665z, this.f12397c);
        }

        @Override // p258M5.AbstractC3617E.a
        /* JADX INFO: renamed from: c */
        public final AbstractC3617E.a mo5626c() {
            return this;
        }
    }
}
