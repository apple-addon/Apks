package Z7;

import androidx.paging.AbstractC2935h;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends AbstractC2935h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z6.f f28244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28245b;

    public f(Z6.f fVar, boolean z10, int i10) {
        i10 = z10 ? i10 : Log.LOG_LEVEL_OFF;
        this.f28244a = fVar;
        this.f28245b = i10;
    }

    @Override // androidx.paging.AbstractC2935h.b
    public final AbstractC2935h a() {
        Z6.f fVar = this.f28244a;
        e eVar = new e(fVar, this.f28245b);
        eVar.f28243g = fVar;
        return eVar;
    }
}
