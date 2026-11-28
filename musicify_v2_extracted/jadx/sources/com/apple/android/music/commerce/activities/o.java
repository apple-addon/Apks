package com.apple.android.music.commerce.activities;

import Nj.G;
import android.os.Bundle;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$showLoginDialog$1", f = "StoreBaseActivityKt.kt", l = {BR.loading, BR.lyrics}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g7.b.a f40015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f40016c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.activities.StoreBaseActivityKt$showLoginDialog$1$1", f = "StoreBaseActivityKt.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Error, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f40017a;

        public a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f40017a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Error error, Continuation<? super Unit> continuation) {
            return ((a) create(error, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            Error error = (Error) this.f40017a;
            SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
            Objects.toString(error);
            SingleLiveEventObservable<Error> singleLiveEventObservable2 = StoreListener.f51173c;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(error);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(g7.b.a aVar, Bundle bundle, Continuation<? super o> continuation) {
        super(2, continuation);
        this.f40015b = aVar;
        this.f40016c = bundle;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o(this.f40015b, this.f40016c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((o) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (com.apple.android.music.library3.Q0.k(r5, r1, r4) == r0) goto L15;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f40014a
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L1c
            if (r1 == r2) goto L18
            if (r1 != r3) goto L10
            p020ai.r.b(r5)
            goto L44
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            p020ai.r.b(r5)
            goto L2e
        L1c:
            p020ai.r.b(r5)
            X6.e r5 = X6.e.f25863a
            r4.f40014a = r2
            g7.b$a r1 = r4.f40015b
            android.os.Bundle r2 = r4.f40016c
            java.lang.Object r5 = r5.b(r1, r2, r4)
            if (r5 != r0) goto L2e
            goto L43
        L2e:
            X6.e r5 = X6.e.f25863a
            r5.getClass()
            Qj.y0 r5 = X6.e.f25866d
            com.apple.android.music.commerce.activities.o$a r1 = new com.apple.android.music.commerce.activities.o$a
            r2 = 0
            r1.<init>(r3, r2)
            r4.f40014a = r3
            java.lang.Object r4 = com.apple.android.music.library3.Q0.k(r5, r1, r4)
            if (r4 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.commerce.activities.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
