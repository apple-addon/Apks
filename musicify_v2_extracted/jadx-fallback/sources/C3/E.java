package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends android.telephony.TelephonyCallback implements android.telephony.TelephonyCallback.DisplayInfoListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.F f1615a;

    public E(C3.F r1) {
            r0 = this;
            r0.<init>()
            r0.f1615a = r1
            return
    }

    public final void onDisplayInfoChanged(android.telephony.TelephonyDisplayInfo r3) {
            r2 = this;
            int r3 = r3.getOverrideNetworkType()
            r0 = 3
            r1 = 5
            if (r3 == r0) goto L10
            r0 = 4
            if (r3 == r0) goto L10
            if (r3 != r1) goto Le
            goto L10
        Le:
            r3 = 0
            goto L11
        L10:
            r3 = 1
        L11:
            C3.F r2 = r2.f1615a
            if (r3 == 0) goto L17
            r1 = 10
        L17:
            r2.c(r1)
            return
    }
}
