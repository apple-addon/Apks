package com.apple.android.music.connect.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.connect.fragments.ReportConcernFragment$setupListeners$1$1", f = "ReportConcernFragment.kt", l = {115}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.connect.fragments.ReportConcernFragment f42959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f42960c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.fragment.DialogHostFragment f42961a;

        public a(com.apple.android.music.collection.fragment.DialogHostFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f42961a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                com.apple.android.music.collection.fragment.DialogHostFragment r0 = r0.f42961a
                com.apple.android.music.collection.DialogHostViewModel r0 = r0.d1()
                if (r1 == 0) goto Lc
                r1 = 1
                goto Ld
            Lc:
                r1 = 0
            Ld:
                r0.notifyPositiveOptionEnabled(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public d(com.apple.android.music.connect.fragments.ReportConcernFragment r1, com.apple.android.music.collection.fragment.DialogHostFragment r2, kotlin.coroutines.Continuation<? super com.apple.android.music.connect.fragments.d> r3) {
            r0 = this;
            r0.f42959b = r1
            r0.f42960c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.connect.fragments.d r2 = new com.apple.android.music.connect.fragments.d
            com.apple.android.music.connect.fragments.ReportConcernFragment r0 = r1.f42959b
            com.apple.android.music.collection.fragment.DialogHostFragment r1 = r1.f42960c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.connect.fragments.d r0 = (com.apple.android.music.connect.fragments.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f42958a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L11:
            p020ai.r.b(r5)
            goto L34
        L15:
            p020ai.r.b(r5)
            int r5 = com.apple.android.music.connect.fragments.ReportConcernFragment.f42932c
            com.apple.android.music.connect.fragments.ReportConcernFragment r5 = r4.f42959b
            com.apple.android.music.connect.activity.ReportConcernViewModel r5 = r5.t1()
            Qj.x0 r5 = r5.getSelectedConcernFlow()
            com.apple.android.music.connect.fragments.d$a r1 = new com.apple.android.music.connect.fragments.d$a
            com.apple.android.music.collection.fragment.DialogHostFragment r3 = r4.f42960c
            r1.<init>(r3)
            r4.f42958a = r2
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L34
            return r0
        L34:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }
}
