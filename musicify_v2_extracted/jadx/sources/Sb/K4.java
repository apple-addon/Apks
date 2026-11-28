package Sb;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K4 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19600a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19602c;

    public /* synthetic */ K4(p308oi.l lVar, boolean z10) {
        this.f19602c = lVar;
        this.f19601b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    @Override // p308oi.a
    public final Object invoke() {
        boolean z10;
        switch (this.f19600a) {
            case 0:
                ((p308oi.l) this.f19602c).invoke(Boolean.valueOf(!this.f19601b));
                return Unit.f62964a;
            default:
                if (this.f19601b) {
                    p397t7.e eVar = (p397t7.e) this.f19602c;
                    if (eVar.a() > 0.0f) {
                        z10 = ((Number) eVar.f76120e.getValue()).floatValue() >= eVar.f76121f.a() * eVar.a();
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public /* synthetic */ K4(boolean z10, p397t7.e eVar) {
        this.f19601b = z10;
        this.f19602c = eVar;
    }
}
