package p942x1;

import java.util.Arrays;
import p118F9.C1362h;
import p295O1.C4296j;
import p457W.C7318c;

/* JADX INFO: renamed from: x1.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24855e {

    /* JADX INFO: renamed from: a */
    public final long f84608a;

    /* JADX INFO: renamed from: b */
    public final long f84609b;

    /* JADX INFO: renamed from: c */
    public final long f84610c;

    /* JADX INFO: renamed from: d */
    public final long f84611d;

    /* JADX INFO: renamed from: e */
    public final long f84612e;

    /* JADX INFO: renamed from: f */
    public final float[] f84613f;

    /* JADX INFO: renamed from: g */
    public final C7318c.a f84614g;

    public C24855e(long j10, long j11, long j12, long j13, long j14, float[] fArr, C7318c.a aVar) {
        this.f84608a = j10;
        this.f84609b = j11;
        this.f84610c = j12;
        this.f84611d = j13;
        this.f84612e = j14;
        this.f84613f = fArr;
        this.f84614g = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj != null && C24855e.class == obj.getClass()) {
                C24855e c24855e = (C24855e) obj;
                if (this.f84608a == c24855e.f84608a && this.f84609b == c24855e.f84609b && this.f84612e == c24855e.f84612e && C4296j.m6482b(this.f84610c, c24855e.f84610c) && C4296j.m6482b(this.f84611d, c24855e.f84611d)) {
                    float[] fArr = this.f84613f;
                    float[] fArr2 = c24855e.f84613f;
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
                    if (zEquals && this.f84614g.equals(c24855e.f84614g)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iM2292b = C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f84608a) * 31, 31, this.f84609b), 31, this.f84612e), 31, this.f84610c), 31, this.f84611d);
        float[] fArr = this.f84613f;
        return this.f84614g.hashCode() + ((iM2292b + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31);
    }
}
