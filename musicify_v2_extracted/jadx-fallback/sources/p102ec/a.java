package p102ec;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends android.telephony.PhoneStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p102ec.b f57215a;

    public a(p102ec.b r1) {
            r0 = this;
            r0.f57215a = r1
            r0.<init>()
            return
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCellInfoChanged(java.util.List<android.telephony.CellInfo> r4) {
            r3 = this;
            super.onCellInfoChanged(r4)
            ec.b r0 = p102ec.b.INSTANCE
            r4.size()
            java.util.Iterator r0 = r4.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.next()
            android.telephony.CellInfo r1 = (android.telephony.CellInfo) r1
            ec.b r2 = p102ec.b.INSTANCE
            r1.toString()
            goto Lc
        L1e:
            ec.b r3 = r3.f57215a
            Xh.d r3 = p102ec.b.e(r3)
            r3.c(r4)
            return
    }

    @Override // android.telephony.PhoneStateListener
    public final void onDataConnectionStateChanged(int r9, int r10) {
            r8 = this;
            super.onDataConnectionStateChanged(r9, r10)
            ec.b r9 = p102ec.b.INSTANCE
            ec.b r8 = r8.f57215a
            Xh.d r8 = p102ec.b.g(r8)
            r9 = 20
            java.lang.String r0 = "5G"
            java.lang.String r1 = "2G"
            java.lang.String r2 = "3G"
            java.lang.String r3 = "4G"
            java.lang.String r4 = ""
            if (r10 == r9) goto L24
            switch(r10) {
                case 1: goto L22;
                case 2: goto L22;
                case 3: goto L20;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L20;
                case 7: goto L22;
                case 8: goto L20;
                case 9: goto L20;
                case 10: goto L20;
                case 11: goto L22;
                case 12: goto L20;
                case 13: goto L1e;
                case 14: goto L20;
                case 15: goto L20;
                default: goto L1c;
            }
        L1c:
            r9 = r4
            goto L25
        L1e:
            r9 = r3
            goto L25
        L20:
            r9 = r2
            goto L25
        L22:
            r9 = r1
            goto L25
        L24:
            r9 = r0
        L25:
            r5 = 18
            if (r10 != r5) goto L2d
            com.apple.android.music.metrics.f$d r9 = com.apple.android.music.metrics.f.d.IWLAN
            goto L86
        L2d:
            int r10 = r9.hashCode()
            r5 = 1
            r6 = 2
            r7 = 3
            if (r10 == 0) goto L67
            r4 = 1621(0x655, float:2.272E-42)
            if (r10 == r4) goto L5f
            r1 = 1652(0x674, float:2.315E-42)
            if (r10 == r1) goto L57
            r1 = 1683(0x693, float:2.358E-42)
            if (r10 == r1) goto L4f
            r1 = 1714(0x6b2, float:2.402E-42)
            if (r10 == r1) goto L47
            goto L6f
        L47:
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L6f
            r9 = r7
            goto L70
        L4f:
            boolean r9 = r9.equals(r3)
            if (r9 == 0) goto L6f
            r9 = r6
            goto L70
        L57:
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L6f
            r9 = r5
            goto L70
        L5f:
            boolean r9 = r9.equals(r1)
            if (r9 == 0) goto L6f
            r9 = 0
            goto L70
        L67:
            boolean r9 = r9.equals(r4)
            if (r9 == 0) goto L6f
            r9 = 4
            goto L70
        L6f:
            r9 = -1
        L70:
            if (r9 == 0) goto L84
            if (r9 == r5) goto L81
            if (r9 == r6) goto L7e
            if (r9 == r7) goto L7b
            com.apple.android.music.metrics.f$d r9 = com.apple.android.music.metrics.f.d.UNKNOWN
            goto L86
        L7b:
            com.apple.android.music.metrics.f$d r9 = com.apple.android.music.metrics.f.d.NR
            goto L86
        L7e:
            com.apple.android.music.metrics.f$d r9 = com.apple.android.music.metrics.f.d.LTE
            goto L86
        L81:
            com.apple.android.music.metrics.f$d r9 = com.apple.android.music.metrics.f.d.RAT_3G
            goto L86
        L84:
            com.apple.android.music.metrics.f$d r9 = com.apple.android.music.metrics.f.d.RAT_2G
        L86:
            r8.c(r9)
            return
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthsChanged(android.telephony.SignalStrength r2) {
            r1 = this;
            super.onSignalStrengthsChanged(r2)
            ec.b r0 = p102ec.b.INSTANCE
            ec.b r1 = r1.f57215a
            Xh.d r1 = p102ec.b.n(r1)
            r1.c(r2)
            return
    }
}
