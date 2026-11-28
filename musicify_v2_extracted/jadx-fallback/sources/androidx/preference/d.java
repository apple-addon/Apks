package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements androidx.preference.Preference.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.preference.PreferenceGroup f33021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.preference.c f33022b;

    public d(androidx.preference.c r1, androidx.preference.PreferenceGroup r2) {
            r0 = this;
            r0.<init>()
            r0.f33022b = r1
            r0.f33021a = r2
            return
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(androidx.preference.Preference r2) {
            r1 = this;
            androidx.preference.PreferenceGroup r2 = r1.f33021a
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.f32955u0 = r0
            androidx.preference.c r1 = r1.f33022b
            android.os.Handler r2 = r1.f33015h
            androidx.preference.c$a r1 = r1.f33016i
            r2.removeCallbacks(r1)
            r2.post(r1)
            r1 = 1
            return r1
    }
}
