package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19271c;

    public /* synthetic */ c0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19269a = r2
            r0.f19270b = r1
            r0.f19271c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            java.lang.Object r0 = r10.f19271c
            java.lang.Object r1 = r10.f19270b
            int r10 = r10.f19269a
            switch(r10) {
                case 0: goto Lac;
                default: goto L9;
            }
        L9:
            int r10 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
            r3 = r1
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r3 = (com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment) r3
            boolean r10 = r3.y1()
            if (r10 == 0) goto L9e
            z0.C0 r10 = r3.f43429d
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L24
            goto La9
        L24:
            java.lang.String r4 = r3.x1()
            android.os.Bundle r10 = r3.getArguments()
            r0 = 0
            if (r10 == 0) goto L37
            java.lang.String r1 = "key_intent_inline_contact_pwd"
            java.lang.String r10 = r10.getString(r1)
            r5 = r10
            goto L38
        L37:
            r5 = r0
        L38:
            android.os.Bundle r10 = r3.getArguments()
            if (r10 == 0) goto L46
            java.lang.String r1 = com.apple.android.music.utils.G.f51106c
            java.lang.String r10 = r10.getString(r1)
            r6 = r10
            goto L47
        L46:
            r6 = r0
        L47:
            if (r4 == 0) goto La9
            int r10 = r4.length()
            if (r10 != 0) goto L50
            goto La9
        L50:
            if (r5 == 0) goto La9
            int r10 = r5.length()
            if (r10 != 0) goto L59
            goto La9
        L59:
            if (r6 == 0) goto La9
            int r10 = r6.length()
            if (r10 != 0) goto L62
            goto La9
        L62:
            android.os.Bundle r10 = r3.getArguments()
            java.lang.String r1 = "key_intent_has_asktobuy_enabled"
            r2 = 0
            r7 = 1
            if (r10 == 0) goto L74
            boolean r10 = r10.containsKey(r1)
            if (r10 != r7) goto L74
            r8 = r7
            goto L75
        L74:
            r8 = r2
        L75:
            android.os.Bundle r10 = r3.getArguments()
            if (r10 == 0) goto L82
            boolean r10 = r10.getBoolean(r1)
            if (r10 != r7) goto L82
            r2 = r7
        L82:
            r3.z1(r7)
            androidx.lifecycle.C r10 = r3.getViewLifecycleOwner()
            java.lang.String r1 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r10, r1)
            androidx.lifecycle.x r10 = E.a.g(r10)
            r7 = r2
            b9.f0 r2 = new b9.f0
            r9 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r1 = 3
            Nj.C1699g.c(r10, r0, r0, r2, r1)
            goto La9
        L9e:
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            r3.A1(r10)
        La9:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lac:
            com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
            oi.l r1 = (p308oi.l) r1
            kotlin.Unit r10 = com.apple.android.music.settings2.model.SettingsViewModel.q(r1, r0)
            return r10
    }
}
