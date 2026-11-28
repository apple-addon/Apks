package com.apple.android.music.library3;

import android.content.Context;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.library3.LibraryMainTabKt$offlineArtworkUrl$2", f = "LibraryMainTab.kt", l = {}, m = "invokeSuspend")
public final class c1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f44579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f44580c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(MediaEntity mediaEntity, Context context, String str, Continuation<? super c1> continuation) {
        super(2, continuation);
        this.f44578a = mediaEntity;
        this.f44579b = context;
        this.f44580c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c1(this.f44578a, this.f44579b, this.f44580c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
        return ((c1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Long persistentId = this.f44578a.getPersistentId();
        long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
        p144gc.d.d().getClass();
        if (p144gc.d.f(this.f44579b) || jLongValue == 0 || p179i7.a.k(this.f44580c) || !p179i7.a.i(jLongValue)) {
            return null;
        }
        return p179i7.a.f(jLongValue);
    }
}
