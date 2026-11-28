package M5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends E {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends E.a<a, B> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class<? extends androidx.work.c> cls, long j10, TimeUnit repeatIntervalTimeUnit) {
            super(cls);
            kotlin.jvm.internal.l.g(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            U5.z zVar = this.f12244b;
            long millis = repeatIntervalTimeUnit.toMillis(j10);
            zVar.getClass();
            if (millis < 900000) {
                r.a().getClass();
            }
            long j11 = millis < 900000 ? 900000L : millis;
            long j12 = millis < 900000 ? 900000L : millis;
            if (j11 < 900000) {
                r.a().getClass();
            }
            zVar.f22176h = j11 >= 900000 ? j11 : 900000L;
            if (j12 < 300000) {
                r.a().getClass();
            }
            if (j12 > zVar.f22176h) {
                r.a().getClass();
            }
            zVar.f22177i = p425ui.j.j(j12, 300000L, zVar.f22176h);
        }

        @Override // M5.E.a
        public final E b() {
            U5.z zVar = this.f12244b;
            if (zVar.f22184q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new B(this.f12243a, zVar, this.f12245c);
        }

        @Override // M5.E.a
        public final E.a c() {
            return this;
        }
    }
}
