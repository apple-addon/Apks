package p079db;

import kotlin.Unit;
import p308oi.l;
import p447w1.D;
import p447w1.H;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f56722b;

    public /* synthetic */ h(String str, int i10) {
        this.f56721a = i10;
        this.f56722b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String str = this.f56722b;
        switch (this.f56721a) {
            case 0:
                return Boolean.valueOf(kotlin.jvm.internal.l.c(((d) obj).f56706a, str));
            default:
                p445vi.l<Object>[] lVarArr = H.f80111a;
                ((L) obj).d(D.f80061L, str);
                return Unit.f62964a;
        }
    }
}
