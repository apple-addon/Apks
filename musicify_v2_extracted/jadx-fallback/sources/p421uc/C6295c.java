package p421uc;

/* JADX INFO: renamed from: uc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6295c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f76590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76591b;

    public C6295c(android.content.Context r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f76590a = r2
            r0.f76591b = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r3 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            r5 = r5 & 3
            r0 = 2
            if (r5 != r0) goto L19
            boolean r5 = r4.j()
            if (r5 != 0) goto L14
            goto L19
        L14:
            r4.I()
            goto La7
        L19:
            uc.J r5 = p421uc.J.f76574c
            r5.getClass()
            O2.e$a<java.lang.String> r0 = p421uc.J.f76576e
            r1 = 1333953144(0x4f828278, float:4.379177E9)
            r4.z(r1)
            r1 = -534706435(0xffffffffe02106fd, float:-4.641296E19)
            r4.z(r1)
            z0.T r1 = X2.j.f25518c
            java.lang.Object r1 = r4.y(r1)
            if (r1 == 0) goto Laa
            O2.e r1 = (O2.e) r1
            r4.N()
            java.lang.Object r0 = r1.c(r0)
            r4.N()
            java.lang.String r0 = (java.lang.String) r0
            java.util.List r0 = p474x9.a2.c(r0)
            r1 = 0
            if (r0 == 0) goto L57
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L53
            goto L54
        L53:
            r0 = r1
        L54:
            if (r0 == 0) goto L57
            goto L59
        L57:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r3.f76590a
        L59:
            if (r0 == 0) goto L60
            java.util.ArrayList r5 = r5.j(r0)
            goto L61
        L60:
            r5 = r1
        L61:
            r0 = 6
            if (r5 == 0) goto L79
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L6b
            goto L79
        L6b:
            r3 = 1470963269(0x57ad1e45, float:3.8069104E14)
            r4.P(r3)
            r3 = 4
            p421uc.G.e(r5, r1, r4, r0, r3)
            r4.J()
            goto La7
        L79:
            r1 = 1471145704(0x57afe6e8, float:3.8681254E14)
            r4.P(r1)
            mc.O r1 = p263mc.O.f65263a
            r1.getClass()
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            android.content.Context r3 = r3.f76591b
            if (r1 != 0) goto L99
            r1 = 2132017671(0x7f140207, float:1.9673627E38)
            java.lang.String r3 = r3.getString(r1)
            goto La0
        L99:
            r1 = 2132017670(0x7f140206, float:1.9673625E38)
            java.lang.String r3 = r3.getString(r1)
        La0:
            r1 = 0
            p421uc.G.e(r5, r3, r4, r0, r1)
            r4.J()
        La7:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Laa:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "null cannot be cast to non-null type androidx.datastore.preferences.core.Preferences"
            r3.<init>(r4)
            throw r3
    }
}
