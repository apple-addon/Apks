package p839qk;

import java.io.IOException;
import mk.AbstractC20708a;

/* JADX INFO: renamed from: qk.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22885o extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76307e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22885o(String str, C22876f c22876f) {
        super(str, true);
        this.f76307e = c22876f;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        C22876f c22876f = this.f76307e;
        c22876f.getClass();
        try {
            c22876f.f76254Y.m29217j(2, 0, false);
            return -1L;
        } catch (IOException e10) {
            c22876f.m29184b(e10);
            return -1L;
        }
    }
}
