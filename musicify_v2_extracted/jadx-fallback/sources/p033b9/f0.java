package p033b9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$addMemberInline$1", f = "ICloudMemberEnterPasswordFragment.kt", l = {185}, m = "invokeSuspend")
public final class f0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f35516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment f35517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f35520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f35521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f35522g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment f35523a;

        public a(com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f35523a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r1 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r1
                int r1 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r0 = r0.f35523a
                r1 = 0
                r0.z1(r1)
                com.apple.android.music.common.viewmodel.FamilyViewModel r2 = r0.t1()
                r2.refreshFamilyMemberDetails()
                O4.w r0 = E1.M.g(r0)
                r2 = 2131362764(0x7f0a03cc, float:1.8345318E38)
                r0.g(r2, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public f0(com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5, boolean r6, kotlin.coroutines.Continuation<? super p033b9.f0> r7) {
            r0 = this;
            r0.f35517b = r1
            r0.f35518c = r2
            r0.f35519d = r3
            r0.f35520e = r4
            r0.f35521f = r5
            r0.f35522g = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            b9.f0 r0 = new b9.f0
            boolean r5 = r8.f35521f
            boolean r6 = r8.f35522g
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1 = r8.f35517b
            java.lang.String r2 = r8.f35518c
            java.lang.String r3 = r8.f35519d
            java.lang.String r4 = r8.f35520e
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            b9.f0 r0 = (p033b9.f0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f35516a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r12)
            goto L40
        Ld:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L15:
            p020ai.r.b(r12)
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r12 = r11.f35517b
            com.apple.android.music.common.viewmodel.FamilyViewModel r3 = r12.t1()
            boolean r1 = r11.f35521f
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r1)
            java.lang.String r5 = r11.f35519d
            java.lang.String r8 = r11.f35520e
            java.lang.String r4 = r11.f35518c
            boolean r10 = r11.f35522g
            r6 = r4
            r7 = r5
            Qj.g r1 = r3.addMemberToFamily(r4, r5, r6, r7, r8, r9, r10)
            b9.f0$a r3 = new b9.f0$a
            r3.<init>(r12)
            r11.f35516a = r2
            java.lang.Object r11 = r1.collect(r3, r11)
            if (r11 != r0) goto L40
            return r0
        L40:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
