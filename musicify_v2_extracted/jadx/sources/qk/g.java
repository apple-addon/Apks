package qk;

import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f74569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ F f74570f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, f fVar, F f10) {
        super(str, true);
        this.f74569e = fVar;
        this.f74570f = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mk.a
    public final long a() {
        f fVar = this.f74569e;
        fVar.f74540a.a(fVar, (v) this.f74570f.f62969a);
        return -1L;
    }
}
