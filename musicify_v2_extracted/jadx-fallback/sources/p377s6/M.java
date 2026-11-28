package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends com.google.android.gms.internal.play_billing.BinderC4772i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.n3 f75260f;

    public M(com.google.android.gms.internal.play_billing.n3 r2) {
            r1 = this;
            java.lang.String r0 = "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideServiceCallback"
            r1.<init>(r0)
            r1.f75260f = r2
            return
    }

    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int r1, android.os.Parcel r2, android.os.Parcel r3) throws android.os.RemoteException {
            r0 = this;
            r3 = 1
            if (r1 != r3) goto L14
            int r1 = r2.readInt()
            com.google.android.gms.internal.play_billing.BinderC4772i.A(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.play_billing.n3 r0 = r0.f75260f
            r0.a(r1)
            return r3
        L14:
            r0 = 0
            return r0
    }
}
