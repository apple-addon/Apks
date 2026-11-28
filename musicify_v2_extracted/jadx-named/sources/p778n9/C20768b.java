package p778n9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Iterator;
import p794o9.EnumC21144g;

/* JADX INFO: renamed from: n9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder", m24904f = "AudioAnalysisHolder.kt", m24905l = {108}, m24906m = "fetchAudioAnalysis")
public final class C20768b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C20770d f67434a;

    /* JADX INFO: renamed from: b */
    public EnumC21144g f67435b;

    /* JADX INFO: renamed from: c */
    public Iterator f67436c;

    /* JADX INFO: renamed from: d */
    public boolean f67437d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f67438e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20770d f67439f;

    /* JADX INFO: renamed from: g */
    public int f67440g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20768b(C20770d c20770d, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f67439f = c20770d;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f67438e = obj;
        this.f67440g |= Integer.MIN_VALUE;
        return this.f67439f.m27364b(null, null, false, this);
    }
}
