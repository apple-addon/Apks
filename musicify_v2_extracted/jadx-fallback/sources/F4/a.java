package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p450w4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f3822a;

    public a() {
            r1 = this;
            r1.<init>()
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f3822a = r0
            return
    }

    @Override // p450w4.n
    public final void b(byte[] r11, int r12, int r13, w4.n.b r14, C3.InterfaceC0997o<p450w4.c> r15) {
            r10 = this;
            r14 = 8
            int r13 = r13 + r12
            C3.K r10 = r10.f3822a
            r10.L(r11, r13)
            r10.N(r12)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L10:
            int r11 = r10.a()
            if (r11 <= 0) goto Lac
            int r11 = r10.a()
            r12 = 0
            r13 = 1
            if (r11 < r14) goto L20
            r11 = r13
            goto L21
        L20:
            r11 = r12
        L21:
            java.lang.String r0 = "Incomplete Mp4Webvtt Top Level box header found."
            F3.m.m(r0, r11)
            int r11 = r10.m()
            int r0 = r10.m()
            r2 = 1987343459(0x76747463, float:1.2395323E33)
            if (r0 != r2) goto La6
            int r11 = r11 - r14
            r0 = 0
            r2 = r0
            r3 = r2
        L37:
            if (r11 <= 0) goto L81
            if (r11 < r14) goto L3d
            r4 = r13
            goto L3e
        L3d:
            r4 = r12
        L3e:
            java.lang.String r5 = "Incomplete vtt cue box header found."
            F3.m.m(r5, r4)
            int r4 = r10.m()
            int r5 = r10.m()
            int r11 = r11 + (-8)
            int r4 = r4 - r14
            byte[] r6 = r10.f1638a
            int r7 = r10.f1639b
            int r8 = C3.d0.f1720a
            java.lang.String r8 = new java.lang.String
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8
            r8.<init>(r6, r7, r4, r9)
            r10.O(r4)
            int r11 = r11 - r4
            r4 = 1937011815(0x73747467, float:1.9367696E31)
            if (r5 != r4) goto L71
            F4.f$d r3 = new F4.f$d
            r3.<init>()
            F4.f.e(r8, r3)
            B3.a$a r3 = r3.a()
            goto L37
        L71:
            r4 = 1885436268(0x7061796c, float:2.7912367E29)
            if (r5 != r4) goto L37
            java.lang.String r2 = r8.trim()
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            android.text.SpannedString r2 = F4.f.f(r0, r2, r4)
            goto L37
        L81:
            if (r2 != 0) goto L85
            java.lang.String r2 = ""
        L85:
            if (r3 == 0) goto L90
            r3.f851a = r2
            r3.f852b = r0
            B3.a r11 = r3.a()
            goto La1
        L90:
            java.util.regex.Pattern r11 = F4.f.f3846a
            F4.f$d r11 = new F4.f$d
            r11.<init>()
            r11.f3861c = r2
            B3.a$a r11 = r11.a()
            B3.a r11 = r11.a()
        La1:
            r1.add(r11)
            goto L10
        La6:
            int r11 = r11 - r14
            r10.O(r11)
            goto L10
        Lac:
            w4.c r0 = new w4.c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r1, r2, r4)
            r15.accept(r0)
            return
    }
}
