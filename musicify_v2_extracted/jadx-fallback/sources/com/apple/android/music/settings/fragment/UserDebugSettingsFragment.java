package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class UserDebugSettingsFragment extends com.apple.android.music.settings.fragment.BasePreferenceFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.preference.Preference f49169k;

    public UserDebugSettingsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void e1(androidx.fragment.app.ActivityC2871t r3, androidx.preference.Preference r4) {
            r0 = 0
            java.lang.String r1 = r4.f32946x
            r2 = 2132017379(0x7f1400e3, float:1.9673035E38)
            java.lang.String r2 = r3.getString(r2)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L12
            goto L98
        L12:
            r1 = 2132017382(0x7f1400e6, float:1.967304E38)
            java.lang.String r1 = r3.getString(r1)
            java.lang.String r4 = r4.f32946x
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L31
            int r4 = Oa.o.f14912a
            java.lang.Thread r4 = new java.lang.Thread
            Oa.j r1 = new Oa.j
            r1.<init>(r3, r0)
            r4.<init>(r1)
            r4.start()
            return
        L31:
            r1 = 2132017384(0x7f1400e8, float:1.9673045E38)
            java.lang.String r1 = r3.getString(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L4e
            int r4 = Oa.o.f14912a
            java.lang.Thread r4 = new java.lang.Thread
            Oa.l r0 = new Oa.l
            r0.<init>(r3)
            r4.<init>(r0)
            r4.start()
            return
        L4e:
            r1 = 2132017381(0x7f1400e5, float:1.9673039E38)
            java.lang.String r1 = r3.getString(r1)
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L6b
            int r4 = Oa.o.f14912a
            java.lang.Thread r4 = new java.lang.Thread
            Oa.k r1 = new Oa.k
            r1.<init>(r3, r0)
            r4.<init>(r1)
            r4.start()
            return
        L6b:
            r0 = 2132017380(0x7f1400e4, float:1.9673037E38)
            java.lang.String r0 = r3.getString(r0)
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L7c
            Oa.o.d(r3)
            return
        L7c:
            r0 = 2132017383(0x7f1400e7, float:1.9673043E38)
            java.lang.String r0 = r3.getString(r0)
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L98
            int r4 = Oa.o.f14912a
            java.lang.Thread r4 = new java.lang.Thread
            Oa.n r0 = new Oa.n
            r0.<init>(r3)
            r4.<init>(r0)
            r4.start()
        L98:
            return
    }

    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            W4.f r2 = r1.f32998b
            r0 = 2132017348(0x7f1400c4, float:1.9672972E38)
            java.lang.String r0 = r1.getString(r0)
            r2.f24765f = r0
            r0 = 0
            r2.f24762c = r0
            r2 = 2132279326(0x7f18001e, float:2.0204326E38)
            r1.d1(r2)
            r2 = 2132017383(0x7f1400e7, float:1.9673043E38)
            java.lang.String r2 = r1.getString(r2)
            androidx.preference.Preference r2 = r1.r0(r2)
            if (r2 == 0) goto L2b
            com.apple.android.music.settings.fragment.r r0 = new com.apple.android.music.settings.fragment.r
            r0.<init>(r1, r2)
            r2.f32931f = r0
        L2b:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onRequestPermissionsResult(int r1, java.lang.String[] r2, int[] r3) {
            r0 = this;
            super.onRequestPermissionsResult(r1, r2, r3)
            r2 = 35
            if (r1 == r2) goto L8
            goto L1b
        L8:
            androidx.fragment.app.t r1 = r0.getActivity()
            if (r1 == 0) goto L1b
            androidx.preference.Preference r1 = r0.f49169k
            if (r1 == 0) goto L1b
            androidx.fragment.app.t r1 = r0.getActivity()
            androidx.preference.Preference r0 = r0.f49169k
            e1(r1, r0)
        L1b:
            return
    }
}
