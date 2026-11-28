package p180i8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f59728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.viewmodel.FamilyViewModel f59729b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.viewmodel.FamilyViewModel$organizerDsidFlow$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "FamilyViewModel.kt", l = {53}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f59730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p180i8.b f59732c;

        public a(p180i8.b r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f59732c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f59730a = r2
                int r2 = r1.f59731b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f59731b = r2
                i8.b r2 = r1.f59732c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public b(Qj.InterfaceC1833h r1, com.apple.android.music.common.viewmodel.FamilyViewModel r2) {
            r0 = this;
            r0.<init>()
            r0.f59728a = r1
            r0.f59729b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            r5 = this;
            boolean r0 = r7 instanceof i8.b.a
            if (r0 == 0) goto L13
            r0 = r7
            i8.b$a r0 = (i8.b.a) r0
            int r1 = r0.f59731b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f59731b = r1
            goto L18
        L13:
            i8.b$a r0 = new i8.b$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f59730a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f59731b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L60
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r7)
            com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse r6 = (com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse) r6
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamily r6 = r6.getFamily()
            if (r6 == 0) goto L52
            long r6 = r6.getOrganizer()
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r6)
            long r6 = r2.longValue()
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r6)
            com.apple.android.music.common.viewmodel.FamilyViewModel r6 = r5.f59729b
            r6.setOrganizerDsid(r4)
            goto L53
        L52:
            r2 = 0
        L53:
            if (r2 == 0) goto L60
            r0.f59731b = r3
            Qj.h r5 = r5.f59728a
            java.lang.Object r5 = r5.emit(r2, r0)
            if (r5 != r1) goto L60
            return r1
        L60:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
