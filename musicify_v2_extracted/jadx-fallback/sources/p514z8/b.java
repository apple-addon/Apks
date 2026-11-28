package p514z8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends p514z8.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String[] f87262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String[] f87263e;

    public b() {
            r6 = this;
            r0 = 1
            r1 = 4617315517961601024(0x4014000000000000, double:5.0)
            r6.<init>(r0, r0, r1)
            java.lang.String[] r1 = p514z8.c.f87266c
            r6.f87262d = r1
            com.apple.android.music.playback.player.MediaPlayerContext r1 = com.apple.android.music.playback.player.MediaPlayerContextFactory.createPlayerContext()
            ja.u0 r2 = p202ja.C5143u0.f60961a
            r2.getClass()
            ja.E0 r2 = p202ja.C5143u0.j()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r4 = p202ja.C5143u0.f60962b
            java.lang.Object r2 = r2.d(r4, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = p202ja.C5143u0.i()
            int r4 = r3.hashCode()
            r5 = -2060034152(0xffffffff85365f98, float:-8.575157E-36)
            if (r4 == r5) goto L4f
            r5 = -1136849092(0xffffffffbc3d0f3c, float:-0.011539277)
            if (r4 == r5) goto L46
            r5 = -252246206(0xfffffffff0f70742, float:-6.1161257E29)
            if (r4 == r5) goto L3d
            goto L58
        L3d:
            java.lang.String r4 = "HIGH_QUALITY"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L59
            goto L58
        L46:
            java.lang.String r4 = "LOSSLESS"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L59
            goto L58
        L4f:
            java.lang.String r4 = "HIGH_RES_LOSSLESS"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L58
            goto L59
        L58:
            r0 = 0
        L59:
            r1.isHlsStreamingEnabled()
            if (r2 != 0) goto L64
            if (r0 == 0) goto L61
            goto L64
        L61:
            java.lang.String[] r0 = p514z8.c.f87265b
            goto L66
        L64:
            java.lang.String[] r0 = p514z8.c.f87264a
        L66:
            r6.f87263e = r0
            return
    }
}
