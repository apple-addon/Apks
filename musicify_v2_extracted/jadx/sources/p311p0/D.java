package p311p0;

import I.W;
import K1.g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f67497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f67498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f67499c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final g f67500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f67501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f67502c;

        public a(g gVar, int i10, long j10) {
            this.f67500a = gVar;
            this.f67501b = i10;
            this.f67502c = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f67500a == aVar.f67500a && this.f67501b == aVar.f67501b && this.f67502c == aVar.f67502c;
        }

        public final int hashCode() {
            return Long.hashCode(this.f67502c) + W.a(this.f67501b, this.f67500a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "AnchorInfo(direction=" + this.f67500a + ", offset=" + this.f67501b + ", selectableId=" + this.f67502c + ')';
        }
    }

    public D(a aVar, a aVar2, boolean z10) {
        this.f67497a = aVar;
        this.f67498b = aVar2;
        this.f67499c = z10;
    }

    public static D a(D d10, a aVar, a aVar2, boolean z10, int i10) {
        if ((i10 & 1) != 0) {
            aVar = d10.f67497a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = d10.f67498b;
        }
        d10.getClass();
        return new D(aVar, aVar2, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D)) {
            return false;
        }
        D d10 = (D) obj;
        return l.c(this.f67497a, d10.f67497a) && l.c(this.f67498b, d10.f67498b) && this.f67499c == d10.f67499c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f67499c) + ((this.f67498b.hashCode() + (this.f67497a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Selection(start=");
        sb2.append(this.f67497a);
        sb2.append(", end=");
        sb2.append(this.f67498b);
        sb2.append(", handlesCrossed=");
        return I8.a.a(sb2, this.f67499c, ')');
    }
}
