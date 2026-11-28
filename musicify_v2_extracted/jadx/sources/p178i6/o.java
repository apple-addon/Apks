package p178i6;

import F9.j;
import Z5.f;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;
import p138g6.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f59657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f59658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f59659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b.a f59660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f59662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f59663g;

    public o(Drawable drawable, g gVar, f fVar, b.a aVar, String str, boolean z10, boolean z11) {
        this.f59657a = drawable;
        this.f59658b = gVar;
        this.f59659c = fVar;
        this.f59660d = aVar;
        this.f59661e = str;
        this.f59662f = z10;
        this.f59663g = z11;
    }

    @Override // p178i6.h
    public final Drawable a() {
        return this.f59657a;
    }

    @Override // p178i6.h
    public final g b() {
        return this.f59658b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (l.c(this.f59657a, oVar.f59657a)) {
            return l.c(this.f59658b, oVar.f59658b) && this.f59659c == oVar.f59659c && l.c(this.f59660d, oVar.f59660d) && l.c(this.f59661e, oVar.f59661e) && this.f59662f == oVar.f59662f && this.f59663g == oVar.f59663g;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f59659c.hashCode() + ((this.f59658b.hashCode() + (this.f59657a.hashCode() * 31)) * 31)) * 31;
        b.a aVar = this.f59660d;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.f59661e;
        return Boolean.hashCode(this.f59663g) + j.b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f59662f);
    }
}
