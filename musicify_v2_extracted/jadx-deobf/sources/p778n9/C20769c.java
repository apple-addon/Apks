package p778n9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import p794o9.EnumC21144g;
import p794o9.InterfaceC21138a;

/* JADX INFO: renamed from: n9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder", m24904f = "AudioAnalysisHolder.kt", m24905l = {C13449BR.hideDescription, C13449BR.hideEndMargin}, m24906m = "fetchAudioAnalysisInternal")
public final class C20769c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C20770d f67441a;

    /* JADX INFO: renamed from: b */
    public EnumC21144g f67442b;

    /* JADX INFO: renamed from: c */
    public InterfaceC21138a f67443c;

    /* JADX INFO: renamed from: d */
    public ArrayList f67444d;

    /* JADX INFO: renamed from: e */
    public ArrayList f67445e;

    /* JADX INFO: renamed from: f */
    public boolean f67446f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f67447g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C20770d f67448h;

    /* JADX INFO: renamed from: j */
    public int f67449j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20769c(C20770d c20770d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67448h = c20770d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67447g = obj;
        this.f67449j |= Integer.MIN_VALUE;
        return this.f67448h.m27365c(null, null, false, this);
    }
}
