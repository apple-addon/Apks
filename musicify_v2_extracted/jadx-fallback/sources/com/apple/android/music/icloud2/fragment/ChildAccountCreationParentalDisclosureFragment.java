package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationParentalDisclosureFragment;", "Lb9/x;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationParentalDisclosureFragment extends p033b9.AbstractC3109x {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.Long f43338k;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$requestTermsOfService$1", f = "ChildAccountCreationParentalDisclosureFragment.kt", l = {23}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment f43340b;

        /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0519a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment f43341a;

            public C0519a(com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f43341a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse r3 = (com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse) r3
                    java.lang.Boolean r4 = java.lang.Boolean.FALSE
                    com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment r2 = r2.f43341a
                    z0.C0 r0 = r2.f35580h
                    r0.setValue(r4)
                    r4 = 0
                    if (r3 == 0) goto L21
                    java.util.List r0 = r3.getTosObjects()
                    if (r0 == 0) goto L21
                    java.lang.Object r0 = p042bi.v.d0(r0)
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions) r0
                    if (r0 == 0) goto L21
                    java.lang.String r0 = r0.getContent()
                    goto L22
                L21:
                    r0 = r4
                L22:
                    z0.C0 r1 = r2.f35577e
                    r1.setValue(r0)
                    if (r3 == 0) goto L3c
                    java.util.List r0 = r3.getTosObjects()
                    if (r0 == 0) goto L3c
                    java.lang.Object r0 = p042bi.v.d0(r0)
                    com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditions) r0
                    if (r0 == 0) goto L3c
                    java.lang.Long r0 = r0.getVersion()
                    goto L3d
                L3c:
                    r0 = r4
                L3d:
                    r2.f43338k = r0
                    if (r3 == 0) goto L45
                    java.lang.String r4 = r3.getVersions()
                L45:
                    z0.C0 r2 = r2.f35579g
                    r2.setValue(r4)
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment.a> r2) {
                r0 = this;
                r0.f43340b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a
                com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment r0 = r0.f43340b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a r0 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f43339a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L34
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment r5 = r4.f43340b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r5.t1()
                com.apple.android.music.storeapi.model.responses.icloud.TosDataRequest r3 = r5.B1()
                Qj.g r1 = r1.getParentalDisclosure(r3)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a$a r3 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a$a
                r3.<init>(r5)
                r4.f43339a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public ChildAccountCreationParentalDisclosureFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p033b9.AbstractC3109x
    public final int A1() {
            r0 = this;
            r0 = 2132019118(0x7f1407ae, float:1.9676562E38)
            return r0
    }

    @Override // p033b9.AbstractC3109x
    public final void C1() {
            r3 = this;
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a r1 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationParentalDisclosureFragment$a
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
            if (r0 == 0) goto La
            java.lang.Long r1 = r8.f43338k
            r0.parentalConsentTermsVersion = r1
        La:
            O4.w r2 = E1.M.g(r8)
            r5 = 0
            r6 = 0
            r3 = 2131362758(0x7f0a03c6, float:1.8345306E38)
            r4 = 0
            r7 = 14
            M9.p.p(r2, r3, r4, r5, r6, r7)
            return
    }
}
