package O9;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.newtab.NewTabRemoteDataSource$fetchNewTabGroupResponse$1", f = "NewTabViewModel.kt", l = {BR.hiddenOnSocialProfile, BR.hideDivider, BR.hideEllipse}, m = "invokeSuspend")
public final class e extends p150gi.i implements p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MediaApiResponse f14828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f14830c;

    public e() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        e eVar = new e(2, continuation);
        eVar.f14830c = obj;
        return eVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((e) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (r3.emit(r1, r8) == r0) goto L22;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f14829b
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2e
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            p020ai.r.b(r9)
            goto L7e
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = r8.f14828a
            java.lang.Object r3 = r8.f14830c
            Qj.h r3 = (Qj.InterfaceC1833h) r3
            p020ai.r.b(r9)
            goto L70
        L26:
            java.lang.Object r1 = r8.f14830c
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r9)
            goto L5f
        L2e:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f14830c
            Qj.h r9 = (Qj.InterfaceC1833h) r9
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r1.<init>()
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r5 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING
            java.lang.String r6 = "music"
            r1.withGroup(r5, r6)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
            com.apple.android.music.mediaapi.repository.MediaApiRepository r5 = r5.getInstance()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r1.build()
            bi.y r6 = p042bi.y.f36259a
            java.util.HashMap r6 = X8.r.a(r6)
            r8.f14830c = r9
            r8.f14829b = r4
            java.lang.Object r1 = r5.getGroupResponse(r1, r6, r8)
            if (r1 != r0) goto L5c
            goto L7d
        L5c:
            r7 = r1
            r1 = r9
            r9 = r7
        L5f:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r9
            r8.f14830c = r1
            r8.f14828a = r9
            r8.f14829b = r3
            java.lang.Object r3 = C9.E.e(r9, r8)
            if (r3 != r0) goto L6e
            goto L7d
        L6e:
            r3 = r1
            r1 = r9
        L70:
            r9 = 0
            r8.f14830c = r9
            r8.f14828a = r9
            r8.f14829b = r2
            java.lang.Object r8 = r3.emit(r1, r8)
            if (r8 != r0) goto L7e
        L7d:
            return r0
        L7e:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: O9.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
