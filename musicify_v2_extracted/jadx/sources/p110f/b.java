package p110f;

import G8.t;
import W.G;
import kotlin.jvm.internal.n;
import p152h.e;
import p152h.h;
import p308oi.l;
import p506z0.InterfaceC7000t0;
import p506z0.Q;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements l<S, Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a<Object> f57440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f57441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f57442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p171i.e f57443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f57444e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, e eVar, String str, p171i.e eVar2, InterfaceC7000t0 interfaceC7000t0) {
        super(1);
        this.f57440a = aVar;
        this.f57441b = eVar;
        this.f57442c = str;
        this.f57443d = eVar2;
        this.f57444e = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Q invoke(S s10) {
        t tVar = new t(this.f57444e, 7);
        h hVarD = this.f57441b.d(this.f57442c, this.f57443d, tVar);
        a<Object> aVar = this.f57440a;
        aVar.f57439a = hVarD;
        return new G(aVar, 1);
    }
}
