package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends p227ke.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p227ke.a f3377m = null;
    public final java.lang.String l;

    static {
            ke.a$g r0 = new ke.a$g
            r0.<init>()
            Ee.h r1 = new Ee.h
            r1.<init>()
            ke.a r2 = new ke.a
            java.lang.String r3 = "Auth.Api.Identity.SignIn.API"
            r2.<init>(r3, r1, r0)
            Ee.l.f3377m = r2
            return
    }

    public l(android.app.Activity r7, Xd.s r8) {
            r6 = this;
            ke.f$a r5 = ke.f.a.f62878c
            ke.a r3 = Ee.l.f3377m
            r2 = r7
            r0 = r6
            r1 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.String r6 = Ee.o.a()
            r0.l = r6
            return
    }

    public l(android.content.Context r7, Xd.s r8) {
            r6 = this;
            ke.f$a r5 = ke.f.a.f62878c
            r2 = 0
            ke.a r3 = Ee.l.f3377m
            r0 = r6
            r1 = r7
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.String r6 = Ee.o.a()
            r0.l = r6
            return
    }

    public final java.lang.String e(android.content.Intent r5) throws p227ke.b {
            r4 = this;
            if (r5 == 0) goto L4f
            android.os.Parcelable$Creator<com.google.android.gms.common.api.Status> r4 = com.google.android.gms.common.api.Status.CREATOR
            java.lang.String r0 = "status"
            byte[] r0 = r5.getByteArrayExtra(r0)
            if (r0 != 0) goto Le
            r4 = 0
            goto L26
        Le:
            p283ne.C5538m.h(r4)
            android.os.Parcel r1 = android.os.Parcel.obtain()
            int r2 = r0.length
            r3 = 0
            r1.unmarshall(r0, r3, r2)
            r1.setDataPosition(r3)
            java.lang.Object r4 = r4.createFromParcel(r1)
            oe.c r4 = (p304oe.c) r4
            r1.recycle()
        L26:
            com.google.android.gms.common.api.Status r4 = (com.google.android.gms.common.api.Status) r4
            if (r4 == 0) goto L47
            boolean r0 = r4.a0()
            if (r0 == 0) goto L41
            java.lang.String r4 = "phone_number_hint_result"
            java.lang.String r4 = r5.getStringExtra(r4)
            if (r4 == 0) goto L39
            return r4
        L39:
            ke.b r4 = new ke.b
            com.google.android.gms.common.api.Status r5 = com.google.android.gms.common.api.Status.f52824g
            r4.<init>(r5)
            throw r4
        L41:
            ke.b r5 = new ke.b
            r5.<init>(r4)
            throw r5
        L47:
            ke.b r4 = new ke.b
            com.google.android.gms.common.api.Status r5 = com.google.android.gms.common.api.Status.f52826j
            r4.<init>(r5)
            throw r4
        L4f:
            ke.b r4 = new ke.b
            com.google.android.gms.common.api.Status r5 = com.google.android.gms.common.api.Status.f52824g
            r4.<init>(r5)
            throw r4
    }
}
