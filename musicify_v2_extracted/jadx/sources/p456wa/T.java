package p456wa;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.replayinapp.ReplayInAppRemoteDataSource$fetchYearMenuResponse$1", f = "ReplayInAppViewModel.kt", l = {BR.offline, BR.offline}, m = "invokeSuspend")
public final class T extends i implements p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f81983b;

    public T() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        T t9 = new T(2, continuation);
        t9.f81983b = obj;
        return t9;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((T) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f81982a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r6)
            goto L47
        L10:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L18:
            java.lang.Object r1 = r5.f81983b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r6)
            goto L3b
        L20:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f81983b
            r1 = r6
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
            w9.a r6 = r6.getMediaApiWithHTTPCache()
            java.lang.Object r4 = p456wa.t0.f82179a
            r5.f81983b = r1
            r5.f81982a = r3
            java.lang.Object r6 = r6.j(r4, r5)
            if (r6 != r0) goto L3b
            goto L46
        L3b:
            r3 = 0
            r5.f81983b = r3
            r5.f81982a = r2
            java.lang.Object r5 = r1.emit(r6, r5)
            if (r5 != r0) goto L47
        L46:
            return r0
        L47:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p456wa.T.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
