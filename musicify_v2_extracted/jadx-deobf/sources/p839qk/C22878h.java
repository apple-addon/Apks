package p839qk;

import java.io.IOException;
import mk.AbstractC20708a;
import sk.C23242h;

/* JADX INFO: renamed from: qk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22878h extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76288e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C22888r f76289f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22878h(String str, C22876f c22876f, C22888r c22888r) {
        super(str, true);
        this.f76288e = c22876f;
        this.f76289f = c22888r;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        try {
            this.f76288e.f76256a.mo27487b(this.f76289f);
            return -1L;
        } catch (IOException e10) {
            C23242h c23242h = C23242h.f77556a;
            C23242h c23242h2 = C23242h.f77556a;
            String str = "Http2Connection.Listener failure for " + this.f76288e.f76259c;
            c23242h2.getClass();
            C23242h.m29543g(4, str, e10);
            try {
                this.f76289f.m29201c(EnumC22872b.PROTOCOL_ERROR, e10);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
