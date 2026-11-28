package p279n9;

import java.util.Iterator;
import p150gi.c;
import p150gi.e;
import p299o9.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder", f = "AudioAnalysisHolder.kt", l = {108}, m = "fetchAudioAnalysis")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f65778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f65779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f65780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f65781d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f65782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f65783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65784g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, c cVar) {
        super(cVar);
        this.f65783f = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65782e = obj;
        this.f65784g |= Integer.MIN_VALUE;
        return this.f65783f.b(null, null, false, this);
    }
}
