package p260m9;

import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.MediaApiSharedPreferencesImpl", f = "MediaApiSharedPreferencesImpl.kt", l = {114}, m = "preloadTimestamps")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f65173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f65174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f65175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f65176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65177e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f65176d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65175c = obj;
        this.f65177e |= Integer.MIN_VALUE;
        return this.f65176d.k(null, this);
    }
}
