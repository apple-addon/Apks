package p173i1;

import F9.g;
import F9.h;
import F9.j;
import I.W;
import U0.c;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f59409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f59411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f59412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f59413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f59416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f59417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f59418k;

    public A() {
        throw null;
    }

    public A(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, ArrayList arrayList, long j14, long j15) {
        this.f59408a = j10;
        this.f59409b = j11;
        this.f59410c = j12;
        this.f59411d = j13;
        this.f59412e = z10;
        this.f59413f = f10;
        this.f59414g = i10;
        this.f59415h = z11;
        this.f59416i = arrayList;
        this.f59417j = j14;
        this.f59418k = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a10 = (A) obj;
        return w.a(this.f59408a, a10.f59408a) && this.f59409b == a10.f59409b && c.b(this.f59410c, a10.f59410c) && c.b(this.f59411d, a10.f59411d) && this.f59412e == a10.f59412e && Float.compare(this.f59413f, a10.f59413f) == 0 && this.f59414g == a10.f59414g && this.f59415h == a10.f59415h && l.c(this.f59416i, a10.f59416i) && c.b(this.f59417j, a10.f59417j) && c.b(this.f59418k, a10.f59418k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f59418k) + h.b((this.f59416i.hashCode() + j.b(W.a(this.f59414g, g.b(this.f59413f, j.b(h.b(h.b(h.b(Long.hashCode(this.f59408a) * 31, 31, this.f59409b), 31, this.f59410c), 31, this.f59411d), 31, this.f59412e), 31), 31), 31, this.f59415h)) * 31, 31, this.f59417j);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) w.b(this.f59408a)) + ", uptime=" + this.f59409b + ", positionOnScreen=" + ((Object) c.h(this.f59410c)) + ", position=" + ((Object) c.h(this.f59411d)) + ", down=" + this.f59412e + ", pressure=" + this.f59413f + ", type=" + ((Object) I.a(this.f59414g)) + ", activeHover=" + this.f59415h + ", historical=" + this.f59416i + ", scrollDelta=" + ((Object) c.h(this.f59417j)) + ", originalEventPosition=" + ((Object) c.h(this.f59418k)) + ')';
    }
}
