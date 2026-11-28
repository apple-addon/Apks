package p258M5;

import androidx.work.C9553b;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.HashSet;
import java.util.UUID;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: M5.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3615C {

    /* JADX INFO: renamed from: a */
    public final UUID f12378a;

    /* JADX INFO: renamed from: b */
    public final b f12379b;

    /* JADX INFO: renamed from: c */
    public final HashSet f12380c;

    /* JADX INFO: renamed from: d */
    public final C9553b f12381d;

    /* JADX INFO: renamed from: e */
    public final C9553b f12382e;

    /* JADX INFO: renamed from: f */
    public final int f12383f;

    /* JADX INFO: renamed from: g */
    public final int f12384g;

    /* JADX INFO: renamed from: h */
    public final C3626e f12385h;

    /* JADX INFO: renamed from: i */
    public final long f12386i;

    /* JADX INFO: renamed from: j */
    public final a f12387j;

    /* JADX INFO: renamed from: k */
    public final long f12388k;

    /* JADX INFO: renamed from: l */
    public final int f12389l;

    /* JADX INFO: renamed from: M5.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f12390a;

        /* JADX INFO: renamed from: b */
        public final long f12391b;

        public a(long j10, long j11) {
            this.f12390a = j10;
            this.f12391b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class.equals(obj.getClass())) {
                a aVar = (a) obj;
                if (aVar.f12390a == this.f12390a && aVar.f12391b == this.f12391b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.f12391b) + (Long.hashCode(this.f12390a) * 31);
        }

        public final String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.f12390a + ", flexIntervalMillis=" + this.f12391b + '}';
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: M5.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(bVarArr);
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

        /* JADX INFO: renamed from: a */
        public final boolean m5627a() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public C3615C(UUID uuid, b state, HashSet hashSet, C9553b outputData, C9553b progress, int i10, int i11, C3626e c3626e, long j10, a aVar, long j11, int i12) {
        C19981l.m26525g(state, "state");
        C19981l.m26525g(outputData, "outputData");
        C19981l.m26525g(progress, "progress");
        this.f12378a = uuid;
        this.f12379b = state;
        this.f12380c = hashSet;
        this.f12381d = outputData;
        this.f12382e = progress;
        this.f12383f = i10;
        this.f12384g = i11;
        this.f12385h = c3626e;
        this.f12386i = j10;
        this.f12387j = aVar;
        this.f12388k = j11;
        this.f12389l = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C3615C.class.equals(obj.getClass())) {
            return false;
        }
        C3615C c3615c = (C3615C) obj;
        if (this.f12383f == c3615c.f12383f && this.f12384g == c3615c.f12384g && this.f12378a.equals(c3615c.f12378a) && this.f12379b == c3615c.f12379b && C19981l.m26521c(this.f12381d, c3615c.f12381d) && this.f12385h.equals(c3615c.f12385h) && this.f12386i == c3615c.f12386i && C19981l.m26521c(this.f12387j, c3615c.f12387j) && this.f12388k == c3615c.f12388k && this.f12389l == c3615c.f12389l && this.f12380c.equals(c3615c.f12380c)) {
            return C19981l.m26521c(this.f12382e, c3615c.f12382e);
        }
        return false;
    }

    public final int hashCode() {
        int iM2292b = C1362h.m2292b((this.f12385h.hashCode() + ((((((this.f12382e.hashCode() + ((this.f12380c.hashCode() + ((this.f12381d.hashCode() + ((this.f12379b.hashCode() + (this.f12378a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31) + this.f12383f) * 31) + this.f12384g) * 31)) * 31, 31, this.f12386i);
        a aVar = this.f12387j;
        return Integer.hashCode(this.f12389l) + C1362h.m2292b((iM2292b + (aVar != null ? aVar.hashCode() : 0)) * 31, 31, this.f12388k);
    }

    public final String toString() {
        return "WorkInfo{id='" + this.f12378a + "', state=" + this.f12379b + ", outputData=" + this.f12381d + ", tags=" + this.f12380c + ", progress=" + this.f12382e + ", runAttemptCount=" + this.f12383f + ", generation=" + this.f12384g + ", constraints=" + this.f12385h + ", initialDelayMillis=" + this.f12386i + ", periodicityInfo=" + this.f12387j + ", nextScheduleTimeMillis=" + this.f12388k + "}, stopReason=" + this.f12389l;
    }
}
