package p279n9;

import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import p150gi.e;
import p299o9.a;
import p299o9.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.audioanalysis.AudioAnalysisHolder", f = "AudioAnalysisHolder.kt", l = {BR.hideDescription, BR.hideEndMargin}, m = "fetchAudioAnalysisInternal")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f65785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f65786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f65787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f65788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f65789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f65790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f65791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f65792h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f65793j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, p150gi.c cVar) {
        super(cVar);
        this.f65792h = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65791g = obj;
        this.f65793j |= Integer.MIN_VALUE;
        return this.f65792h.c(null, null, false, this);
    }
}
