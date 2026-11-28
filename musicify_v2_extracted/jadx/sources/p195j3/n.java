package p195j3;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionManagerImpl$scope$1", f = "SessionManager.kt", l = {BR.explanation}, m = "isSessionRunning", v = 1)
public final class n extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f60093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f60095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar, c cVar) {
        super(cVar);
        this.f60095c = qVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60094b = obj;
        this.f60096d |= Integer.MIN_VALUE;
        return this.f60095c.c(null, null, this);
    }
}
