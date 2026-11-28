package p206je;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f61171h;

    public v(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f61171h = bArr;
    }

    @Override // p206je.u
    public final byte[] A() {
        return this.f61171h;
    }
}
