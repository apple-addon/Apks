package com.apple.android.music;

import com.apple.android.music.utils.C4141c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$requestIntegrityToken$1", f = "AppleMusicApplication.kt", l = {1642}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37957a;

    public E() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new E(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((E) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f37957a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C4141c c4141c = new C4141c();
            this.f37957a = 1;
            obj = c4141c.a(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        String str = (String) obj;
        if (str != null) {
            ((p203jb.s) D1.v.e().f64308p.getValue()).getClass();
            D1.v.e().g().setKey("appIntegrityToken", str);
        }
        return Unit.f62964a;
    }
}
