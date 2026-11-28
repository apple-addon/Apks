package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationICloudTermsFragment;", "Lb9/x;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationICloudTermsFragment extends p033b9.AbstractC3109x {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$requestTermsOfService$1", f = "ChildAccountCreationICloudTermsFragment.kt", l = {24}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment f43327b;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$requestTermsOfService$1$1", f = "ChildAccountCreationICloudTermsFragment.kt", l = {}, m = "invokeSuspend")
        public static final class C0517a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment f43328a;

            public C0517a(com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment.a.C0517a> r2) {
                    r0 = this;
                    r0.f43328a = r1
                    r1 = 3
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p308oi.q
            public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse> r1, java.lang.Throwable r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
                    r0 = this;
                    Qj.h r1 = (Qj.InterfaceC1833h) r1
                    java.lang.Throwable r2 = (java.lang.Throwable) r2
                    kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                    com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$a r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$a
                    com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r0 = r0.f43328a
                    r1.<init>(r0, r3)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r1.invokeSuspend(r0)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r1 = r1.f43328a
                    z0.C0 r1 = r1.f35580h
                    r1.setValue(r2)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment f43329a;

            public b(com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43329a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse r3 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse) r3
                    r4 = 0
                    if (r3 == 0) goto L18
                    java.util.List r0 = r3.getTosObjects()
                    if (r0 == 0) goto L18
                    java.lang.Object r0 = p042bi.v.d0(r0)
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions) r0
                    if (r0 == 0) goto L18
                    java.lang.String r0 = r0.getContent()
                    goto L19
                L18:
                    r0 = r4
                L19:
                    com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r2 = r2.f43329a
                    z0.C0 r1 = r2.f35577e
                    r1.setValue(r0)
                    if (r3 == 0) goto L27
                    java.lang.String r0 = r3.getAcceptDialogString()
                    goto L28
                L27:
                    r0 = r4
                L28:
                    z0.C0 r1 = r2.f35578f
                    r1.setValue(r0)
                    if (r3 == 0) goto L33
                    java.lang.String r4 = r3.getVersions()
                L33:
                    z0.C0 r2 = r2.f35579g
                    r2.setValue(r4)
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment.a> r2) {
                r0 = this;
                r0.f43327b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r0 = r0.f43327b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a r0 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43326a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3f
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment r6 = r5.f43327b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.t1()
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3 = r6.B1()
                r4 = 0
                Qj.g r1 = r1.getCreateChildTermsAndConditions(r3, r4)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$a r3 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$a
                r3.<init>(r6, r4)
                Qj.v r4 = new Qj.v
                r4.<init>(r1, r3)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$b r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a$b
                r1.<init>(r6)
                r5.f43326a = r2
                java.lang.Object r5 = r4.collect(r1, r5)
                if (r5 != r0) goto L3f
                return r0
            L3f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public ChildAccountCreationICloudTermsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p033b9.AbstractC3109x
    public final void C1() {
            r3 = this;
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationICloudTermsFragment$a
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // p033b9.AbstractC3109x
    public final void z1() {
            r8 = this;
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r0 = r8.y1()
            if (r0 == 0) goto L10
            z0.C0 r1 = r8.f35579g
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r0.tosVersion = r1
        L10:
            O4.w r2 = E1.M.g(r8)
            r5 = 0
            r6 = 0
            r3 = 2131362757(0x7f0a03c5, float:1.8345304E38)
            r4 = 0
            r7 = 14
            M9.p.p(r2, r3, r4, r5, r6, r7)
            return
    }
}
