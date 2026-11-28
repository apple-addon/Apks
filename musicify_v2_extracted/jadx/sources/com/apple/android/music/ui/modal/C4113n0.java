package com.apple.android.music.ui.modal;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.modal.CustomBottomSheetKt$rememberPlaylistEditBottomSheetState$4$1", f = "CustomBottomSheet.kt", l = {BR.menuItem, BR.message}, m = "invokeSuspend")
public final class C4113n0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f50978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f50979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f50980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50982f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4113n0(boolean z10, boolean z11, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, Continuation continuation) {
        super(2, continuation);
        this.f50978b = z10;
        this.f50979c = z11;
        this.f50980d = interfaceC7000t0;
        this.f50981e = interfaceC7000t1;
        this.f50982f = interfaceC7000t2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterfaceC7000t0 interfaceC7000t0 = this.f50981e;
        InterfaceC7000t0 interfaceC7000t1 = this.f50982f;
        return new C4113n0(this.f50978b, this.f50979c, this.f50980d, interfaceC7000t0, interfaceC7000t1, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C4113n0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (p482xh.Q.a(r7, r1, r6) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f50977a
            z0.t0<java.lang.Boolean> r2 = r6.f50980d
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p020ai.r.b(r7)
            goto L75
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            goto L60
        L1e:
            p020ai.r.b(r7)
            boolean r7 = r6.f50978b
            if (r7 == 0) goto L7a
            float r7 = com.apple.android.music.ui.modal.C4117p0.f50993a
            z0.t0 r7 = r6.f50981e
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            int r7 = r7.length()
            if (r7 != 0) goto L7a
            boolean r7 = r6.f50979c
            if (r7 == 0) goto L7a
            java.lang.Object r7 = r2.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L7a
            mb.a r7 = p080dc.d.a()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r7 = r7.g(r1)
            if (r7 == 0) goto L7a
            r6.f50977a = r4
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = Nj.S.b(r4, r6)
            if (r7 != r0) goto L60
            goto L74
        L60:
            float r7 = com.apple.android.music.ui.modal.C4117p0.f50993a
            z0.t0 r7 = r6.f50982f
            java.lang.Object r7 = r7.getValue()
            xh.Q r7 = (p482xh.Q) r7
            com.apple.android.music.ui.modal.u0 r1 = com.apple.android.music.ui.modal.EnumC4126u0.HALF_EXPANDED
            r6.f50977a = r3
            java.lang.Object r6 = p482xh.Q.a(r7, r1, r6)
            if (r6 != r0) goto L75
        L74:
            return r0
        L75:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r2.setValue(r6)
        L7a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.ui.modal.C4113n0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
