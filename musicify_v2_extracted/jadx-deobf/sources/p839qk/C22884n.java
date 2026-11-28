package p839qk;

import kotlin.Unit;
import mk.AbstractC20708a;

/* JADX INFO: renamed from: qk.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22884n extends AbstractC20708a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C22876f f76305e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f76306f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22884n(String str, C22876f c22876f, int i10, EnumC22872b enumC22872b) {
        super(str, true);
        this.f76305e = c22876f;
        this.f76306f = i10;
    }

    @Override // mk.AbstractC20708a
    /* JADX INFO: renamed from: a */
    public final long mo26930a() {
        this.f76305e.f76267l.getClass();
        synchronized (this.f76305e) {
            this.f76305e.f76257a0.remove(Integer.valueOf(this.f76306f));
            Unit unit = Unit.f64582a;
        }
        return -1L;
    }
}
