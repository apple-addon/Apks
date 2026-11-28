package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$2", f = "FamilyInfoFragment.kt", l = {114}, m = "invokeSuspend")
public final class H extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35422b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyInfoFragment$observeFamilyData$2$1", f = "FamilyInfoFragment.kt", l = {115}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35424b;

        /* JADX INFO: renamed from: b9.H$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0421a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f35425a;

            public C0421a(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f35425a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse) r1
                    int r2 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                    com.apple.android.music.icloud2.fragment.FamilyInfoFragment r0 = r0.f35425a
                    com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r0.z1()
                    r0.onSharedPaymentDetails(r1)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1, kotlin.coroutines.Continuation<? super b9.H.a> r2) {
                r0 = this;
                r0.f35424b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                b9.H$a r1 = new b9.H$a
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r0 = r0.f35424b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                b9.H$a r0 = (b9.H.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f35423a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3a
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r4.f35424b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r5.t1()
                Qj.g r1 = r1.getSharedPaymentDetailsFlow()
                b9.H$a$a r3 = new b9.H$a$a
                r3.<init>(r5)
                r4.f35423a = r2
                Qj.a0$a r5 = new Qj.a0$a
                r5.<init>(r3)
                java.lang.Object r4 = r1.collect(r5, r4)
                if (r4 != r0) goto L35
                goto L37
            L35:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L37:
                if (r4 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public H(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1, kotlin.coroutines.Continuation<? super p033b9.H> r2) {
            r0 = this;
            r0.f35422b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            b9.H r1 = new b9.H
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment r0 = r0.f35422b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.H r0 = (p033b9.H) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f35421a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L34
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment r7 = r6.f35422b
            androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
            b9.H$a r4 = new b9.H$a
            r5 = 0
            r4.<init>(r7, r5)
            r6.f35421a = r2
            java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
