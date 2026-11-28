package p957xg;

import java.io.IOException;

/* JADX INFO: renamed from: xg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25129j implements C25128i.d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte[] f85741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int[] f85742b;

    public C25129j(byte[] bArr, int[] iArr) {
        this.f85741a = bArr;
        this.f85742b = iArr;
    }

    @Override // p957xg.C25128i.d
    /* JADX INFO: renamed from: a */
    public final void mo31279a(C25128i.c cVar, int i10) throws IOException {
        int[] iArr = this.f85742b;
        try {
            cVar.read(this.f85741a, iArr[0], i10);
            iArr[0] = iArr[0] + i10;
        } finally {
            cVar.close();
        }
    }
}
