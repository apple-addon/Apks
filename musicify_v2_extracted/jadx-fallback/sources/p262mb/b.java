package p262mb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p262mb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p144gc.a f65188a;

    public b() {
            r2 = this;
            gc.a r0 = p144gc.a.f58706a
            r2.<init>()
            mb.c r1 = p262mb.c.f65189a
            Qj.z0.a(r1)
            r2.f65188a = r0
            return
    }

    @Override // p262mb.a
    public final boolean a(android.content.Context r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r4.getSystemService(r1)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            if (r1 != 0) goto Lf
            return r0
        Lf:
            android.net.Network r2 = r1.getActiveNetwork()
            if (r2 != 0) goto L16
            return r0
        L16:
            android.net.NetworkCapabilities r1 = r1.getNetworkCapabilities(r2)
            if (r1 != 0) goto L1d
            return r0
        L1d:
            r2 = 1
            r1.hasTransport(r2)
            boolean r3 = r3.i(r4, r1)
            if (r3 == 0) goto L2e
            boolean r3 = r1.hasTransport(r2)
            if (r3 == 0) goto L2e
            return r2
        L2e:
            return r0
    }

    @Override // p262mb.a
    public final boolean b(android.content.Context r1) {
            r0 = this;
            if (r1 != 0) goto L3
            goto L15
        L3:
            android.telephony.TelephonyManager r0 = p262mb.a.c(r1)
            if (r0 != 0) goto La
            goto L15
        La:
            int r0 = r0.getSimState()
            if (r0 == 0) goto L15
            r1 = 1
            if (r0 != r1) goto L14
            goto L15
        L14:
            return r1
        L15:
            r0 = 0
            return r0
    }

    @Override // p262mb.a
    public final java.lang.String d(android.content.Context r6) {
            r5 = this;
            java.lang.String r0 = ""
            if (r6 != 0) goto L6
            goto L7c
        L6:
            boolean r1 = r5.a(r6)
            if (r1 == 0) goto Lf
            java.lang.String r5 = "WiFi"
            return r5
        Lf:
            java.lang.String r1 = "connectivity"
            java.lang.Object r2 = r6.getSystemService(r1)
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
            android.net.Network r3 = r2.getActiveNetwork()
            r4 = 0
            if (r3 == 0) goto L23
            android.net.NetworkCapabilities r2 = r2.getNetworkCapabilities(r3)
            goto L24
        L23:
            r2 = r4
        L24:
            if (r2 == 0) goto L30
            r3 = 4
            boolean r2 = r2.hasTransport(r3)
            if (r2 == 0) goto L30
            java.lang.String r5 = "VPN"
            return r5
        L30:
            java.lang.Object r2 = r6.getSystemService(r1)
            android.net.ConnectivityManager r2 = (android.net.ConnectivityManager) r2
            android.net.Network r3 = r2.getActiveNetwork()
            if (r3 == 0) goto L40
            android.net.NetworkCapabilities r4 = r2.getNetworkCapabilities(r3)
        L40:
            if (r4 == 0) goto L4c
            r2 = 3
            boolean r2 = r4.hasTransport(r2)
            if (r2 == 0) goto L4c
            java.lang.String r5 = "Ethernet"
            return r5
        L4c:
            boolean r5 = r5.e(r6)
            if (r5 == 0) goto L7c
            java.lang.Object r5 = r6.getSystemService(r1)
            android.net.ConnectivityManager r5 = (android.net.ConnectivityManager) r5
            android.net.NetworkInfo r5 = r5.getActiveNetworkInfo()
            if (r5 == 0) goto L7c
            boolean r6 = r5.isConnected()
            if (r6 == 0) goto L7c
            int r5 = r5.getSubtype()
            r6 = 20
            if (r5 == r6) goto L79
            switch(r5) {
                case 1: goto L76;
                case 2: goto L76;
                case 3: goto L73;
                case 4: goto L76;
                case 5: goto L73;
                case 6: goto L73;
                case 7: goto L76;
                case 8: goto L73;
                case 9: goto L73;
                case 10: goto L73;
                case 11: goto L76;
                case 12: goto L73;
                case 13: goto L70;
                case 14: goto L73;
                case 15: goto L73;
                default: goto L6f;
            }
        L6f:
            return r0
        L70:
            java.lang.String r5 = "4G"
            return r5
        L73:
            java.lang.String r5 = "3G"
            return r5
        L76:
            java.lang.String r5 = "2G"
            return r5
        L79:
            java.lang.String r5 = "5G"
            return r5
        L7c:
            return r0
    }

    @Override // p262mb.a
    public final boolean e(android.content.Context r4) {
            r3 = this;
            java.util.Objects.toString(r4)
            r0 = 0
            if (r4 != 0) goto L7
            return r0
        L7:
            java.lang.String r1 = "connectivity"
            java.lang.Object r1 = r4.getSystemService(r1)
            android.net.ConnectivityManager r1 = (android.net.ConnectivityManager) r1
            if (r1 != 0) goto L12
            return r0
        L12:
            android.net.Network r2 = r1.getActiveNetwork()
            if (r2 != 0) goto L19
            return r0
        L19:
            android.net.NetworkCapabilities r1 = r1.getNetworkCapabilities(r2)
            if (r1 != 0) goto L20
            return r0
        L20:
            boolean r2 = r1.hasTransport(r0)
            boolean r3 = r3.i(r4, r1)
            if (r3 == 0) goto L2e
            if (r2 == 0) goto L2e
            r3 = 1
            return r3
        L2e:
            return r0
    }

    @Override // p262mb.a
    public final boolean g(android.content.Context r7) {
            r6 = this;
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r7.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            android.net.Network r2 = r0.getActiveNetwork()
            if (r2 != 0) goto L13
            return r1
        L13:
            android.net.NetworkCapabilities r0 = r0.getNetworkCapabilities(r2)
            if (r0 != 0) goto L1a
            return r1
        L1a:
            r2 = 1
            boolean r3 = r0.hasTransport(r2)
            boolean r4 = r0.hasTransport(r1)
            r5 = 3
            boolean r5 = r0.hasTransport(r5)
            boolean r6 = r6.i(r7, r0)
            if (r6 == 0) goto L35
            if (r4 != 0) goto L34
            if (r3 != 0) goto L34
            if (r5 == 0) goto L35
        L34:
            return r2
        L35:
            return r1
    }

    @Override // p262mb.a
    public final boolean h(android.content.Context r2) {
            r1 = this;
            gc.a r0 = r1.f65188a
            r0.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.getUseCellularData(r2)
            if (r0 == 0) goto L1a
            boolean r0 = r1.e(r2)
            if (r0 != 0) goto L20
        L1a:
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L22
        L20:
            r1 = 1
            return r1
        L22:
            r1 = 0
            return r1
    }

    public final boolean i(android.content.Context r3, android.net.NetworkCapabilities r4) {
            r2 = this;
            H1.n.e()
            boolean r0 = Pb.f.a()
            r1 = 12
            if (r0 != 0) goto L43
            gc.a r2 = r2.f65188a
            r2.getClass()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r3, r2)
            lb.a r2 = Oc.c.h()
            r2.n()
            lb.a r2 = Oc.c.h()
            r2.m()
            r2 = 16
            boolean r2 = r4.hasCapability(r2)
            r4.hasCapability(r1)
            r3 = 19
            r4.hasCapability(r3)
            if (r2 == 0) goto L41
            boolean r2 = r4.hasCapability(r1)
            if (r2 == 0) goto L41
            boolean r2 = r4.hasCapability(r3)
            if (r2 == 0) goto L41
            r2 = 1
            return r2
        L41:
            r2 = 0
            return r2
        L43:
            boolean r2 = r4.hasCapability(r1)
            return r2
    }
}
