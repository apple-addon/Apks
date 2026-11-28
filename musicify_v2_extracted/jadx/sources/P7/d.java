package P7;

import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker", f = "AudioAnalysisSanitizerWorker.kt", l = {64}, m = "scanAssets")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioAnalysisSanitizerWorker f15319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15320c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, p150gi.c cVar) {
        super(cVar);
        this.f15319b = audioAnalysisSanitizerWorker;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15318a = obj;
        this.f15320c |= Integer.MIN_VALUE;
        return AudioAnalysisSanitizerWorker.g(this.f15319b, this);
    }
}
