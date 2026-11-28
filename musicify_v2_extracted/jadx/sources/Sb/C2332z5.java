package Sb;

import V0.C2558y;

/* JADX INFO: renamed from: Sb.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2332z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p036bc.s f20611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p036bc.s f20612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p036bc.s f20613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p036bc.s f20614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p036bc.s f20615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p036bc.s f20616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p036bc.s f20617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p036bc.y f20618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f20619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f20620j;

    public C2332z5(p036bc.s sVar, p036bc.s sVar2, p036bc.s sVar3, p036bc.s sVar4, p036bc.s sVar5, p036bc.s sVar6, p036bc.s sVar7, p036bc.y yVar, long j10, long j11) {
        this.f20611a = sVar;
        this.f20612b = sVar2;
        this.f20613c = sVar3;
        this.f20614d = sVar4;
        this.f20615e = sVar5;
        this.f20616f = sVar6;
        this.f20617g = sVar7;
        this.f20618h = yVar;
        this.f20619i = j10;
        this.f20620j = j11;
    }

    public final long a(J5 selectionState) {
        kotlin.jvm.internal.l.g(selectionState, "selectionState");
        p036bc.y yVar = this.f20618h;
        kotlin.jvm.internal.l.g(yVar, "<this>");
        int i10 = K5.f19603a[selectionState.ordinal()];
        if (i10 == 1) {
            return yVar.f35865a;
        }
        if (i10 == 2) {
            return yVar.f35866b;
        }
        if (i10 == 3) {
            return yVar.f35867c;
        }
        throw new p020ai.n();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2332z5)) {
            return false;
        }
        C2332z5 c2332z5 = (C2332z5) obj;
        return kotlin.jvm.internal.l.c(this.f20611a, c2332z5.f20611a) && kotlin.jvm.internal.l.c(this.f20612b, c2332z5.f20612b) && kotlin.jvm.internal.l.c(this.f20613c, c2332z5.f20613c) && kotlin.jvm.internal.l.c(this.f20614d, c2332z5.f20614d) && kotlin.jvm.internal.l.c(this.f20615e, c2332z5.f20615e) && kotlin.jvm.internal.l.c(this.f20616f, c2332z5.f20616f) && kotlin.jvm.internal.l.c(this.f20617g, c2332z5.f20617g) && kotlin.jvm.internal.l.c(this.f20618h, c2332z5.f20618h) && C2558y.c(this.f20619i, c2332z5.f20619i) && C2558y.c(this.f20620j, c2332z5.f20620j);
    }

    public final int hashCode() {
        int iHashCode = (this.f20618h.hashCode() + ((this.f20617g.hashCode() + ((this.f20616f.hashCode() + ((this.f20615e.hashCode() + ((this.f20614d.hashCode() + ((this.f20613c.hashCode() + ((this.f20612b.hashCode() + (this.f20611a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f20620j) + F9.h.b(iHashCode, 31, this.f20619i);
    }

    public final String toString() {
        String strI = C2558y.i(this.f20619i);
        String strI2 = C2558y.i(this.f20620j);
        StringBuilder sb2 = new StringBuilder("TrackCellColors(primaryText=");
        sb2.append(this.f20611a);
        sb2.append(", secondaryText=");
        sb2.append(this.f20612b);
        sb2.append(", secondaryVibrantText=");
        sb2.append(this.f20613c);
        sb2.append(", explicitBadge=");
        sb2.append(this.f20614d);
        sb2.append(", trackNumber=");
        sb2.append(this.f20615e);
        sb2.append(", leadingIcon=");
        sb2.append(this.f20616f);
        sb2.append(", trailingIcon=");
        sb2.append(this.f20617g);
        sb2.append(", background=");
        sb2.append(this.f20618h);
        sb2.append(", dividerColor=");
        sb2.append(strI);
        sb2.append(", rippleColor=");
        return J3.B.a(sb2, strI2, ")");
    }
}
