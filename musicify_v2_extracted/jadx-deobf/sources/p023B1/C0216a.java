package p023B1;

import android.text.SegmentFinder;

/* JADX INFO: renamed from: B1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0216a extends SegmentFinder {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0220e f752a;

    public C0216a(C0220e c0220e) {
        this.f752a = c0220e;
    }

    public final int nextEndBoundary(int i10) {
        return this.f752a.mo426c(i10);
    }

    public final int nextStartBoundary(int i10) {
        return this.f752a.mo424a(i10);
    }

    public final int previousEndBoundary(int i10) {
        return this.f752a.mo427d(i10);
    }

    public final int previousStartBoundary(int i10) {
        return this.f752a.mo425b(i10);
    }
}
