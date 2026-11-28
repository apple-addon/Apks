package p446w0;

import kotlin.jvm.internal.l;
import p003a0.a;

/* JADX INFO: renamed from: w0.c4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6384c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f79018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f79019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f79020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f79021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f79022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f79023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f79024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f79025h;

    public C6384c4(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8) {
        this.f79018a = aVar;
        this.f79019b = aVar2;
        this.f79020c = aVar3;
        this.f79021d = aVar4;
        this.f79022e = aVar5;
        this.f79023f = aVar6;
        this.f79024g = aVar7;
        this.f79025h = aVar8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6384c4)) {
            return false;
        }
        C6384c4 c6384c4 = (C6384c4) obj;
        return l.c(this.f79018a, c6384c4.f79018a) && l.c(this.f79019b, c6384c4.f79019b) && l.c(this.f79020c, c6384c4.f79020c) && l.c(this.f79021d, c6384c4.f79021d) && l.c(this.f79022e, c6384c4.f79022e) && l.c(this.f79023f, c6384c4.f79023f) && l.c(this.f79024g, c6384c4.f79024g) && l.c(this.f79025h, c6384c4.f79025h);
    }

    public final int hashCode() {
        return this.f79025h.hashCode() + ((this.f79024g.hashCode() + ((this.f79023f.hashCode() + ((this.f79022e.hashCode() + ((this.f79021d.hashCode() + ((this.f79020c.hashCode() + ((this.f79019b.hashCode() + (this.f79018a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f79018a + ", small=" + this.f79019b + ", medium=" + this.f79020c + ", large=" + this.f79021d + ", largeIncreased=" + this.f79023f + ", extraLarge=" + this.f79022e + ", extralargeIncreased=" + this.f79024g + ", extraExtraLarge=" + this.f79025h + ')';
    }

    public C6384c4() {
        this(C6377b4.f78953a, C6377b4.f78954b, C6377b4.f78955c, C6377b4.f78956d, C6377b4.f78958f, C6377b4.f78957e, C6377b4.f78959g, C6377b4.f78960h);
    }
}
