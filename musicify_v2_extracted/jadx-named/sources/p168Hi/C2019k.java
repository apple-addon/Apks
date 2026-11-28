package p168Hi;

import p106Ei.InterfaceC1139e0;
import p803oi.InterfaceC21222a;
import p903uj.InterfaceC23563Y;
import tj.InterfaceC23369l;

/* JADX INFO: renamed from: Hi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2019k implements InterfaceC21222a<InterfaceC23563Y> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC23369l f6572a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC1139e0.a f6573b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC2022n f6574c;

    public C2019k(AbstractC2022n abstractC2022n, InterfaceC23369l interfaceC23369l, InterfaceC1139e0.a aVar) {
        this.f6574c = abstractC2022n;
        this.f6572a = interfaceC23369l;
        this.f6573b = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final InterfaceC23563Y invoke() {
        return new AbstractC2022n.a(this.f6574c, this.f6572a, this.f6573b);
    }
}
