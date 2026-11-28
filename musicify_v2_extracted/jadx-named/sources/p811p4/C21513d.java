package p811p4;

import java.util.Collections;
import java.util.List;
import p118F9.C1365k;

/* JADX INFO: renamed from: p4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21513d extends AbstractC21511b {

    /* JADX INFO: renamed from: a */
    public final long f69775a;

    /* JADX INFO: renamed from: b */
    public final long f69776b;

    /* JADX INFO: renamed from: c */
    public final List<a> f69777c;

    /* JADX INFO: renamed from: p4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public C21513d(List list, long j10, long j11) {
        this.f69775a = j10;
        this.f69776b = j11;
        this.f69777c = Collections.unmodifiableList(list);
    }

    @Override // p811p4.AbstractC21511b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb2.append(this.f69775a);
        sb2.append(", programSplicePlaybackPositionUs= ");
        return C1365k.m2298b(this.f69776b, " }", sb2);
    }
}
