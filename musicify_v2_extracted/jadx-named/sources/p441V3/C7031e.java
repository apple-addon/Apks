package p441V3;

import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import p047C3.C0519d0;
import p360R3.C4964H;

/* JADX INFO: renamed from: V3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7031e implements InterfaceC7028b {

    /* JADX INFO: renamed from: c */
    public int f23685c;

    /* JADX INFO: renamed from: d */
    public int f23686d;

    /* JADX INFO: renamed from: a */
    public final boolean f23683a = true;

    /* JADX INFO: renamed from: b */
    public final int f23684b = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;

    /* JADX INFO: renamed from: e */
    public int f23687e = 0;

    /* JADX INFO: renamed from: f */
    public C7027a[] f23688f = new C7027a[100];

    @Override // p441V3.InterfaceC7028b
    /* JADX INFO: renamed from: a */
    public final synchronized void mo9527a(C7027a c7027a) {
        C7027a[] c7027aArr = this.f23688f;
        int i10 = this.f23687e;
        this.f23687e = i10 + 1;
        c7027aArr[i10] = c7027a;
        this.f23686d--;
    }

    @Override // p441V3.InterfaceC7028b
    public final synchronized C7027a allocate() {
        C7027a c7027a;
        try {
            int i10 = this.f23686d + 1;
            this.f23686d = i10;
            int i11 = this.f23687e;
            if (i11 > 0) {
                C7027a[] c7027aArr = this.f23688f;
                int i12 = i11 - 1;
                this.f23687e = i12;
                c7027a = c7027aArr[i12];
                c7027a.getClass();
                this.f23688f[this.f23687e] = null;
            } else {
                C7027a c7027a2 = new C7027a(new byte[this.f23684b], 0);
                C7027a[] c7027aArr2 = this.f23688f;
                if (i10 > c7027aArr2.length) {
                    this.f23688f = (C7027a[]) Arrays.copyOf(c7027aArr2, c7027aArr2.length * 2);
                }
                c7027a = c7027a2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c7027a;
    }

    @Override // p441V3.InterfaceC7028b
    /* JADX INFO: renamed from: b */
    public final synchronized void mo9528b(C4964H.a aVar) {
        while (aVar != null) {
            C7027a[] c7027aArr = this.f23688f;
            int i10 = this.f23687e;
            this.f23687e = i10 + 1;
            C7027a c7027a = aVar.f16805c;
            c7027a.getClass();
            c7027aArr[i10] = c7027a;
            this.f23686d--;
            aVar = aVar.f16806d;
            if (aVar == null || aVar.f16805c == null) {
                aVar = null;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m9531c(int i10) {
        boolean z10 = i10 < this.f23685c;
        this.f23685c = i10;
        if (z10) {
            trim();
        }
    }

    @Override // p441V3.InterfaceC7028b
    public final int getIndividualAllocationLength() {
        return this.f23684b;
    }

    @Override // p441V3.InterfaceC7028b
    public final synchronized void trim() {
        int iMax = Math.max(0, C0519d0.m993g(this.f23685c, this.f23684b) - this.f23686d);
        int i10 = this.f23687e;
        if (iMax >= i10) {
            return;
        }
        Arrays.fill(this.f23688f, iMax, i10, (Object) null);
        this.f23687e = iMax;
    }
}
