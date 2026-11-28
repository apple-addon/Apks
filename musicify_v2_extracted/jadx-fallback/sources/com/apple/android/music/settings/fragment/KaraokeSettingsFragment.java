package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/settings/fragment/KaraokeSettingsFragment;", "Lcom/apple/android/music/settings/fragment/BasePreferenceFragment;", "Landroidx/preference/Preference$c;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KaraokeSettingsFragment extends com.apple.android.music.settings.fragment.BasePreferenceFragment implements androidx.preference.Preference.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.Object f49160k;

    public KaraokeSettingsFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.preference.Preference.c
    public final void E(androidx.preference.Preference r5, java.io.Serializable r6) {
            r4 = this;
            java.lang.String r0 = "preference"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "newValue"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r0 = 1
            if (r6 != 0) goto L19
            androidx.preference.CheckBoxPreference r5 = (androidx.preference.CheckBoxPreference) r5
            r5.H(r0)
            return
        L19:
            java.lang.Object r4 = r4.f49160k
            if (r4 == 0) goto L7a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L25:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L7a
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r1 = r6.getKey()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r6 = r6.getValue()
            androidx.preference.CheckBoxPreference r6 = (androidx.preference.CheckBoxPreference) r6
            java.lang.String r2 = r6.f32946x
            java.lang.String r3 = r5.f32946x
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L50
            r1 = 0
            r6.H(r1)
            goto L25
        L50:
            java.lang.String r2 = r6.f32946x
            java.lang.String r3 = r5.f32946x
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L25
            r6.H(r0)
            ja.i0 r6 = p202ja.C5120i0.f60834a
            monitor-enter(r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L77
            p202ja.C5120i0.f60846n = r2     // Catch: java.lang.Throwable -> L77
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L77
            monitor-exit(r6)
            ja.E0 r6 = p202ja.C5120i0.h()
            O2.e$a<java.lang.Integer> r2 = p202ja.C5120i0.f60835b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.h(r2, r1)
            goto L25
        L77:
            r4 = move-exception
            monitor-exit(r6)
            throw r4
        L7a:
            return
    }

    @Override // androidx.preference.b, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r7) {
            r6 = this;
            super.onCreate(r7)
            W4.f r7 = r6.f32998b
            r0 = 2132017348(0x7f1400c4, float:1.9672972E38)
            java.lang.String r0 = r6.getString(r0)
            r7.f24765f = r0
            r0 = 0
            r7.f24762c = r0
            r7 = 2132279315(0x7f180013, float:2.0204304E38)
            r6.d1(r7)
            r7 = 2132017314(0x7f1400a2, float:1.9672903E38)
            java.lang.String r7 = r6.getString(r7)
            androidx.preference.Preference r7 = r6.r0(r7)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.preference.CheckBoxPreference"
            kotlin.jvm.internal.l.e(r7, r0)
            androidx.preference.CheckBoxPreference r7 = (androidx.preference.CheckBoxPreference) r7
            r1 = 2132017316(0x7f1400a4, float:1.9672907E38)
            java.lang.String r1 = r6.getString(r1)
            androidx.preference.Preference r1 = r6.r0(r1)
            kotlin.jvm.internal.l.e(r1, r0)
            androidx.preference.CheckBoxPreference r1 = (androidx.preference.CheckBoxPreference) r1
            r2 = 2132017315(0x7f1400a3, float:1.9672905E38)
            java.lang.String r2 = r6.getString(r2)
            androidx.preference.Preference r2 = r6.r0(r2)
            kotlin.jvm.internal.l.e(r2, r0)
            androidx.preference.CheckBoxPreference r2 = (androidx.preference.CheckBoxPreference) r2
            kotlin.Pair r0 = new kotlin.Pair
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.<init>(r3, r7)
            kotlin.Pair r7 = new kotlin.Pair
            r3 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r7.<init>(r4, r1)
            kotlin.Pair r1 = new kotlin.Pair
            r4 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r1.<init>(r5, r2)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r0, r7, r1}
            java.util.Map r7 = p042bi.H.s(r7)
            r6.f49160k = r7
            int r7 = p202ja.C5120i0.b()
            java.lang.Object r0 = r6.f49160k
            if (r0 == 0) goto La8
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L81:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto La8
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r1 = r1.getValue()
            androidx.preference.CheckBoxPreference r1 = (androidx.preference.CheckBoxPreference) r1
            if (r2 != r7) goto La1
            r2 = r3
            goto La2
        La1:
            r2 = r4
        La2:
            r1.H(r2)
            r1.f32929e = r6
            goto L81
        La8:
            W4.f r6 = r6.f32998b
            androidx.preference.PreferenceScreen r6 = r6.f24766g
            java.util.ArrayList r7 = r6.f32951q0
            int r7 = r7.size()
        Lb2:
            if (r4 >= r7) goto Lbe
            androidx.preference.Preference r0 = r6.I(r4)
            O1.q.i(r0)
            int r4 = r4 + 1
            goto Lb2
        Lbe:
            return
    }
}
