package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4022b;

    public /* synthetic */ v(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4021a = r2
            r0.f4022b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            java.lang.Object r0 = r10.f4022b
            int r10 = r10.f4021a
            switch(r10) {
                case 0: goto Lb0;
                case 1: goto La2;
                case 2: goto L8d;
                case 3: goto L6d;
                case 4: goto L5e;
                case 5: goto L56;
                case 6: goto Le;
                default: goto L7;
            }
        L7:
            z0.q r0 = (p506z0.C6994q) r0
            N0.a r10 = r0.V()
            return r10
        Le:
            q0.j r0 = (p331q0.C5765j) r0
            z0.C0 r10 = r0.f69209i
            java.lang.Object r10 = r10.getValue()
            if (r10 != 0) goto L55
            z0.z0 r10 = r0.f69207g
            float r10 = r10.a()
            boolean r1 = java.lang.Float.isNaN(r10)
            z0.C0 r2 = r0.f69205e
            if (r1 != 0) goto L51
            java.lang.Object r1 = r2.getValue()
            q0.J r0 = r0.b()
            float r2 = r0.c(r1)
            int r3 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r3 != 0) goto L37
            goto L4f
        L37:
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L3e
            goto L4f
        L3e:
            if (r3 >= 0) goto L48
            r2 = 1
            java.lang.Object r10 = r0.a(r10, r2)
            if (r10 != 0) goto L55
            goto L4f
        L48:
            r2 = 0
            java.lang.Object r10 = r0.a(r10, r2)
            if (r10 != 0) goto L55
        L4f:
            r10 = r1
            goto L55
        L51:
            java.lang.Object r10 = r2.getValue()
        L55:
            return r10
        L56:
            m0.q r0 = (p251m0.q) r0
            r0.d()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L5e:
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r0 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel) r0
            java.lang.String r10 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getHandle$p(r0)
            java.lang.String r0 = "reload(): failed resolving handle="
            java.lang.String r1 = " to a profileId"
            java.lang.String r10 = F9.j.c(r0, r10, r1)
            return r10
        L6d:
            int r10 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r0
            com.apple.android.music.library2.m r10 = new com.apple.android.music.library2.m
            android.content.Context r1 = r0.requireContext()
            java.lang.String r2 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.C r2 = r0.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.library2.LibraryViewModel r0 = r0.getLibraryViewModel()
            r10.<init>(r1, r2, r0)
            return r10
        L8d:
            W.r0 r0 = (W.r0) r0
            W.o0 r10 = r0.f24569M
            int r10 = r10.e()
            W.o0 r0 = r0.f24569M
            int r0 = r0.a()
            int r10 = r10 - r0
            float r10 = (float) r10
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            return r10
        La2:
            O4.E r0 = (O4.E) r0
            java.lang.String r10 = r0.f14619n
            if (r10 == 0) goto Lae
            Gj.n r0 = new Gj.n
            r0.<init>(r10)
            goto Laf
        Lae:
            r0 = 0
        Laf:
            return r0
        Lb0:
            F7.x r0 = (F7.x) r0
        Lb2:
            Qj.y0 r10 = r0.f4033h
            java.lang.Object r1 = r10.getValue()
            r2 = r1
            B7.i r2 = (B7.i) r2
            r7 = 0
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 31
            B7.i r2 = B7.i.a(r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r10 = r10.compareAndSet(r1, r2)
            if (r10 == 0) goto Lb2
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
