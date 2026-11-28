package p236l3;

import O1.p;
import kotlin.jvm.internal.l;
import p254m3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f63417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f63418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f63419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f63420d;

    public f(a aVar, p pVar, b bVar, c cVar, int i10) {
        pVar = (i10 & 2) != 0 ? null : pVar;
        bVar = (i10 & 4) != 0 ? null : bVar;
        cVar = (i10 & 16) != 0 ? null : cVar;
        this.f63417a = aVar;
        this.f63418b = pVar;
        this.f63419c = bVar;
        this.f63420d = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!l.c(this.f63417a, fVar.f63417a) || !l.c(this.f63418b, fVar.f63418b) || !l.c(this.f63419c, fVar.f63419c)) {
            return false;
        }
        fVar.getClass();
        fVar.getClass();
        if (!l.c(this.f63420d, fVar.f63420d)) {
            return false;
        }
        fVar.getClass();
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.f63417a.hashCode() * 31;
        p pVar = this.f63418b;
        int iHashCode2 = (iHashCode + (pVar != null ? Long.hashCode(pVar.f14410a) : 0)) * 31;
        b bVar = this.f63419c;
        int iHashCode3 = (iHashCode2 + (bVar != null ? Integer.hashCode(bVar.f63408a) : 0)) * 29791;
        c cVar = this.f63420d;
        return (iHashCode3 + (cVar != null ? Integer.hashCode(cVar.f63409a) : 0)) * 31;
    }

    public final String toString() {
        return "TextStyle(color=" + this.f63417a + ", fontSize=" + this.f63418b + ", fontWeight=" + this.f63419c + ", fontStyle=null, textDecoration=null, textAlign=" + this.f63420d + ", fontFamily=null)";
    }
}
