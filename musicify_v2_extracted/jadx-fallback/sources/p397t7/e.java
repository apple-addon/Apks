package p397t7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sa.C2141o f76116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Sa.C2142p f76117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.M f76118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.M f76119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.M f76120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p397t7.a f76121f;

    public e(U.L r3, boolean r4) {
            r2 = this;
            r2.<init>()
            Sa.o r0 = new Sa.o
            r1 = 11
            r0.<init>(r2, r1)
            r2.f76116a = r0
            Sa.p r0 = new Sa.p
            r1 = 10
            r0.<init>(r2, r1)
            r2.f76117b = r0
            Sb.K4 r0 = new Sb.K4
            r0.<init>(r4, r2)
            z0.M r0 = C4.f.f(r0)
            r2.f76118c = r0
            Sa.r r0 = new Sa.r
            r1 = 9
            r0.<init>(r3, r1)
            z0.M r0 = C4.f.f(r0)
            r2.f76119d = r0
            com.apple.android.music.collection.mediaapi.fragment.o1 r0 = new com.apple.android.music.collection.mediaapi.fragment.o1
            r1 = 1
            r0.<init>(r3, r1, r2)
            z0.M r3 = C4.f.f(r0)
            r2.f76120e = r3
            if (r4 == 0) goto L3e
            t7.a r3 = p397t7.a.Uber
            goto L40
        L3e:
            t7.a r3 = p397t7.a.Standard
        L40:
            r2.f76121f = r3
            return
    }

    public final float a() {
            r0 = this;
            z0.M r0 = r0.f76119d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }
}
