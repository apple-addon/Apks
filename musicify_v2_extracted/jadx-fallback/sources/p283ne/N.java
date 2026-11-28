package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends java.lang.Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p206je.C5155b f65918a;

    public N(p206je.C5155b r3) {
            r2 = this;
            r2.<init>()
            int r0 = r3.f61141b
            if (r0 == 0) goto Ld
            android.app.PendingIntent r0 = r3.f61142c
            if (r0 == 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            java.lang.String r1 = "ResolvableConnectionException can only be created with a connection result containing a resolution."
            p283ne.C5538m.a(r1, r0)
            r2.f65918a = r3
            return
    }
}
