package p467x1;

import F9.h;
import O1.j;
import W.C2633c;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f82760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f82761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f82762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f82763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f82764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f82765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2633c.a f82766g;

    public e(long j10, long j11, long j12, long j13, long j14, float[] fArr, C2633c.a aVar) {
        this.f82760a = j10;
        this.f82761b = j11;
        this.f82762c = j12;
        this.f82763d = j13;
        this.f82764e = j14;
        this.f82765f = fArr;
        this.f82766g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f82760a == eVar.f82760a && this.f82761b == eVar.f82761b && this.f82764e == eVar.f82764e && j.b(this.f82762c, eVar.f82762c) && j.b(this.f82763d, eVar.f82763d)) {
                    float[] fArr = this.f82765f;
                    float[] fArr2 = eVar.f82765f;
                    if (fArr == null) {
                        if (fArr2 == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (fArr2 == null) {
                        zEquals = false;
                    } else {
                        zEquals = fArr.equals(fArr2);
                    }
                    if (zEquals && this.f82766g.equals(eVar.f82766g)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iB = h.b(h.b(h.b(h.b(Long.hashCode(this.f82760a) * 31, 31, this.f82761b), 31, this.f82764e), 31, this.f82762c), 31, this.f82763d);
        float[] fArr = this.f82765f;
        return this.f82766g.hashCode() + ((iB + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
