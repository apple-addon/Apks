package p315p4;

import F9.k;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<a> f68090c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public d(List list, long j10, long j11) {
        this.f68088a = j10;
        this.f68089b = j11;
        this.f68090c = Collections.unmodifiableList(list);
    }

    @Override // p315p4.b
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb2.append(this.f68088a);
        sb2.append(", programSplicePlaybackPositionUs= ");
        return k.b(this.f68089b, " }", sb2);
    }
}
