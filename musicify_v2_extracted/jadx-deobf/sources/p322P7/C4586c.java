package p322P7;

import com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: P7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.audioanalysis.AudioAnalysisSanitizerWorker", m24904f = "AudioAnalysisSanitizerWorker.kt", m24905l = {106}, m24906m = "getDownloadLocation")
public final class C4586c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f15504a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AudioAnalysisSanitizerWorker f15505b;

    /* JADX INFO: renamed from: c */
    public int f15506c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4586c(AudioAnalysisSanitizerWorker audioAnalysisSanitizerWorker, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15505b = audioAnalysisSanitizerWorker;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15504a = obj;
        this.f15506c |= Integer.MIN_VALUE;
        return this.f15505b.m16006h(this);
    }
}
