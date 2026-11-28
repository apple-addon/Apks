package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ p186ie.f f59801a = null;

    static {
            ie.f r0 = new ie.f
            r0.<init>()
            p186ie.f.f59801a = r0
            return
    }

    @Override // Ve.InterfaceC2599b
    public final java.lang.Object c(Ve.k r1) {
            r0 = this;
            java.lang.Object r0 = r1.k()
            android.os.Bundle r0 = (android.os.Bundle) r0
            java.lang.String r1 = "notification_data"
            android.os.Parcelable r0 = r0.getParcelable(r1)
            android.content.Intent r0 = (android.content.Intent) r0
            if (r0 == 0) goto L16
            ie.a r1 = new ie.a
            r1.<init>(r0)
            return r1
        L16:
            r0 = 0
            return r0
    }
}
