package je;

import java.util.Arrays;

/* JADX INFO: renamed from: je.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class BinderC19532v extends AbstractBinderC19531u {

    /* JADX INFO: renamed from: h */
    public final byte[] f62760h;

    public BinderC19532v(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f62760h = bArr;
    }

    @Override // je.AbstractBinderC19531u
    /* JADX INFO: renamed from: A */
    public final byte[] mo25899A() {
        return this.f62760h;
    }
}
