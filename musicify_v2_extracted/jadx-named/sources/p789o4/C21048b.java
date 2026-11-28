package p789o4;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p987z3.C25747z;

/* JADX INFO: renamed from: o4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21048b implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final ArrayList f68514a;

    /* JADX INFO: renamed from: o4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f68515a;

        /* JADX INFO: renamed from: b */
        public final long f68516b;

        /* JADX INFO: renamed from: c */
        public final int f68517c;

        public a(int i10, long j10, long j11) {
            C1255m.m2200n(j10 < j11);
            this.f68515a = j10;
            this.f68516b = j11;
            this.f68517c = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f68515a == aVar.f68515a && this.f68516b == aVar.f68516b && this.f68517c == aVar.f68517c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f68515a), Long.valueOf(this.f68516b), Integer.valueOf(this.f68517c));
        }

        public final String toString() {
            int i10 = C0519d0.f1713a;
            Locale locale = Locale.US;
            return "Segment: startTimeMs=" + this.f68515a + ", endTimeMs=" + this.f68516b + ", speedDivisor=" + this.f68517c;
        }
    }

    public C21048b(ArrayList arrayList) {
        this.f68514a = arrayList;
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            long j10 = ((a) arrayList.get(0)).f68516b;
            for (int i10 = 1; i10 < arrayList.size(); i10++) {
                if (((a) arrayList.get(i10)).f68515a < j10) {
                    z10 = true;
                    break;
                }
                j10 = ((a) arrayList.get(i10)).f68516b;
            }
        }
        C1255m.m2200n(!z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21048b.class != obj.getClass()) {
            return false;
        }
        return this.f68514a.equals(((C21048b) obj).f68514a);
    }

    public final int hashCode() {
        return this.f68514a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f68514a;
    }
}
