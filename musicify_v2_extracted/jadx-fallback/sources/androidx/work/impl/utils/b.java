package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34096c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f34094a = r2
            r0.f34095b = r1
            r0.f34096c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 1
            java.lang.Object r1 = r4.f34096c
            java.lang.Object r2 = r4.f34095b
            int r4 = r4.f34094a
            switch(r4) {
                case 0: goto L9c;
                case 1: goto L61;
                case 2: goto L55;
                case 3: goto L4c;
                case 4: goto L2e;
                default: goto La;
            }
        La:
            D7.q r2 = (D7.q) r2
            z0.t0 r4 = r2.f2738a
            java.lang.Object r4 = r4.getValue()
            D7.e r4 = (D7.e) r4
            if (r4 == 0) goto L28
            D7.h r1 = (D7.h) r1
            java.lang.String r2 = "row"
            kotlin.jvm.internal.l.g(r1, r2)
            D7.s r1 = r1.f2691a
            java.util.Set<D7.s> r4 = r4.f2685a
            boolean r4 = r4.contains(r1)
            if (r4 != r0) goto L28
            goto L29
        L28:
            r0 = 0
        L29:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        L2e:
            z0.D1 r2 = (p506z0.D1) r2
            java.lang.Object r4 = r2.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            z0.D1 r1 = (p506z0.D1) r1
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 * r4
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
            return r4
        L4c:
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment) r2
            com.apple.android.music.collection.fragment.DialogHostFragment$a r1 = (com.apple.android.music.collection.fragment.DialogHostFragment.a) r1
            kotlin.Unit r4 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.r1(r2, r1)
            return r4
        L55:
            int r4 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            Vb.B r2 = (Vb.B) r2
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r1 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r1
            r2.invoke(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L61:
            int r4 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r4 = r1.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r4 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r4
            java.lang.String r4 = r4.f43469a
            java.lang.String r0 = "target"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.length()
            if (r0 <= 0) goto L99
            java.util.regex.Pattern r0 = android.util.Patterns.EMAIL_ADDRESS
            java.util.regex.Matcher r4 = r0.matcher(r4)
            boolean r4 = r4.matches()
            if (r4 == 0) goto L99
            java.lang.Object r4 = r1.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r4 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r4
            java.lang.String r4 = r4.f43469a
            java.lang.Object r0 = r1.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r0 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r0
            java.lang.String r0 = r0.f43469a
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2 = (com.apple.android.music.icloud2.fragment.AddNewMemberFragment) r2
            r2.y1(r4, r0)
        L99:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L9c:
            N5.Z r2 = (N5.Z) r2
            androidx.work.impl.WorkDatabase r4 = r2.f13011c
            java.lang.String r3 = "getWorkDatabase(...)"
            kotlin.jvm.internal.l.f(r4, r3)
            N5.W r3 = new N5.W
            java.lang.String r1 = (java.lang.String) r1
            r3.<init>(r4, r1, r2, r0)
            r4.runInTransaction(r3)
            androidx.work.a r4 = r2.f13010b
            androidx.work.impl.WorkDatabase r0 = r2.f13011c
            java.util.List<N5.r> r1 = r2.f13013e
            N5.C1669u.b(r4, r0, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
