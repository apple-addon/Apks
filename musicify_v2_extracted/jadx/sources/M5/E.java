package M5;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p042bi.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f12240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U5.z f12241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<String> f12242c;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<B extends a<B, ?>, W extends E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UUID f12243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public U5.z f12244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Set<String> f12245c;

        public a(Class<? extends androidx.work.c> workerClass) {
            kotlin.jvm.internal.l.g(workerClass, "workerClass");
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.l.f(uuidRandomUUID, "randomUUID(...)");
            this.f12243a = uuidRandomUUID;
            String string = this.f12243a.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            this.f12244b = new U5.z(string, (C.b) null, workerClass.getName(), (String) null, (androidx.work.b) null, (androidx.work.b) null, 0L, 0L, 0L, (C1645e) null, 0, (EnumC1641a) null, 0L, 0L, 0L, 0L, false, (A) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
            this.f12245c = L.t(workerClass.getName());
        }

        public final W a() {
            W w = (W) b();
            C1645e c1645e = this.f12244b.f22178j;
            boolean z10 = c1645e.a() || c1645e.f12259e || c1645e.f12257c || c1645e.f12258d;
            U5.z zVar = this.f12244b;
            if (zVar.f22184q) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (zVar.f22175g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String str = zVar.f22190x;
            if (str == null) {
                List listA0 = Gj.A.a0(zVar.f22171c, new String[]{"."}, 6);
                String strQ0 = listA0.size() == 1 ? (String) listA0.get(0) : (String) p042bi.v.l0(listA0);
                if (strQ0.length() > 127) {
                    strQ0 = Gj.B.q0(127, strQ0);
                }
                zVar.f22190x = strQ0;
            } else if (str.length() > 127) {
                this.f12244b.f22190x = Gj.B.q0(127, str);
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            kotlin.jvm.internal.l.f(uuidRandomUUID, "randomUUID(...)");
            this.f12243a = uuidRandomUUID;
            String string = uuidRandomUUID.toString();
            kotlin.jvm.internal.l.f(string, "toString(...)");
            U5.z other = this.f12244b;
            kotlin.jvm.internal.l.g(other, "other");
            this.f12244b = new U5.z(string, other.f22170b, other.f22171c, other.f22172d, new androidx.work.b(other.f22173e), new androidx.work.b(other.f22174f), other.f22175g, other.f22176h, other.f22177i, new C1645e(other.f22178j), other.f22179k, other.l, other.f22180m, other.f22181n, other.f22182o, other.f22183p, other.f22184q, other.f22185r, other.f22186s, other.f22188u, other.f22189v, other.w, other.f22190x, other.f22191y, 524288);
            return w;
        }

        public abstract W b();

        public abstract B c();

        public final B d(long j10, TimeUnit timeUnit) {
            kotlin.jvm.internal.l.g(timeUnit, "timeUnit");
            this.f12244b.f22175g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f12244b.f22175g) {
                return (B) c();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }
    }

    public E(UUID id2, U5.z workSpec, Set<String> tags) {
        kotlin.jvm.internal.l.g(id2, "id");
        kotlin.jvm.internal.l.g(workSpec, "workSpec");
        kotlin.jvm.internal.l.g(tags, "tags");
        this.f12240a = id2;
        this.f12241b = workSpec;
        this.f12242c = tags;
    }
}
