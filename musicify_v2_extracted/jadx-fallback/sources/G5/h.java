package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5038a;

    public /* synthetic */ h(int r1) {
            r0 = this;
            r0.f5038a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r27 = this;
            r0 = r27
            int r0 = r0.f5038a
            switch(r0) {
                case 0: goto L6a;
                case 1: goto L65;
                case 2: goto L60;
                case 3: goto L5b;
                case 4: goto L56;
                case 5: goto L51;
                case 6: goto L4c;
                case 7: goto L47;
                default: goto L7;
            }
        L7:
            r0 = 4284612846(0xff6200ee, double:2.116880013E-314)
            long r3 = F3.m.e(r0)
            r0 = 4281794739(0xff3700b3, double:2.115487683E-314)
            long r5 = F3.m.e(r0)
            r0 = 4278442694(0xff03dac6, double:2.113831553E-314)
            long r7 = F3.m.e(r0)
            r0 = 4278290310(0xff018786, double:2.113756265E-314)
            long r9 = F3.m.e(r0)
            long r11 = V0.C2558y.f23307e
            r0 = 4289724448(0xffb00020, double:2.11940548E-314)
            long r15 = F3.m.e(r0)
            long r19 = V0.C2558y.f23304b
            q0.o r2 = new q0.o
            r13 = r11
            r17 = r11
            r21 = r19
            r23 = r19
            r25 = r11
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25)
            return r2
        L47:
            androidx.lifecycle.MediatorLiveData r0 = com.apple.android.music.profiles2.GenericProfileViewModel.d()
            return r0
        L4c:
            w9.a r0 = com.apple.android.music.songcredits.SongCreditsViewModel.b()
            return r0
        L51:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitModalBottomSheetTheme r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.f()
            return r0
        L56:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.radio2.RadioViewModel.a()
            return r0
        L5b:
            int r0 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L60:
            com.google.gson.Gson r0 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b()
            return r0
        L65:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.q()
            return r0
        L6a:
            r0 = 0
            java.lang.Class<G5.i> r1 = G5.i.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.Throwable -> Lc1
            if (r1 == 0) goto L7e
            G5.g r2 = new G5.g     // Catch: java.lang.Throwable -> Lc1
            F5.d r3 = new F5.d     // Catch: java.lang.Throwable -> Lc1
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Lc1
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> Lc1
            goto L7f
        L7e:
            r2 = r0
        L7f:
            if (r2 == 0) goto Lc1
            androidx.window.extensions.layout.WindowLayoutComponent r2 = r2.a()     // Catch: java.lang.Throwable -> Lc1
            if (r2 == 0) goto Lc1
            F5.d r3 = new F5.d     // Catch: java.lang.Throwable -> Lc1
            r3.<init>(r1)     // Catch: java.lang.Throwable -> Lc1
            F5.f r1 = F5.f.f3888a     // Catch: java.lang.Throwable -> Lc1
            r1.getClass()     // Catch: java.lang.Throwable -> Lc1
            int r1 = F5.f.a()     // Catch: java.lang.Throwable -> Lc1
            r4 = 9
            if (r1 < r4) goto La0
            I5.f r1 = new I5.f     // Catch: java.lang.Throwable -> Lc1
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lc1
        L9e:
            r0 = r1
            goto Lc1
        La0:
            r4 = 6
            if (r1 < r4) goto La9
            I5.e r1 = new I5.e     // Catch: java.lang.Throwable -> Lc1
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lc1
            goto L9e
        La9:
            r4 = 2
            if (r1 < r4) goto Lb2
            I5.d r1 = new I5.d     // Catch: java.lang.Throwable -> Lc1
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lc1
            goto L9e
        Lb2:
            r4 = 1
            if (r1 != r4) goto Lbb
            I5.c r1 = new I5.c     // Catch: java.lang.Throwable -> Lc1
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lc1
            goto L9e
        Lbb:
            I5.a r1 = new I5.a     // Catch: java.lang.Throwable -> Lc1
            r1.<init>()     // Catch: java.lang.Throwable -> Lc1
            goto L9e
        Lc1:
            return r0
    }
}
