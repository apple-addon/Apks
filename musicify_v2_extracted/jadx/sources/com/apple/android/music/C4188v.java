package com.apple.android.music;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.AppleMusicApplication$Companion$initializeMediaApiRepository$1", f = "AppleMusicApplication.kt", l = {1774}, m = "invokeSuspend")
public final class C4188v extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p260m9.b f51497b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4188v(p260m9.b bVar, Continuation<? super C4188v> continuation) {
        super(2, continuation);
        this.f51497b = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4188v(this.f51497b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4188v) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f51496a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f51496a = 1;
            if (this.f51497b.k(new String[]{"key_private_client_id_timestamp_day", "JWT_MAP_AUTH_TOKEN_TIME_STAMP", "JWT_MAP_ACCESS_TOKEN_TIME_STAMP"}, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
