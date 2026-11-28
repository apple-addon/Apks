package p203jb;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.AuthenticationCoordinator", f = "AuthenticationCoordinator.kt", l = {BR.pointerHeight}, m = "promptForCredentials")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f61032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f61033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f61034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f61035d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, c cVar) {
        super(cVar);
        this.f61034c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f61033b = obj;
        this.f61035d |= Integer.MIN_VALUE;
        return this.f61034c.c(null, this);
    }
}
