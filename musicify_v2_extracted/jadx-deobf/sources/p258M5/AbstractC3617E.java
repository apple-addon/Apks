package p258M5;

import androidx.work.AbstractC9554c;
import androidx.work.C9553b;
import bi.C10060L;
import bi.C10083v;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p424U5.C6665z;

/* JADX INFO: renamed from: M5.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3617E {

    /* JADX INFO: renamed from: a */
    public final UUID f12392a;

    /* JADX INFO: renamed from: b */
    public final C6665z f12393b;

    /* JADX INFO: renamed from: c */
    public final Set<String> f12394c;

    /* JADX INFO: renamed from: M5.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<B extends a<B, ?>, W extends AbstractC3617E> {

        /* JADX INFO: renamed from: a */
        public UUID f12395a;

        /* JADX INFO: renamed from: b */
        public C6665z f12396b;

        /* JADX INFO: renamed from: c */
        public final Set<String> f12397c;

        public a(Class<? extends AbstractC9554c> workerClass) {
            C19981l.m26525g(workerClass, "workerClass");
            UUID uuidRandomUUID = UUID.randomUUID();
            C19981l.m26524f(uuidRandomUUID, "randomUUID(...)");
            this.f12395a = uuidRandomUUID;
            String string = this.f12395a.toString();
            C19981l.m26524f(string, "toString(...)");
            this.f12396b = new C6665z(string, (C3615C.b) null, workerClass.getName(), (String) null, (C9553b) null, (C9553b) null, 0L, 0L, 0L, (C3626e) null, 0, (EnumC3622a) null, 0L, 0L, 0L, 0L, false, (EnumC3613A) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
            this.f12397c = C10060L.m14337t(workerClass.getName());
        }

        /* JADX INFO: renamed from: a */
        public final W m5630a() {
            W w = (W) mo5625b();
            C3626e c3626e = this.f12396b.f22461j;
            boolean z10 = c3626e.m5639a() || c3626e.f12411e || c3626e.f12409c || c3626e.f12410d;
            C6665z c6665z = this.f12396b;
            if (c6665z.f22468q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (c6665z.f22458g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String str = c6665z.f22475x;
            if (str == null) {
                List listM2870a0 = C1708A.m2870a0(c6665z.f22454c, new String[]{"."}, 6);
                String strM2886q0 = listM2870a0.size() == 1 ? (String) listM2870a0.get(0) : (String) C10083v.m14456l0(listM2870a0);
                if (strM2886q0.length() > 127) {
                    strM2886q0 = C1709B.m2886q0(127, strM2886q0);
                }
                c6665z.f22475x = strM2886q0;
            } else if (str.length() > 127) {
                this.f12396b.f22475x = C1709B.m2886q0(127, str);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            C19981l.m26524f(uuidRandomUUID, "randomUUID(...)");
            this.f12395a = uuidRandomUUID;
            String string = uuidRandomUUID.toString();
            C19981l.m26524f(string, "toString(...)");
            C6665z other = this.f12396b;
            C19981l.m26525g(other, "other");
            this.f12396b = new C6665z(string, other.f22453b, other.f22454c, other.f22455d, new C9553b(other.f22456e), new C9553b(other.f22457f), other.f22458g, other.f22459h, other.f22460i, new C3626e(other.f22461j), other.f22462k, other.f22463l, other.f22464m, other.f22465n, other.f22466o, other.f22467p, other.f22468q, other.f22469r, other.f22470s, other.f22472u, other.f22473v, other.f22474w, other.f22475x, other.f22476y, 524288);
            return w;
        }

        /* JADX INFO: renamed from: b */
        public abstract W mo5625b();

        /* JADX INFO: renamed from: c */
        public abstract B mo5626c();

        /* JADX INFO: renamed from: d */
        public final B m5631d(long j10, TimeUnit timeUnit) {
            C19981l.m26525g(timeUnit, "timeUnit");
            this.f12396b.f22458g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f12396b.f22458g) {
                return (B) mo5626c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }
    }

    public AbstractC3617E(UUID id2, C6665z workSpec, Set<String> tags) {
        C19981l.m26525g(id2, "id");
        C19981l.m26525g(workSpec, "workSpec");
        C19981l.m26525g(tags, "tags");
        this.f12392a = id2;
        this.f12393b = workSpec;
        this.f12394c = tags;
    }
}
