package p241l9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mapapi.token.MapApiTokenProviderImpl", f = "MapApiTokenProviderImpl.kt", l = {BR.duration}, m = "getAccessToken")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f63453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f63454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63455c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, c cVar) {
        super(cVar);
        this.f63454b = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f63453a = obj;
        this.f63455c |= Integer.MIN_VALUE;
        return this.f63454b.a(this);
    }
}
