package p154h1;

import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p291o1.L0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends n implements l<Object, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<Object> f59033a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(F<Object> f10) {
        super(1);
        this.f59033a = f10;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, o1.L0, o1.j] */
    @Override // p308oi.l
    public final Boolean invoke(Object obj) {
        boolean z10;
        ?? r10 = (L0) obj;
        if (r10.g().f14366H) {
            this.f59033a.f62969a = r10;
            z10 = false;
        } else {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }
}
