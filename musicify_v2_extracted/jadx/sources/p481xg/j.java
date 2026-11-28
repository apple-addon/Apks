package p481xg;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements i.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f83884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f83885b;

    public j(byte[] bArr, int[] iArr) {
        this.f83884a = bArr;
        this.f83885b = iArr;
    }

    @Override // xg.i.d
    public final void a(i.c cVar, int i10) throws IOException {
        int[] iArr = this.f83885b;
        try {
            cVar.read(this.f83884a, iArr[0], i10);
            iArr[0] = iArr[0] + i10;
        } finally {
            cVar.close();
        }
    }
}
