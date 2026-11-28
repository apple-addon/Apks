package P7;

import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker", f = "AudioAnalysisSanitizerWorker.kt", l = {106}, m = "getDownloadLocation")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AudioAnalysisSanitizerWorker f15316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, p150gi.c cVar) {
        super(cVar);
        this.f15316b = audioAnalysisSanitizerWorker;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15315a = obj;
        this.f15317c |= Integer.MIN_VALUE;
        return this.f15316b.h(this);
    }
}
