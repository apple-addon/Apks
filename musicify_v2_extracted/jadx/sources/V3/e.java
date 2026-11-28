package V3;

import C3.d0;
import R3.H;
import com.google.android.exoplayer2.C;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23383d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23380a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23381b = C.DEFAULT_BUFFER_SEGMENT_SIZE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23384e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a[] f23385f = new a[100];

    @Override // V3.b
    public final synchronized void a(a aVar) {
        a[] aVarArr = this.f23385f;
        int i10 = this.f23384e;
        this.f23384e = i10 + 1;
        aVarArr[i10] = aVar;
        this.f23383d--;
    }

    @Override // V3.b
    public final synchronized a allocate() {
        a aVar;
        try {
            int i10 = this.f23383d + 1;
            this.f23383d = i10;
            int i11 = this.f23384e;
            if (i11 > 0) {
                a[] aVarArr = this.f23385f;
                int i12 = i11 - 1;
                this.f23384e = i12;
                aVar = aVarArr[i12];
                aVar.getClass();
                this.f23385f[this.f23384e] = null;
            } else {
                a aVar2 = new a(new byte[this.f23381b], 0);
                a[] aVarArr2 = this.f23385f;
                if (i10 > aVarArr2.length) {
                    this.f23385f = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
                aVar = aVar2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar;
    }

    @Override // V3.b
    public final synchronized void b(H.a aVar) {
        while (aVar != null) {
            a[] aVarArr = this.f23385f;
            int i10 = this.f23384e;
            this.f23384e = i10 + 1;
            a aVar2 = aVar.f16600c;
            aVar2.getClass();
            aVarArr[i10] = aVar2;
            this.f23383d--;
            aVar = aVar.f16601d;
            if (aVar == null || aVar.f16600c == null) {
                aVar = null;
            }
        }
    }

    public final synchronized void c(int i10) {
        boolean z10 = i10 < this.f23382c;
        this.f23382c = i10;
        if (z10) {
            trim();
        }
    }

    @Override // V3.b
    public final int getIndividualAllocationLength() {
        return this.f23381b;
    }

    @Override // V3.b
    public final synchronized void trim() {
        int iMax = Math.max(0, d0.g(this.f23382c, this.f23381b) - this.f23383d);
        int i10 = this.f23384e;
        if (iMax >= i10) {
            return;
        }
        Arrays.fill(this.f23385f, iMax, i10, (Object) null);
        this.f23384e = iMax;
    }
}
