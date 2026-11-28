package p203jb;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator", f = "AuthenticationCoordinator.kt", l = {BR.startTime}, m = "shouldCancelAfterInvalidPassword")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f61041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f61042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f61043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, c cVar) {
        super(cVar);
        this.f61043c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61042b = obj;
        this.f61044d |= Integer.MIN_VALUE;
        return this.f61043c.e(null, this);
    }
}
