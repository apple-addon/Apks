package R3;

import C3.InterfaceC0997o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements InterfaceC0997o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z.a f16830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1867q f16831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1869t f16832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16833d;

    public /* synthetic */ w(z.a aVar, C1867q c1867q, C1869t c1869t, int i10) {
        this.f16830a = aVar;
        this.f16831b = c1867q;
        this.f16832c = c1869t;
        this.f16833d = i10;
    }

    @Override // C3.InterfaceC0997o
    public final void accept(Object obj) {
        z zVar = (z) obj;
        z.a aVar = this.f16830a;
        zVar.y(aVar.f16842a, aVar.f16843b, this.f16831b, this.f16832c, this.f16833d);
    }
}
