package p839qk;

import java.io.IOException;
import mk.AbstractC20708a;

/* JADX INFO: renamed from: qk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22879i extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76290e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f76291f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f76292g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22879i(String str, C22876f c22876f, int i10, int i11) {
        super(str, true);
        this.f76290e = c22876f;
        this.f76291f = i10;
        this.f76292g = i11;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        int i10 = this.f76291f;
        int i11 = this.f76292g;
        C22876f c22876f = this.f76290e;
        c22876f.getClass();
        try {
            c22876f.f76254Y.m29217j(i10, i11, true);
            return -1L;
        } catch (IOException e10) {
            c22876f.m29184b(e10);
            return -1L;
        }
    }
}
