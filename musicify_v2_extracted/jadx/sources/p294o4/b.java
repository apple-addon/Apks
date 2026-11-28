package p294o4;

import C3.d0;
import F3.m;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f66840a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f66841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f66842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f66843c;

        public a(int i10, long j10, long j11) {
            m.n(j10 < j11);
            this.f66841a = j10;
            this.f66842b = j11;
            this.f66843c = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f66841a == aVar.f66841a && this.f66842b == aVar.f66842b && this.f66843c == aVar.f66843c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f66841a), Long.valueOf(this.f66842b), Integer.valueOf(this.f66843c));
        }

        public final String toString() {
            int i10 = d0.f1720a;
            Locale locale = Locale.US;
            return "Segment: startTimeMs=" + this.f66841a + ", endTimeMs=" + this.f66842b + ", speedDivisor=" + this.f66843c;
        }
    }

    public b(ArrayList arrayList) {
        this.f66840a = arrayList;
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            long j10 = ((a) arrayList.get(0)).f66842b;
            for (int i10 = 1; i10 < arrayList.size(); i10++) {
                if (((a) arrayList.get(i10)).f66841a < j10) {
                    z10 = true;
                    break;
                }
                j10 = ((a) arrayList.get(i10)).f66842b;
            }
        }
        m.n(!z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f66840a.equals(((b) obj).f66840a);
    }

    public final int hashCode() {
        return this.f66840a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f66840a;
    }
}
