package com.apple.android.music.settings.activity;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$initContent$1", f = "AccountSettingsSubscriptionActivity.kt", l = {84, 89, 89}, m = "invokeSuspend")
public final class a extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f49117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AccountSettingsSubscriptionActivity f49118b;

    /* JADX INFO: renamed from: com.apple.android.music.settings.activity.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$initContent$1$1", f = "AccountSettingsSubscriptionActivity.kt", l = {92}, m = "invokeSuspend")
    public static final class C0573a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49119a;

        public C0573a() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0573a(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0573a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49119a;
            if (i10 == 0) {
                r.b(obj);
                Qb.a aVar2 = Qb.a.f15781a;
                this.f49119a = 1;
                aVar2.getClass();
                if (Qb.a.d(aVar2, true, this, 2) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity, Continuation<? super a> continuation) {
        super(2, continuation);
        this.f49118b = accountSettingsSubscriptionActivity;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.f49118b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:28:0x0099  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (r7 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r7 == r0) goto L24;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f49117a
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r2 = r6.f49118b
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            p020ai.r.b(r7)
            goto L77
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            p020ai.r.b(r7)
            goto L59
        L21:
            p020ai.r.b(r7)
            goto L31
        L25:
            p020ai.r.b(r7)
            r6.f49117a = r5
            java.io.Serializable r7 = com.apple.android.music.utils.I0.l(r6)
            if (r7 != r0) goto L31
            goto L76
        L31:
            com.apple.android.music.utils.StoreLoc r7 = (com.apple.android.music.utils.StoreLoc) r7
            int r1 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            java.util.Objects.toString(r7)
            Qb.a r7 = Qb.a.f15781a
            r7.getClass()
            boolean r7 = Qb.a.h()
            if (r7 != 0) goto L61
            ja.a1 r7 = p202ja.a1.f60659a
            r6.f49117a = r4
            r7.getClass()
            ja.E0 r7 = p202ja.a1.j()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r5 = p202ja.a1.f60666h
            java.lang.Object r7 = r7.e(r5, r1, r6)
            if (r7 != r0) goto L59
            goto L76
        L59:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L99
        L61:
            ja.a1 r7 = p202ja.a1.f60659a
            r6.f49117a = r3
            r7.getClass()
            ja.E0 r7 = p202ja.a1.j()
            O2.e$a<java.lang.String> r1 = p202ja.a1.f60682z
            java.lang.String r5 = ""
            java.lang.Object r7 = r7.e(r1, r5, r6)
            if (r7 != r0) goto L77
        L76:
            return r0
        L77:
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r6 = r7.length()
            if (r6 != 0) goto L99
            int r6 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            androidx.lifecycle.x r6 = E.a.g(r2)
            com.apple.android.music.settings.activity.a$a r7 = new com.apple.android.music.settings.activity.a$a
            r0 = 0
            r7.<init>(r4, r0)
            Nj.J0 r6 = Nj.C1699g.c(r6, r0, r0, r7, r3)
            S.B0 r7 = new S.B0
            r0 = 6
            r7.<init>(r2, r0)
            r6.G(r7)
            goto La1
        L99:
            int r6 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            r2.Z0()
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.Y0(r2)
        La1:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings.activity.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
