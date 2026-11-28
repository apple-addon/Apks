package com.apple.android.music.radio3;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.radio3.RadioViewModel$RadioRemoteDataSource$fetchRadioGroupResponse$1", f = "RadioViewModel.kt", l = {BR.isShowOffYourPlaylistMode, 255, BR.isTitleEditable}, m = "invokeSuspend")
public final class h extends i implements p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f48333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RadioViewModel.b f48334c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(RadioViewModel.b bVar, Continuation<? super h> continuation) {
        super(2, continuation);
        this.f48334c = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        h hVar = new h(this.f48334c, continuation);
        hVar.f48333b = obj;
        return hVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((h) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r1.emit((com.apple.android.music.mediaapi.repository.MediaApiResponse) r8, r7) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (r1.emit(null, r7) == r0) goto L25;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [Qj.h, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: int
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:59)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:32)
    	at jadx.core.dex.nodes.RootNode.resolveClass(RootNode.java:509)
    	at jadx.core.dex.nodes.utils.TypeUtils.getClassTypeVars(TypeUtils.java:53)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:175)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f48332a
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            p020ai.r.b(r8)
            goto L73
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            java.lang.Object r1 = r7.f48333b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            goto L73
        L23:
            java.lang.Object r1 = r7.f48333b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            goto L5a
        L2b:
            p020ai.r.b(r8)
            java.lang.Object r8 = r7.f48333b
            r1 = r8
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r8.<init>()     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r5 = com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType.EDITORIAL_GROUPING     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.lang.String r6 = "radio"
            r8.withGroup(r5, r6)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.MediaApiRepository r5 = r5.getInstance()     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r8.build()     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            com.apple.android.music.radio3.RadioViewModel$b r6 = r7.f48334c     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.util.HashMap r6 = com.apple.android.music.radio3.RadioViewModel.b.a(r6)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48333b = r1     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48332a = r4     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.lang.Object r8 = r5.getGroupResponse(r8, r6, r7)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            if (r8 != r0) goto L5a
            goto L72
        L5a:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48333b = r1     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            r7.f48332a = r3     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            java.lang.Object r7 = r1.emit(r8, r7)     // Catch: java.lang.Exception -> L67 java.util.concurrent.CancellationException -> L76
            if (r7 != r0) goto L73
            goto L72
        L67:
            r8 = 0
            r7.f48333b = r8
            r7.f48332a = r2
            java.lang.Object r7 = r1.emit(r8, r7)
            if (r7 != r0) goto L73
        L72:
            return r0
        L73:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L76:
            r7 = move-exception
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.radio3.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
