package p839qk;

import java.io.IOException;
import java.util.List;
import mk.AbstractC20708a;

/* JADX INFO: renamed from: qk.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22882l extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76299e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f76300f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ List f76301g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22882l(String str, C22876f c22876f, int i10, List list, boolean z10) {
        super(str, true);
        this.f76299e = c22876f;
        this.f76300f = i10;
        this.f76301g = list;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        this.f76299e.f76267l.getClass();
        try {
            this.f76299e.f76254Y.m29218k(this.f76300f, EnumC22872b.CANCEL);
            synchronized (this.f76299e) {
                this.f76299e.f76257a0.remove(Integer.valueOf(this.f76300f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
