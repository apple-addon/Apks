package R3;

import C3.InterfaceC0997o;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z.a f16834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1867q f16835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1869t f16836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IOException f16837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f16838e;

    public /* synthetic */ x(z.a aVar, C1867q c1867q, C1869t c1869t, IOException iOException, boolean z10) {
        this.f16834a = aVar;
        this.f16835b = c1867q;
        this.f16836c = c1869t;
        this.f16837d = iOException;
        this.f16838e = z10;
    }

    @Override // C3.InterfaceC0997o
    public final void accept(Object obj) {
        z zVar = (z) obj;
        z.a aVar = this.f16834a;
        zVar.u(aVar.f16842a, aVar.f16843b, this.f16835b, this.f16836c, this.f16837d, this.f16838e);
    }
}
