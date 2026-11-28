package p839qk;

import java.io.IOException;
import java.util.List;
import mk.AbstractC20708a;

/* JADX INFO: renamed from: qk.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22883m extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76302e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f76303f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ List f76304g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22883m(String str, C22876f c22876f, int i10, List list) {
        super(str, true);
        this.f76302e = c22876f;
        this.f76303f = i10;
        this.f76304g = list;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        this.f76302e.f76267l.getClass();
        try {
            this.f76302e.f76254Y.m29218k(this.f76303f, EnumC22872b.CANCEL);
            synchronized (this.f76302e) {
                this.f76302e.f76257a0.remove(Integer.valueOf(this.f76303f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
