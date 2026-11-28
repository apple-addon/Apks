package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5565c;

    public /* synthetic */ m(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f5563a = r2
            r0.f5564b = r1
            r0.f5565c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            java.lang.Object r0 = r2.f5565c
            java.lang.Object r1 = r2.f5564b
            int r2 = r2.f5563a
            switch(r2) {
                case 0: goto L51;
                case 1: goto L49;
                case 2: goto L40;
                case 3: goto L2c;
                case 4: goto L18;
                default: goto L9;
            }
        L9:
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            r2 = 13
            d1.a r0 = (p069d1.a) r0
            r0.a(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L18:
            com.apple.android.music.player2.m r2 = com.apple.android.music.player2.EnumC3996m.SUBTITLES
            com.apple.android.music.player2.p r0 = (com.apple.android.music.player2.EnumC3999p) r0
            int r0 = r0.getId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oi.p r1 = (p308oi.p) r1
            r1.invoke(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L2c:
            int r2 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment) r1
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r2 = r1.x1()
            com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.t1()
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r0 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b) r0
            r2.performAction(r1, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L40:
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r0 = (java.lang.String) r0
            java.io.File r2 = J2.a.d(r1, r0)
            return r2
        L49:
            Pj.h r1 = (Pj.h) r1
            r1.e(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L51:
            Gj.n r1 = (Gj.n) r1
            java.lang.String r0 = (java.lang.String) r0
            Gj.k r2 = r1.b(r0)
            return r2
    }
}
