package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000e²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0016\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u0016\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;", "LYb/e;", "<init>", "()V", "Lcom/apple/android/music/social/viewmodel/a;", "uiState", "Lcom/apple/android/music/common/T0;", "", "saveResult", "deleteResult", "Landroid/net/Uri;", "croppedImageUri", "", "showDeletedDialog", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SocialEditProfileFragment extends Yb.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Sb.C2279s1 f50033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f50034g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialEditProfileFragment f50035a;

        public a(com.apple.android.music.social.fragments.SocialEditProfileFragment r1) {
                r0 = this;
                r0.f50035a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialEditProfileFragment r0 = r0.f50035a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialEditProfileFragment.a f50036a;

        public b(com.apple.android.music.social.fragments.SocialEditProfileFragment.a r1) {
                r0 = this;
                r0.f50036a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.social.fragments.SocialEditProfileFragment$a r0 = r0.f50036a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50037a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f50037a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50037a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50038a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f50038a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50038a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.fragments.SocialEditProfileFragment f50039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50040b;

        public e(com.apple.android.music.social.fragments.SocialEditProfileFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f50039a = r1
                r0.f50040b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f50040b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.social.fragments.SocialEditProfileFragment r2 = r2.f50039a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public SocialEditProfileFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.social.fragments.SocialEditProfileFragment$a r0 = new com.apple.android.music.social.fragments.SocialEditProfileFragment$a
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.social.fragments.SocialEditProfileFragment$b r2 = new com.apple.android.music.social.fragments.SocialEditProfileFragment$b
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.social.viewmodel.SocialProfileEditViewModel> r2 = com.apple.android.music.social.viewmodel.SocialProfileEditViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.social.fragments.SocialEditProfileFragment$c r2 = new com.apple.android.music.social.fragments.SocialEditProfileFragment$c
            r2.<init>(r0)
            com.apple.android.music.social.fragments.SocialEditProfileFragment$d r3 = new com.apple.android.music.social.fragments.SocialEditProfileFragment$d
            r3.<init>(r0)
            com.apple.android.music.social.fragments.SocialEditProfileFragment$e r4 = new com.apple.android.music.social.fragments.SocialEditProfileFragment$e
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f50032e = r0
            return
    }

    @Override // Yb.e
    public final void d1(p506z0.InterfaceC6988n r16) {
            r15 = this;
            r6 = r16
            r0 = 826317159(0x31409967, float:2.8026876E-9)
            r6.P(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r6.y(r0)
            android.content.Context r0 = (android.content.Context) r0
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r1 = r15.g1()
            androidx.lifecycle.H r1 = r1.getEditUiState()
            com.apple.android.music.social.viewmodel.a$b r2 = com.apple.android.music.social.viewmodel.a.b.f50508a
            r3 = 48
            z0.t0 r1 = com.apple.android.music.library3.librarypin.j.f(r1, r2, r6, r3)
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r2 = r15.g1()
            androidx.lifecycle.H r2 = r2.getSaveResult()
            z0.t0 r2 = com.apple.android.music.library3.librarypin.j.g(r2, r6)
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r3 = r15.g1()
            androidx.lifecycle.H r3 = r3.getDeleteResult()
            z0.t0 r3 = com.apple.android.music.library3.librarypin.j.g(r3, r6)
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r4 = r15.g1()
            androidx.lifecycle.MutableLiveData r4 = r4.getPickedImageUri()
            z0.t0 r4 = com.apple.android.music.library3.librarypin.j.g(r4, r6)
            r5 = 1941322379(0x73b63a8b, float:2.8875287E31)
            r6.P(r5)
            java.lang.Object r5 = r6.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r11) goto L5b
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r5)
            r6.t(r5)
        L5b:
            r12 = r5
            z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
            r6.J()
            java.lang.Object r5 = r2.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            r7 = 0
            if (r5 == 0) goto L6d
            com.apple.android.music.common.U0 r5 = r5.f40702a
            goto L6e
        L6d:
            r5 = r7
        L6e:
            com.apple.android.music.common.U0 r8 = com.apple.android.music.common.U0.LOADING
            r13 = 1
            if (r5 == r8) goto L84
            java.lang.Object r5 = r3.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto L7e
            com.apple.android.music.common.U0 r5 = r5.f40702a
            goto L7f
        L7e:
            r5 = r7
        L7f:
            if (r5 != r8) goto L82
            goto L84
        L82:
            r5 = 0
            goto L85
        L84:
            r5 = r13
        L85:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            r9 = 1941328776(0x73b65388, float:2.8890754E31)
            r6.P(r9)
            boolean r9 = r6.C(r15)
            java.lang.Object r10 = r6.A()
            if (r9 != 0) goto L99
            if (r10 != r11) goto La1
        L99:
            com.apple.android.music.social.fragments.c r10 = new com.apple.android.music.social.fragments.c
            r10.<init>(r15, r7)
            r6.t(r10)
        La1:
            oi.p r10 = (p308oi.p) r10
            r6.J()
            p506z0.V.g(r8, r10, r6)
            java.lang.Object r8 = r2.getValue()
            com.apple.android.music.common.T0 r8 = (com.apple.android.music.common.T0) r8
            r9 = 1941331737(0x73b65f19, float:2.8897914E31)
            r6.P(r9)
            boolean r9 = r6.O(r2)
            boolean r10 = r6.C(r15)
            r9 = r9 | r10
            boolean r10 = r6.C(r0)
            r9 = r9 | r10
            java.lang.Object r10 = r6.A()
            if (r9 != 0) goto Lcb
            if (r10 != r11) goto Ld3
        Lcb:
            com.apple.android.music.social.fragments.d r10 = new com.apple.android.music.social.fragments.d
            r10.<init>(r15, r0, r2, r7)
            r6.t(r10)
        Ld3:
            oi.p r10 = (p308oi.p) r10
            r6.J()
            p506z0.V.g(r8, r10, r6)
            java.lang.Object r8 = r3.getValue()
            com.apple.android.music.common.T0 r8 = (com.apple.android.music.common.T0) r8
            r9 = 1941358641(0x73b6c831, float:2.8962964E31)
            r6.P(r9)
            boolean r9 = r6.O(r3)
            boolean r10 = r6.C(r0)
            r9 = r9 | r10
            java.lang.Object r10 = r6.A()
            if (r9 != 0) goto Lf8
            if (r10 != r11) goto L100
        Lf8:
            com.apple.android.music.social.fragments.e r10 = new com.apple.android.music.social.fragments.e
            r10.<init>(r0, r7, r3, r12)
            r6.t(r10)
        L100:
            oi.p r10 = (p308oi.p) r10
            r6.J()
            p506z0.V.g(r8, r10, r6)
            java.lang.Object r0 = r1.getValue()
            com.apple.android.music.social.viewmodel.a r0 = (com.apple.android.music.social.viewmodel.a) r0
            java.lang.Object r1 = r4.getValue()
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.T0 r2 = (com.apple.android.music.common.T0) r2
            if (r2 == 0) goto L11f
            T r2 = r2.f40704c
            goto L120
        L11f:
            r2 = r7
        L120:
            boolean r3 = r2 instanceof p079db.f
            if (r3 == 0) goto L127
            db.f r2 = (p079db.f) r2
            goto L128
        L127:
            r2 = r7
        L128:
            if (r2 == 0) goto L12c
            java.lang.String r7 = r2.f56714b
        L12c:
            r3 = r7
            r2 = 1941378230(0x73b714b6, float:2.9010327E31)
            r6.P(r2)
            boolean r2 = r6.C(r15)
            java.lang.Object r7 = r6.A()
            if (r2 != 0) goto L13f
            if (r7 != r11) goto L148
        L13f:
            Sa.p r7 = new Sa.p
            r2 = 5
            r7.<init>(r15, r2)
            r6.t(r7)
        L148:
            oi.a r7 = (p308oi.a) r7
            r6.J()
            r2 = 1941379432(0x73b71968, float:2.9013233E31)
            r6.P(r2)
            boolean r2 = r6.C(r15)
            java.lang.Object r8 = r6.A()
            if (r2 != 0) goto L15f
            if (r8 != r11) goto L168
        L15f:
            Ck.V r8 = new Ck.V
            r2 = 4
            r8.<init>(r15, r2)
            r6.t(r8)
        L168:
            oi.a r8 = (p308oi.a) r8
            r6.J()
            r2 = 1941381366(0x73b720f6, float:2.901791E31)
            r6.P(r2)
            boolean r2 = r6.C(r15)
            java.lang.Object r9 = r6.A()
            if (r2 != 0) goto L17f
            if (r9 != r11) goto L188
        L17f:
            Sa.r r9 = new Sa.r
            r2 = 4
            r9.<init>(r15, r2)
            r6.t(r9)
        L188:
            oi.a r9 = (p308oi.a) r9
            r6.J()
            r2 = 1941383563(0x73b7298b, float:2.9023221E31)
            r6.P(r2)
            boolean r2 = r6.C(r15)
            boolean r10 = r6.O(r4)
            r2 = r2 | r10
            java.lang.Object r10 = r6.A()
            if (r2 != 0) goto L1a4
            if (r10 != r11) goto L1ad
        L1a4:
            Y9.g r10 = new Y9.g
            r2 = 5
            r10.<init>(r15, r2, r4)
            r6.t(r10)
        L1ad:
            oi.l r10 = (p308oi.l) r10
            r6.J()
            r2 = 1941386438(0x73b734c6, float:2.9030173E31)
            r6.P(r2)
            boolean r2 = r6.C(r15)
            java.lang.Object r4 = r6.A()
            if (r2 != 0) goto L1c4
            if (r4 != r11) goto L1cd
        L1c4:
            N5.B r4 = new N5.B
            r2 = 7
            r4.<init>(r15, r2)
            r6.t(r4)
        L1cd:
            oi.a r4 = (p308oi.a) r4
            r6.J()
            r2 = r1
            r1 = r5
            r5 = r8
            r8 = r4
            r4 = r7
            r7 = r10
            r10 = 0
            r14 = r9
            r9 = r6
            r6 = r14
            p057cb.C3153b0.i(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r6 = r9
            java.lang.Object r0 = r12.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L228
            r0 = 1941389935(0x73b7426f, float:2.9038628E31)
            r6.P(r0)
            boolean r0 = r6.C(r15)
            java.lang.Object r1 = r6.A()
            if (r0 != 0) goto L1fe
            if (r1 != r11) goto L207
        L1fe:
            Sb.G2 r1 = new Sb.G2
            r0 = 2
            r1.<init>(r15, r0, r12)
            r6.t(r1)
        L207:
            r0 = r1
            oi.a r0 = (p308oi.a) r0
            r6.J()
            com.apple.android.music.social.fragments.f r15 = new com.apple.android.music.social.fragments.f
            r1 = 0
            r15.<init>(r1, r0)
            r1 = 1759023770(0x68d8929a, float:8.181884E24)
            H0.h r1 = H0.i.c(r1, r13, r15, r6)
            H0.h r4 = com.apple.android.music.social.fragments.a.f50092a
            H0.h r5 = com.apple.android.music.social.fragments.a.f50093b
            r2 = 0
            r3 = 0
            r7 = 221232(0x36030, float:3.10012E-40)
            r8 = 12
            com.apple.android.music.ui.modal.C4116p.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L228:
            r16.J()
            return
    }

    public final com.apple.android.music.social.viewmodel.SocialProfileEditViewModel g1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50032e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r0 = (com.apple.android.music.social.viewmodel.SocialProfileEditViewModel) r0
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r8) {
            r7 = this;
            super.onCreate(r8)
            Ck.H r3 = new Ck.H
            r8 = 6
            r3.<init>(r7, r8)
            Sa.o r5 = new Sa.o
            r8 = 9
            r5.<init>(r7, r8)
            r2 = 0
            r4 = 0
            java.lang.String r1 = "temp_photo_upload.png"
            r6 = 10
            r0 = r7
            Sb.s1 r7 = Sb.C2266q1.a(r0, r1, r2, r3, r4, r5, r6)
            r0.f50033f = r7
            return
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r4) {
            r3 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3.f50034g
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "social_edit_profile_deleted"
            r1.<init>(r2, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1}
            android.os.Bundle r0 = p352r2.c.a(r0)
            java.lang.String r1 = "social_edit_profile_result"
            p221k8.V.d(r0, r3, r1)
            super.onDismiss(r4)
            return
    }
}
