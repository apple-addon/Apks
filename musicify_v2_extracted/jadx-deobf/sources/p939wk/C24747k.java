package p939wk;

import bi.C10056H;
import bi.C10083v;
import bi.C10086y;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: wk.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24747k {

    /* JADX INFO: renamed from: a */
    public final boolean f84271a;

    /* JADX INFO: renamed from: b */
    public final boolean f84272b;

    /* JADX INFO: renamed from: c */
    public final C24762z f84273c;

    /* JADX INFO: renamed from: d */
    public final Long f84274d;

    /* JADX INFO: renamed from: e */
    public final Long f84275e;

    /* JADX INFO: renamed from: f */
    public final Long f84276f;

    /* JADX INFO: renamed from: g */
    public final Long f84277g;

    /* JADX INFO: renamed from: h */
    public final Map<InterfaceC23815d<?>, Object> f84278h;

    public C24747k(boolean z10, boolean z11, C24762z c24762z, Long l, Long l10, Long l11, Long l12, Map<InterfaceC23815d<?>, ? extends Object> extras) {
        C19981l.m26525g(extras, "extras");
        this.f84271a = z10;
        this.f84272b = z11;
        this.f84273c = c24762z;
        this.f84274d = l;
        this.f84275e = l10;
        this.f84276f = l11;
        this.f84277g = l12;
        this.f84278h = C10056H.m14331z(extras);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f84271a) {
            arrayList.add("isRegularFile");
        }
        if (this.f84272b) {
            arrayList.add("isDirectory");
        }
        Long l = this.f84274d;
        if (l != null) {
            arrayList.add("byteCount=" + l);
        }
        Long l10 = this.f84275e;
        if (l10 != null) {
            arrayList.add("createdAt=" + l10);
        }
        Long l11 = this.f84276f;
        if (l11 != null) {
            arrayList.add("lastModifiedAt=" + l11);
        }
        Long l12 = this.f84277g;
        if (l12 != null) {
            arrayList.add("lastAccessedAt=" + l12);
        }
        Map<InterfaceC23815d<?>, Object> map = this.f84278h;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return C10083v.m14454j0(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    public /* synthetic */ C24747k(boolean z10, boolean z11, C24762z c24762z, Long l, Long l10, Long l11, Long l12) {
        this(z10, z11, c24762z, l, l10, l11, l12, C10086y.f36820a);
    }
}
