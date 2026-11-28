package p116f5;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.room.coroutines.Pool", f = "ConnectionPoolImpl.kt", l = {BR.isDarkBG}, m = "acquire")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f57942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f57943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f57944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, c cVar) {
        super(cVar);
        this.f57944c = hVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f57943b = obj;
        this.f57945d |= Integer.MIN_VALUE;
        return this.f57944c.a(this);
    }
}
