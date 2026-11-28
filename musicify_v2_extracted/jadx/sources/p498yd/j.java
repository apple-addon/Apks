package p498yd;

import p164hd.G;
import p205jd.e;
import p303od.g;
import p303od.l;
import p303od.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f85225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f85226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G<?> f85227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l<Object> f85228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f85229e;

    public j(g gVar, e eVar, G g10, l lVar, boolean z10) {
        this.f85225a = gVar;
        this.f85226b = eVar;
        this.f85227c = g10;
        this.f85228d = lVar;
        this.f85229e = z10;
    }

    public static j a(g gVar, r rVar, G<?> g10, boolean z10) {
        String str = rVar == null ? null : rVar.f67400a;
        return new j(gVar, str != null ? new e(str) : null, g10, null, z10);
    }
}
