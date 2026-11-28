package B1;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends SegmentFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f775a;

    public a(e eVar) {
        this.f775a = eVar;
    }

    public final int nextEndBoundary(int i10) {
        return this.f775a.c(i10);
    }

    public final int nextStartBoundary(int i10) {
        return this.f775a.a(i10);
    }

    public final int previousEndBoundary(int i10) {
        return this.f775a.d(i10);
    }

    public final int previousStartBoundary(int i10) {
        return this.f775a.b(i10);
    }
}
