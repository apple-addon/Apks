package p322P7;

import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: P7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker", m24904f = "AudioAnalysisSanitizerWorker.kt", m24905l = {64}, m24906m = "scanAssets")
public final class C4587d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15507a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioAnalysisSanitizerWorker f15508b;

    /* JADX INFO: renamed from: c */
    public int f15509c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4587d(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15508b = audioAnalysisSanitizerWorker;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15507a = obj;
        this.f15509c |= Integer.MIN_VALUE;
        return AudioAnalysisSanitizerWorker.m16005g(this.f15508b, this);
    }
}
