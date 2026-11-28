package Fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f4373c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.Set<Ed.c> f4374d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Fd.a f4375e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Fd.a f4376f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f4377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f4378b;

    static {
            java.lang.String r0 = "hts/frbslgiggolai.o/0clgbthfra=snpoo"
            java.lang.String r1 = "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3"
            java.lang.String r0 = Fd.d.m(r0, r1)
            Fd.a.f4373c = r0
            java.lang.String r1 = "hts/frbslgigp.ogepscmv/ieo/eaybtho"
            java.lang.String r2 = "tp:/ieaeogn-agolai.o/1frlglgc/aclg"
            java.lang.String r1 = Fd.d.m(r1, r2)
            java.lang.String r2 = "AzSCki82AwsLzKd5O8zo"
            java.lang.String r3 = "IayckHiZRO1EFl1aGoK"
            java.lang.String r2 = Fd.d.m(r2, r3)
            java.util.HashSet r3 = new java.util.HashSet
            Ed.c r4 = new Ed.c
            java.lang.String r5 = "proto"
            r4.<init>(r5)
            Ed.c r5 = new Ed.c
            java.lang.String r6 = "json"
            r5.<init>(r6)
            Ed.c[] r4 = new Ed.c[]{r4, r5}
            java.util.List r4 = java.util.Arrays.asList(r4)
            r3.<init>(r4)
            java.util.Set r3 = java.util.Collections.unmodifiableSet(r3)
            Fd.a.f4374d = r3
            Fd.a r3 = new Fd.a
            r4 = 0
            r3.<init>(r0, r4)
            Fd.a.f4375e = r3
            Fd.a r0 = new Fd.a
            r0.<init>(r1, r2)
            Fd.a.f4376f = r0
            return
    }

    public a(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f4377a = r1
            r0.f4378b = r2
            return
    }

    public static Fd.a a(byte[] r3) {
            java.lang.String r0 = new java.lang.String
            java.lang.String r1 = "UTF-8"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            r0.<init>(r3, r1)
            java.lang.String r3 = "1$"
            boolean r3 = r0.startsWith(r3)
            if (r3 == 0) goto L4e
            r3 = 2
            java.lang.String r0 = r0.substring(r3)
            java.lang.String r1 = "\\"
            java.lang.String r1 = java.util.regex.Pattern.quote(r1)
            java.lang.String[] r0 = r0.split(r1, r3)
            int r1 = r0.length
            if (r1 != r3) goto L46
            r3 = 0
            r3 = r0[r3]
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L3e
            r1 = 1
            r0 = r0[r1]
            Fd.a r1 = new Fd.a
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L3a
            r0 = 0
        L3a:
            r1.<init>(r3, r0)
            return r1
        L3e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Missing endpoint in CCTDestination extras"
            r3.<init>(r0)
            throw r3
        L46:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Extra is not a valid encoded LegacyFlgDestination"
            r3.<init>(r0)
            throw r3
        L4e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Version marker missing from extras"
            r3.<init>(r0)
            throw r3
    }
}
