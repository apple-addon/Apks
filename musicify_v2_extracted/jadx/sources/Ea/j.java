package Ea;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper", f = "VoiceSearchHelper.kt", l = {BR.impressionIds, BR.isAvailable, BR.isExplanationVisible}, m = "search")
public final class j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f3335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f3338d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f3337c = obj;
        this.f3339e |= Integer.MIN_VALUE;
        b bVar = b.f3295a;
        return this.f3338d.m(null, null, false, this);
    }
}
