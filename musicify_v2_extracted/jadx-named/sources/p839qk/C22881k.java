package p839qk;

import java.io.IOException;
import mk.AbstractC20708a;
import p939wk.C24742f;

/* JADX INFO: renamed from: qk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22881k extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76295e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f76296f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C24742f f76297g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f76298h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22881k(String str, C22876f c22876f, int i10, C24742f c24742f, int i11, boolean z10) {
        super(str, true);
        this.f76295e = c22876f;
        this.f76296f = i10;
        this.f76297g = c24742f;
        this.f76298h = i11;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        try {
            C22891u c22891u = this.f76295e.f76267l;
            C24742f c24742f = this.f76297g;
            int i10 = this.f76298h;
            c22891u.getClass();
            c24742f.m30783C(i10);
            this.f76295e.f76254Y.m29218k(this.f76296f, EnumC22872b.CANCEL);
            synchronized (this.f76295e) {
                this.f76295e.f76257a0.remove(Integer.valueOf(this.f76296f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
