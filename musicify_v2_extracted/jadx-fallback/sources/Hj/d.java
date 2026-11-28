package Hj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Re.Q, Ed.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6554a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f6554a = r1
            r0.<init>()
            return
    }

    public static final O4.C1812w b(android.view.View r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            O4.w r1 = O4.Q.a(r1)
            return r1
    }

    public static final boolean c(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof com.apple.android.music.mediaapi.models.Concert
            r2 = 1
            if (r1 != 0) goto L19
            java.lang.String r3 = r3.getTitle()
            if (r3 == 0) goto L15
            int r3 = r3.length()
            if (r3 != 0) goto L16
        L15:
            r0 = r2
        L16:
            r3 = r0 ^ 1
            return r3
        L19:
            com.apple.android.music.mediaapi.models.Concert r3 = (com.apple.android.music.mediaapi.models.Concert) r3
            java.lang.String r1 = r3.getTitle()
            if (r1 == 0) goto L35
            int r1 = r1.length()
            if (r1 != 0) goto L28
            goto L35
        L28:
            java.time.LocalDateTime r1 = r3.getStartLocalDateTime()
            if (r1 == 0) goto L35
            java.time.ZoneId r3 = r3.getZoneId()
            if (r3 == 0) goto L35
            return r2
        L35:
            return r0
    }

    public static final long d(long r2) {
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto Lb
            int r2 = Hj.a.f6551d
            long r2 = Hj.a.f6550c
            return r2
        Lb:
            int r2 = Hj.a.f6551d
            long r2 = Hj.a.f6549b
            return r2
    }

    public static final long e(long r7, long r9, Hj.c r11) {
            long r0 = r7 - r9
            long r2 = r0 ^ r7
            long r4 = r0 ^ r9
            long r4 = ~r4
            long r2 = r2 & r4
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L3c
            Hj.c r2 = Hj.c.MILLISECONDS
            int r3 = r11.compareTo(r2)
            if (r3 >= 0) goto L33
            r0 = 1
            long r0 = Gj.f.g(r0, r2, r11)
            long r3 = r7 / r0
            long r5 = r9 / r0
            long r3 = r3 - r5
            long r7 = r7 % r0
            long r9 = r9 % r0
            long r7 = r7 - r9
            int r9 = Hj.a.f6551d
            long r9 = Gj.C1149a.v(r3, r2)
            long r7 = Gj.C1149a.v(r7, r11)
            long r7 = Hj.a.s(r9, r7)
            return r7
        L33:
            long r7 = d(r0)
            long r7 = Hj.a.v(r7)
            return r7
        L3c:
            long r7 = Gj.C1149a.v(r0, r11)
            return r7
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f6554a
            switch(r2) {
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.B()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.L5 r2 = com.google.android.gms.internal.measurement.L5.f53551b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.P5 r2 = (com.google.android.gms.internal.measurement.P5) r2
            boolean r2 = r2.h()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // Ed.g
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            com.google.android.gms.internal.play_billing.X2 r1 = (com.google.android.gms.internal.play_billing.X2) r1
            byte[] r0 = r1.b()
            return r0
    }
}
