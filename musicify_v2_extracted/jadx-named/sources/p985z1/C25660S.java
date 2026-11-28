package p985z1;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: z1.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25660S {

    /* JADX INFO: renamed from: a */
    public final C25654L f88237a;

    /* JADX INFO: renamed from: b */
    public final C25654L f88238b;

    /* JADX INFO: renamed from: c */
    public final C25654L f88239c;

    /* JADX INFO: renamed from: d */
    public final C25654L f88240d;

    public C25660S() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C25660S)) {
            return false;
        }
        C25660S c25660s = (C25660S) obj;
        return C19981l.m26521c(this.f88237a, c25660s.f88237a) && C19981l.m26521c(this.f88238b, c25660s.f88238b) && C19981l.m26521c(this.f88239c, c25660s.f88239c) && C19981l.m26521c(this.f88240d, c25660s.f88240d);
    }

    public final int hashCode() {
        C25654L c25654l = this.f88237a;
        int iHashCode = (c25654l != null ? c25654l.hashCode() : 0) * 31;
        C25654L c25654l2 = this.f88238b;
        int iHashCode2 = (iHashCode + (c25654l2 != null ? c25654l2.hashCode() : 0)) * 31;
        C25654L c25654l3 = this.f88239c;
        int iHashCode3 = (iHashCode2 + (c25654l3 != null ? c25654l3.hashCode() : 0)) * 31;
        C25654L c25654l4 = this.f88240d;
        return iHashCode3 + (c25654l4 != null ? c25654l4.hashCode() : 0);
    }

    public C25660S(C25654L c25654l, C25654L c25654l2, C25654L c25654l3, C25654L c25654l4) {
        this.f88237a = c25654l;
        this.f88238b = c25654l2;
        this.f88239c = c25654l3;
        this.f88240d = c25654l4;
    }

    public /* synthetic */ C25660S(C25654L c25654l, int i10) {
        this((i10 & 1) != 0 ? null : c25654l, null, null, null);
    }
}
