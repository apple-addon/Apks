package p845r4;

import java.io.IOException;
import p047C3.C0497K;
import p521Z3.C8196j;

/* JADX INFO: renamed from: r4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22914c {

    /* JADX INFO: renamed from: a */
    public final C0497K f76537a = new C0497K(8);

    /* JADX INFO: renamed from: b */
    public int f76538b;

    /* JADX INFO: renamed from: a */
    public final long m29253a(C8196j c8196j) throws IOException {
        C0497K c0497k = this.f76537a;
        int i10 = 0;
        c8196j.peekFully(c0497k.f1631a, 0, 1, false);
        int i11 = c0497k.f1631a[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = 128;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        c8196j.peekFully(c0497k.f1631a, 1, i13, false);
        while (i10 < i13) {
            i10++;
            i14 = (c0497k.f1631a[i10] & 255) + (i14 << 8);
        }
        this.f76538b = i13 + 1 + this.f76538b;
        return i14;
    }
}
