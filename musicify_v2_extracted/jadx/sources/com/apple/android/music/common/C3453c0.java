package com.apple.android.music.common;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.common.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1", f = "MainActivity.kt", l = {BR.textColor, 1142, BR.tileDescription}, m = "invokeSuspend")
public final class C3453c0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f41353b;

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1$1", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Boolean, Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f41354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ boolean f41355b;

        @Override // p308oi.q
        public final Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            boolean zBooleanValue = bool.booleanValue();
            boolean zBooleanValue2 = bool2.booleanValue();
            a aVar = new a(3, continuation);
            aVar.f41354a = zBooleanValue;
            aVar.f41355b = zBooleanValue2;
            return aVar.invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf((this.f41354a || this.f41355b) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivity$showWhatsNewAndPrivacyWhenReady$1$2", f = "MainActivity.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f41356a;

        public b() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f41356a = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // p308oi.p
        public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((b) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            return Boolean.valueOf(this.f41356a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.c0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3453c0(MainActivity mainActivity, Continuation continuation) {
        super(2, continuation);
        this.f41353b = mainActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3453c0(this.f41353b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3453c0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (com.apple.android.music.common.MainActivity.e1(r2, r11) == r0) goto L35;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f41352a
            com.apple.android.music.common.MainActivity r2 = r12.f41353b
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2b
            if (r1 == r6) goto L27
            if (r1 == r5) goto L23
            if (r1 != r4) goto L1b
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L17
            goto La3
        L17:
            r0 = move-exception
            r12 = r0
            goto Laf
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L23:
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L17
            goto L83
        L27:
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L17
            goto L5f
        L2b:
            p020ai.r.b(r13)
            int r13 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r13 = r2.V()
            r13.onPrivacyPagePending()
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r13 = r2.V()     // Catch: java.lang.Throwable -> L17
            Qj.g r13 = r13.getOffersOrStorePagesVisible()     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.account.DialogConnectorViewModel r1 = r2.U()     // Catch: java.lang.Throwable -> L17
            Qj.g r1 = r1.getAnyDialogVisible()     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.common.c0$a r7 = new com.apple.android.music.common.c0$a     // Catch: java.lang.Throwable -> L17
            r7.<init>(r4, r3)     // Catch: java.lang.Throwable -> L17
            Qj.f0 r8 = new Qj.f0     // Catch: java.lang.Throwable -> L17
            r8.<init>(r13, r1, r7)     // Catch: java.lang.Throwable -> L17
            com.apple.android.music.common.c0$b r13 = new com.apple.android.music.common.c0$b     // Catch: java.lang.Throwable -> L17
            r13.<init>(r5, r3)     // Catch: java.lang.Throwable -> L17
            r12.f41352a = r6     // Catch: java.lang.Throwable -> L17
            java.lang.Object r13 = com.apple.android.music.library3.Q0.w(r8, r13, r12)     // Catch: java.lang.Throwable -> L17
            if (r13 != r0) goto L5f
            goto La2
        L5f:
            androidx.lifecycle.D r6 = r2.f61764a     // Catch: java.lang.Throwable -> L17
            androidx.lifecycle.u$b r7 = androidx.lifecycle.AbstractC2922u.b.RESUMED     // Catch: java.lang.Throwable -> L17
            Xj.c r13 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L17
            Oj.e r13 = Uj.q.f22955a     // Catch: java.lang.Throwable -> L17
            Oj.e r9 = r13.z0()     // Catch: java.lang.Throwable -> L17
            ei.e r13 = r12.getContext()     // Catch: java.lang.Throwable -> L17
            boolean r8 = r9.o0(r13)     // Catch: java.lang.Throwable -> L17
            if (r8 != 0) goto L8b
            androidx.lifecycle.u$b r13 = r6.f31431d     // Catch: java.lang.Throwable -> L17
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED     // Catch: java.lang.Throwable -> L17
            if (r13 == r1) goto L85
            int r13 = r13.compareTo(r7)     // Catch: java.lang.Throwable -> L17
            if (r13 < 0) goto L8b
            kotlin.Unit r13 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L17
        L83:
            r11 = r12
            goto L9a
        L85:
            androidx.lifecycle.y r12 = new androidx.lifecycle.y     // Catch: java.lang.Throwable -> L17
            r12.<init>(r3)     // Catch: java.lang.Throwable -> L17
            throw r12     // Catch: java.lang.Throwable -> L17
        L8b:
            com.apple.android.music.common.c0$c r10 = new com.apple.android.music.common.c0$c     // Catch: java.lang.Throwable -> L17
            r10.<init>()     // Catch: java.lang.Throwable -> L17
            r12.f41352a = r5     // Catch: java.lang.Throwable -> L17
            r11 = r12
            java.lang.Object r12 = androidx.lifecycle.k0.a(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L17
            if (r12 != r0) goto L9a
            goto La2
        L9a:
            r11.f41352a = r4     // Catch: java.lang.Throwable -> L17
            java.lang.Object r12 = com.apple.android.music.common.MainActivity.e1(r2, r11)     // Catch: java.lang.Throwable -> L17
            if (r12 != r0) goto La3
        La2:
            return r0
        La3:
            int r12 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r12 = r2.V()
            r12.onPrivacyPageSettled()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Laf:
            int r13 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.commerce.OffersOrStorePageVisibilityViewModel r13 = r2.V()
            r13.onPrivacyPageSettled()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.common.C3453c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
