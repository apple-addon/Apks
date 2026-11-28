package Aa;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.room2.PathRoomRemoteDataSource$fetchRoomResponseFlow$1", f = "PathRoomViewModel.kt", l = {BR.foregroundDrawable, BR.genre, BR.hasNext, BR.fullName}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1833h f410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f414e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, Map<String, String> map, Continuation<? super p> continuation) {
        super(2, continuation);
        this.f413d = str;
        this.f414e = map;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p pVar = new p(this.f413d, this.f414e, continuation);
        pVar.f412c = obj;
        return pVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((p) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r9.emit(null, r8) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r1.emit(r3, r8) == r0) goto L29;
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
            int r1 = r8.f411b
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L30
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            goto L2c
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            Qj.h r1 = r8.f410a
            java.lang.Object r3 = r8.f412c
            p020ai.r.b(r9)
            goto L6b
        L24:
            java.lang.Object r1 = r8.f412c
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r9)
            goto L5a
        L2c:
            p020ai.r.b(r9)
            goto L78
        L30:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f412c
            Qj.h r9 = (Qj.InterfaceC1833h) r9
            java.lang.String r1 = r8.f413d
            if (r1 != 0) goto L44
            r8.f411b = r5
            java.lang.Object r8 = r9.emit(r6, r8)
            if (r8 != r0) goto L78
            goto L77
        L44:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
            w9.a r5 = r5.getMediaApiWithHTTPCache()
            r8.f412c = r9
            r8.f411b = r4
            java.util.Map<java.lang.String, java.lang.String> r4 = r8.f414e
            java.lang.Object r1 = r5.T(r8, r1, r4)
            if (r1 != r0) goto L57
            goto L77
        L57:
            r7 = r1
            r1 = r9
            r9 = r7
        L5a:
            r4 = r9
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            r8.f412c = r9
            r8.f410a = r1
            r8.f411b = r3
            java.lang.Object r3 = C9.E.e(r4, r8)
            if (r3 != r0) goto L6a
            goto L77
        L6a:
            r3 = r9
        L6b:
            r8.f412c = r6
            r8.f410a = r6
            r8.f411b = r2
            java.lang.Object r8 = r1.emit(r3, r8)
            if (r8 != r0) goto L78
        L77:
            return r0
        L78:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Aa.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
