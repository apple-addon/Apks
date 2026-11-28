package p242la;

/* JADX INFO: renamed from: la.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5319a extends p258m7.c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f63843k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f63844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p020ai.t f63845j;

    /* JADX INFO: renamed from: la.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0757a {
        public static p242la.C5319a a(android.content.Context r6, java.lang.String r7, java.lang.Integer r8) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r6, r0)
                if (r7 == 0) goto Lc
                int r6 = com.apple.android.music.utils.F.o(r7)
                goto L13
            Lc:
                r0 = 2131099697(0x7f060031, float:1.7811755E38)
                int r6 = r6.getColor(r0)
            L13:
                com.apple.android.music.utils.F r0 = com.apple.android.music.utils.F.f51085a
                r0.getClass()
                float r0 = com.apple.android.music.utils.F.b(r6)
                r1 = 1036831949(0x3dcccccd, float:0.1)
                int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r1 > 0) goto L25
                r0 = r6
                goto L2f
            L25:
                r1 = 1058642330(0x3f19999a, float:0.6)
                float r0 = r0 * r1
                r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                int r0 = com.apple.android.music.utils.F.l(r0, r6, r1)
            L2f:
                m7.c$a r1 = p258m7.c.f65114g
                r1.getClass()
                r1 = 0
                boolean r1 = m7.c.a.b(r0, r1)
                int r8 = r8.intValue()
                java.lang.String r2 = p258m7.c.f65115h
                float r3 = com.apple.android.music.utils.F.b(r6)
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "fromArtistArtwork(): isDark: "
                r4.<init>(r5)
                r4.append(r1)
                java.lang.String r5 = ", luminance: "
                r4.append(r5)
                r4.append(r3)
                java.lang.String r3 = ", color string: "
                r4.append(r3)
                java.lang.String r3 = ", color: "
                java.lang.String r5 = ", adjustedBgColor: "
                J3.B.e(r4, r7, r3, r6, r5)
                r4.append(r0)
                java.lang.String r7 = ", keyColor: "
                r4.append(r7)
                r4.append(r8)
                java.lang.String r7 = r4.toString()
                com.google.android.exoplayer2.util.Log.d(r2, r7)
                la.a r7 = new la.a
                r7.<init>(r6, r0, r8, r1)
                return r7
        }
    }

    public C5319a(int r2, int r3, int r4, boolean r5) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r3, r5, r0)
            r1.f63844i = r4
            Ba.J r2 = new Ba.J
            r3 = 11
            r2.<init>(r1, r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.f63845j = r2
            return
    }

    public static p258m7.d e(p242la.C5319a r13) {
            m7.d r0 = super.a()
            int r2 = r0.f65124a
            m7.d r1 = new m7.d
            int r10 = r13.f63844i
            int r3 = r0.f65125b
            int r4 = r0.f65126c
            int r5 = r0.f65127d
            int r6 = r0.f65128e
            int r7 = r0.f65129f
            int r8 = r0.f65130g
            int r9 = r0.f65131h
            int r11 = r0.f65133j
            int r12 = r0.f65134k
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
    }

    @Override // p258m7.c
    public final p258m7.d a() {
            r0 = this;
            ai.t r0 = r0.f63845j
            java.lang.Object r0 = r0.getValue()
            m7.d r0 = (p258m7.d) r0
            return r0
    }
}
