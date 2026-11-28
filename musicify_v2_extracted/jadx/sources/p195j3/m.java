package p195j3;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.glance.session.SessionManagerImpl", f = "SessionManager.kt", l = {BR.isItemSelected, BR.hideEllipse}, m = "runWithLock$suspendImpl", v = 1)
public final class m<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f60087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f60088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f60089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f60090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f60091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f60092f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, c cVar) {
        super(cVar);
        this.f60091e = rVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60090d = obj;
        this.f60092f |= Integer.MIN_VALUE;
        return r.b(this.f60091e, null, this);
    }
}
