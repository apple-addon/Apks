package p143gb;

import Qj.InterfaceC1833h;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.songcredits2.SongCreditsRemoteDataSource$fetchSongCredits$1", f = "SongCreditsRemoteDataSource.kt", l = {32, 41, 41}, m = "invokeSuspend")
public final class a extends i implements p<InterfaceC1833h<? super MediaApiResponse>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f58703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58704c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f58704c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        a aVar = new a(this.f58704c, continuation);
        aVar.f58703b = obj;
        return aVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC1833h<? super MediaApiResponse> interfaceC1833h, Continuation<? super Unit> continuation) {
        return ((a) create(interfaceC1833h, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
    
        if (r1.emit(null, r10) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r1.emit(r11, r10) == r0) goto L22;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f58702a
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            goto L21
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            java.lang.Object r1 = r10.f58703b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r11)
            goto L74
        L21:
            p020ai.r.b(r11)
            goto L7f
        L25:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f58703b
            r1 = r11
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            java.lang.String r11 = r10.f58704c
            if (r11 != 0) goto L3a
            r10.f58702a = r5
            java.lang.Object r10 = r1.emit(r2, r10)
            if (r10 != r0) goto L7f
            goto L7e
        L3a:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "include"
            java.lang.String r7 = "credits"
            r5.<init>(r6, r7)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "extend[songs]"
            java.lang.String r8 = "aiTraits"
            r6.<init>(r7, r8)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "extend[role-categories]"
            java.lang.String r9 = "titleInTitleCase,title"
            r7.<init>(r8, r9)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r5, r6, r7}
            java.util.Map r5 = p042bi.H.s(r5)
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
            w9.a r6 = r6.getMediaApiWithHTTPCache()
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.SONGS
            java.lang.String r7 = r7.getType()
            r10.f58703b = r1
            r10.f58702a = r4
            java.lang.Object r11 = r6.b0(r10, r7, r11, r5)
            if (r11 != r0) goto L74
            goto L7e
        L74:
            r10.f58703b = r2
            r10.f58702a = r3
            java.lang.Object r10 = r1.emit(r11, r10)
            if (r10 != r0) goto L7f
        L7e:
            return r0
        L7f:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p143gb.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
