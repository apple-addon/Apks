package p515z9;

import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.others.MediaApiUrlUtil", f = "MediaApiUrlUtil.kt", l = {77}, m = "fetchRegexMapIfNeeded")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f87301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f87302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87303c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f87302b = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f87301a = obj;
        this.f87303c |= Integer.MIN_VALUE;
        b bVar = b.f87289a;
        return this.f87302b.a(this);
    }
}
