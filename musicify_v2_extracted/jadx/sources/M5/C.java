package M5;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f12227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f12228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f12229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.b f12230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.work.b f12231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1645e f12234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f12235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f12236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f12237k;
    public final int l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f12238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12239b;

        public a(long j10, long j11) {
            this.f12238a = j10;
            this.f12239b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class.equals(obj.getClass())) {
                a aVar = (a) obj;
                if (aVar.f12238a == this.f12238a && aVar.f12239b == this.f12239b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.f12239b) + (Long.hashCode(this.f12238a) * 31);
        }

        public final String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.f12238a + ", flexIntervalMillis=" + this.f12239b + '}';
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b BLOCKED;
        public static final b CANCELLED;
        public static final b ENQUEUED;
        public static final b FAILED;
        public static final b RUNNING;
        public static final b SUCCEEDED;

        static {
            b bVar = new b("ENQUEUED", 0);
            ENQUEUED = bVar;
            b bVar2 = new b("RUNNING", 1);
            RUNNING = bVar2;
            b bVar3 = new b("SUCCEEDED", 2);
            SUCCEEDED = bVar3;
            b bVar4 = new b("FAILED", 3);
            FAILED = bVar4;
            b bVar5 = new b("BLOCKED", 4);
            BLOCKED = bVar5;
            b bVar6 = new b("CANCELLED", 5);
            CANCELLED = bVar6;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final boolean a() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public C(UUID uuid, b state, HashSet hashSet, androidx.work.b outputData, androidx.work.b progress, int i10, int i11, C1645e c1645e, long j10, a aVar, long j11, int i12) {
        kotlin.jvm.internal.l.g(state, "state");
        kotlin.jvm.internal.l.g(outputData, "outputData");
        kotlin.jvm.internal.l.g(progress, "progress");
        this.f12227a = uuid;
        this.f12228b = state;
        this.f12229c = hashSet;
        this.f12230d = outputData;
        this.f12231e = progress;
        this.f12232f = i10;
        this.f12233g = i11;
        this.f12234h = c1645e;
        this.f12235i = j10;
        this.f12236j = aVar;
        this.f12237k = j11;
        this.l = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C.class.equals(obj.getClass())) {
            return false;
        }
        C c10 = (C) obj;
        if (this.f12232f == c10.f12232f && this.f12233g == c10.f12233g && this.f12227a.equals(c10.f12227a) && this.f12228b == c10.f12228b && kotlin.jvm.internal.l.c(this.f12230d, c10.f12230d) && this.f12234h.equals(c10.f12234h) && this.f12235i == c10.f12235i && kotlin.jvm.internal.l.c(this.f12236j, c10.f12236j) && this.f12237k == c10.f12237k && this.l == c10.l && this.f12229c.equals(c10.f12229c)) {
            return kotlin.jvm.internal.l.c(this.f12231e, c10.f12231e);
        }
        return false;
    }

    public final int hashCode() {
        int iB = F9.h.b((this.f12234h.hashCode() + ((((((this.f12231e.hashCode() + ((this.f12229c.hashCode() + ((this.f12230d.hashCode() + ((this.f12228b.hashCode() + (this.f12227a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f12232f) * 31) + this.f12233g) * 31)) * 31, 31, this.f12235i);
        a aVar = this.f12236j;
        return Integer.hashCode(this.l) + F9.h.b((iB + (aVar != null ? aVar.hashCode() : 0)) * 31, 31, this.f12237k);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f12227a + "', state=" + this.f12228b + ", outputData=" + this.f12230d + ", tags=" + this.f12229c + ", progress=" + this.f12231e + ", runAttemptCount=" + this.f12232f + ", generation=" + this.f12233g + ", constraints=" + this.f12234h + ", initialDelayMillis=" + this.f12235i + ", periodicityInfo=" + this.f12236j + ", nextScheduleTimeMillis=" + this.f12237k + "}, stopReason=" + this.l;
    }
}
