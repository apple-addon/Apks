package wk;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: wk.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6721k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f82426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f82427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f82428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f82429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f82430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f82431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f82432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<p445vi.d<?>, Object> f82433h;

    public C6721k(boolean z10, boolean z11, z zVar, Long l, Long l10, Long l11, Long l12, Map<p445vi.d<?>, ? extends Object> extras) {
        kotlin.jvm.internal.l.g(extras, "extras");
        this.f82426a = z10;
        this.f82427b = z11;
        this.f82428c = zVar;
        this.f82429d = l;
        this.f82430e = l10;
        this.f82431f = l11;
        this.f82432g = l12;
        this.f82433h = p042bi.H.z(extras);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f82426a) {
            arrayList.add("isRegularFile");
        }
        if (this.f82427b) {
            arrayList.add("isDirectory");
        }
        Long l = this.f82429d;
        if (l != null) {
            arrayList.add("byteCount=" + l);
        }
        Long l10 = this.f82430e;
        if (l10 != null) {
            arrayList.add("createdAt=" + l10);
        }
        Long l11 = this.f82431f;
        if (l11 != null) {
            arrayList.add("lastModifiedAt=" + l11);
        }
        Long l12 = this.f82432g;
        if (l12 != null) {
            arrayList.add("lastAccessedAt=" + l12);
        }
        Map<p445vi.d<?>, Object> map = this.f82433h;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return p042bi.v.j0(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    public /* synthetic */ C6721k(boolean z10, boolean z11, z zVar, Long l, Long l10, Long l11, Long l12) {
        this(z10, z11, zVar, l, l10, l11, l12, p042bi.y.f36259a);
    }
}
