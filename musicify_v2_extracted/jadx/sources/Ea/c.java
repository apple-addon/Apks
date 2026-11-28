package Ea;

import kotlin.jvm.internal.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper", f = "VoiceSearchHelper.kt", l = {737}, m = "createQueueItemProviderForSong")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f3313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f3315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3316d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f3315c = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f3314b = obj;
        this.f3316d |= Integer.MIN_VALUE;
        return b.a(this.f3315c, null, null, this);
    }
}
