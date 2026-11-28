package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6607c;

    public /* synthetic */ G0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6605a = r2
            r0.f6606b = r1
            r0.f6607c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = r10.f6607c
            java.lang.Object r1 = r10.f6606b
            int r10 = r10.f6605a
            switch(r10) {
                case 0: goto L7a;
                case 1: goto L6c;
                case 2: goto L5e;
                default: goto L9;
            }
        L9:
            java.util.List r11 = (java.util.List) r11
            w0.p1 r2 = new w0.p1
            r10 = 0
            java.lang.Object r10 = r11.get(r10)
            r3 = r10
            java.lang.Long r3 = (java.lang.Long) r3
            r10 = 1
            java.lang.Object r4 = r11.get(r10)
            java.lang.Long r4 = (java.lang.Long) r4
            r5 = 2
            java.lang.Object r5 = r11.get(r5)
            java.lang.Long r5 = (java.lang.Long) r5
            ui.f r6 = new ui.f
            r7 = 3
            java.lang.Object r7 = r11.get(r7)
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r7, r8)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r9 = 4
            java.lang.Object r9 = r11.get(r9)
            kotlin.jvm.internal.l.e(r9, r8)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            r6.<init>(r7, r9, r10)
            r10 = 5
            java.lang.Object r10 = r11.get(r10)
            kotlin.jvm.internal.l.e(r10, r8)
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r7 = r10.intValue()
            r8 = r1
            w0.Z3 r8 = (p446w0.Z3) r8
            r9 = r0
            java.util.Locale r9 = (java.util.Locale) r9
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
        L5e:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            int r10 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r1 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r1
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = (com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM) r0
            r1.u1(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L6c:
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r10 = r0.invoke(r11)
            androidx.lifecycle.MediatorLiveData r1 = (androidx.lifecycle.MediatorLiveData) r1
            r1.setValue(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L7a:
            z0.S r11 = (p506z0.S) r11
            I.M0 r10 = new I.M0
            I.C0 r1 = (I.C0) r1
            I.C0$a r0 = (I.C0.a) r0
            r10.<init>(r1, r0)
            return r10
    }
}
