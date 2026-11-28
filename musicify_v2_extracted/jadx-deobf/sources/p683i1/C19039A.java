package p683i1;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p118F9.C1364j;
import p170I.C2084W;
import p419U0.C6543c;

/* JADX INFO: renamed from: i1.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19039A {

    /* JADX INFO: renamed from: a */
    public final long f60970a;

    /* JADX INFO: renamed from: b */
    public final long f60971b;

    /* JADX INFO: renamed from: c */
    public final long f60972c;

    /* JADX INFO: renamed from: d */
    public final long f60973d;

    /* JADX INFO: renamed from: e */
    public final boolean f60974e;

    /* JADX INFO: renamed from: f */
    public final float f60975f;

    /* JADX INFO: renamed from: g */
    public final int f60976g;

    /* JADX INFO: renamed from: h */
    public final boolean f60977h;

    /* JADX INFO: renamed from: i */
    public final ArrayList f60978i;

    /* JADX INFO: renamed from: j */
    public final long f60979j;

    /* JADX INFO: renamed from: k */
    public final long f60980k;

    public C19039A() {
        throw null;
    }

    public C19039A(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, ArrayList arrayList, long j14, long j15) {
        this.f60970a = j10;
        this.f60971b = j11;
        this.f60972c = j12;
        this.f60973d = j13;
        this.f60974e = z10;
        this.f60975f = f10;
        this.f60976g = i10;
        this.f60977h = z11;
        this.f60978i = arrayList;
        this.f60979j = j14;
        this.f60980k = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19039A)) {
            return false;
        }
        C19039A c19039a = (C19039A) obj;
        return C19080w.m25295a(this.f60970a, c19039a.f60970a) && this.f60971b == c19039a.f60971b && C6543c.m8812b(this.f60972c, c19039a.f60972c) && C6543c.m8812b(this.f60973d, c19039a.f60973d) && this.f60974e == c19039a.f60974e && Float.compare(this.f60975f, c19039a.f60975f) == 0 && this.f60976g == c19039a.f60976g && this.f60977h == c19039a.f60977h && C19981l.m26521c(this.f60978i, c19039a.f60978i) && C6543c.m8812b(this.f60979j, c19039a.f60979j) && C6543c.m8812b(this.f60980k, c19039a.f60980k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f60980k) + C1362h.m2292b((this.f60978i.hashCode() + C1364j.m2296b(C2084W.m3470a(this.f60976g, C1361g.m2290b(this.f60975f, C1364j.m2296b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f60970a) * 31, 31, this.f60971b), 31, this.f60972c), 31, this.f60973d), 31, this.f60974e), 31), 31), 31, this.f60977h)) * 31, 31, this.f60979j);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) C19080w.m25296b(this.f60970a)) + ", uptime=" + this.f60971b + ", positionOnScreen=" + ((Object) C6543c.m8818h(this.f60972c)) + ", position=" + ((Object) C6543c.m8818h(this.f60973d)) + ", down=" + this.f60974e + ", pressure=" + this.f60975f + ", type=" + ((Object) C19047I.m25261a(this.f60976g)) + ", activeHover=" + this.f60977h + ", historical=" + this.f60978i + ", scrollDelta=" + ((Object) C6543c.m8818h(this.f60979j)) + ", originalEventPosition=" + ((Object) C6543c.m8818h(this.f60980k)) + ')';
    }
}
