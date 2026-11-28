package p112f1;

import I8.a;
import p173i1.w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f57478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f57479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f57480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f57481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f57482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f57483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f57484i;

    public c(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11) {
        this.f57476a = j10;
        this.f57477b = j11;
        this.f57478c = j12;
        this.f57479d = z10;
        this.f57480e = f10;
        this.f57481f = j13;
        this.f57482g = j14;
        this.f57483h = z11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IndirectPointerInputChange(id=");
        sb2.append((Object) w.b(this.f57476a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f57477b);
        sb2.append(", position=");
        sb2.append((Object) U0.c.h(this.f57478c));
        sb2.append(", pressed=");
        sb2.append(this.f57479d);
        sb2.append(", pressure=");
        sb2.append(this.f57480e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f57481f);
        sb2.append(", previousPosition=");
        sb2.append((Object) U0.c.h(this.f57482g));
        sb2.append(", previousPressed=");
        sb2.append(this.f57483h);
        sb2.append(", isConsumed=");
        return a.a(sb2, this.f57484i, ')');
    }
}
