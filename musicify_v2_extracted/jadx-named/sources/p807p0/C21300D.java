package p807p0;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p179I8.C2316a;
import p214K1.EnumC3075g;

/* JADX INFO: renamed from: p0.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21300D {

    /* JADX INFO: renamed from: a */
    public final a f69177a;

    /* JADX INFO: renamed from: b */
    public final a f69178b;

    /* JADX INFO: renamed from: c */
    public final boolean f69179c;

    /* JADX INFO: renamed from: p0.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final EnumC3075g f69180a;

        /* JADX INFO: renamed from: b */
        public final int f69181b;

        /* JADX INFO: renamed from: c */
        public final long f69182c;

        public a(EnumC3075g enumC3075g, int i10, long j10) {
            this.f69180a = enumC3075g;
            this.f69181b = i10;
            this.f69182c = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f69180a == aVar.f69180a && this.f69181b == aVar.f69181b && this.f69182c == aVar.f69182c;
        }

        public final int hashCode() {
            return Long.hashCode(this.f69182c) + C2084W.m3470a(this.f69181b, this.f69180a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "AnchorInfo(direction=" + this.f69180a + ", offset=" + this.f69181b + ", selectableId=" + this.f69182c + ')';
        }
    }

    public C21300D(a aVar, a aVar2, boolean z10) {
        this.f69177a = aVar;
        this.f69178b = aVar2;
        this.f69179c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static C21300D m28057a(C21300D c21300d, a aVar, a aVar2, boolean z10, int i10) {
        if ((i10 & 1) != 0) {
            aVar = c21300d.f69177a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = c21300d.f69178b;
        }
        c21300d.getClass();
        return new C21300D(aVar, aVar2, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21300D)) {
            return false;
        }
        C21300D c21300d = (C21300D) obj;
        return C19981l.m26521c(this.f69177a, c21300d.f69177a) && C19981l.m26521c(this.f69178b, c21300d.f69178b) && this.f69179c == c21300d.f69179c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f69179c) + ((this.f69178b.hashCode() + (this.f69177a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Selection(start=");
        sb2.append(this.f69177a);
        sb2.append(", end=");
        sb2.append(this.f69178b);
        sb2.append(", handlesCrossed=");
        return C2316a.m3648a(sb2, this.f69179c, ')');
    }
}
