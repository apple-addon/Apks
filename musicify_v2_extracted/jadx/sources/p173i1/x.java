package p173i1;

import U0.c;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f59532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f59535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f59536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f59537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f59540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f59541k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f59542m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f59543n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public x f59544o;

    public x() {
        throw null;
    }

    public x(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this.f59531a = j10;
        this.f59532b = j11;
        this.f59533c = j12;
        this.f59534d = z10;
        this.f59535e = f10;
        this.f59536f = j13;
        this.f59537g = j14;
        this.f59538h = z11;
        this.f59539i = i10;
        this.f59540j = j15;
        this.l = 0L;
        this.f59542m = z12;
        this.f59543n = z12;
    }

    public final void a() {
        x xVar = this.f59544o;
        if (xVar == null) {
            this.f59542m = true;
            this.f59543n = true;
        } else if (xVar != null) {
            xVar.a();
        }
    }

    public final boolean b() {
        x xVar = this.f59544o;
        if (xVar != null) {
            return xVar.b();
        }
        return this.f59542m || this.f59543n;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) w.b(this.f59531a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f59532b);
        sb2.append(", position=");
        sb2.append((Object) c.h(this.f59533c));
        sb2.append(", pressed=");
        sb2.append(this.f59534d);
        sb2.append(", pressure=");
        sb2.append(this.f59535e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f59536f);
        sb2.append(", previousPosition=");
        sb2.append((Object) c.h(this.f59537g));
        sb2.append(", previousPressed=");
        sb2.append(this.f59538h);
        sb2.append(", isConsumed=");
        sb2.append(b());
        sb2.append(", type=");
        sb2.append((Object) I.a(this.f59539i));
        sb2.append(", historical=");
        Object obj = this.f59541k;
        if (obj == null) {
            obj = p042bi.x.f36258a;
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) c.h(this.f59540j));
        sb2.append(')');
        return sb2.toString();
    }

    public x(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, ArrayList arrayList, long j15, long j16) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, j15);
        this.f59541k = arrayList;
        this.l = j16;
    }
}
