package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14411a;

    public /* synthetic */ q(int r1) {
            r0 = this;
            r0.f14411a = r1
            r0.<init>()
            return
    }

    public static final hk.C5040w b(java.lang.String r3, java.lang.Number r4) {
            java.lang.String r0 = "output"
            kotlin.jvm.internal.l.g(r3, r0)
            hk.w r0 = new hk.w
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected special floating-point value "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: "
            r1.append(r4)
            r4 = -1
            java.lang.CharSequence r3 = o(r4, r3)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            return r0
    }

    public static final hk.C5040w c(p088dk.e r3) {
            java.lang.String r0 = "keyDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            hk.w r0 = new hk.w
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Value of type '"
            r1.<init>(r2)
            java.lang.String r2 = r3.h()
            r1.append(r2)
            java.lang.String r2 = "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '"
            r1.append(r2)
            dk.i r3 = r3.getKind()
            r1.append(r3)
            java.lang.String r3 = "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            return r0
    }

    public static final hk.C5038u d(int r3, java.lang.String r4) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r4, r0)
            hk.u r0 = new hk.u
            if (r3 < 0) goto L1f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected JSON token at offset "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ": "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
        L1f:
            r0.<init>(r4)
            return r0
    }

    public static final hk.C5038u e(java.lang.String r1, java.lang.CharSequence r2, int r3) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "\nJSON input: "
            r0.append(r1)
            java.lang.CharSequence r1 = o(r3, r2)
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            hk.u r1 = d(r3, r1)
            return r1
    }

    public static int f(p209jh.b r10, boolean r11) {
            int r0 = r10.f61247b
            int r1 = r10.f61248c
            if (r11 == 0) goto L8
            r2 = r1
            goto L9
        L8:
            r2 = r0
        L9:
            if (r11 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r1
        Ld:
            r1 = 0
            r3 = r1
            r4 = r3
        L10:
            if (r3 >= r2) goto L3e
            r5 = -1
            r6 = r1
            r7 = r6
        L15:
            r8 = 5
            if (r6 >= r0) goto L35
            byte[][] r9 = r10.f61246a
            if (r11 == 0) goto L21
            r9 = r9[r3]
            r9 = r9[r6]
            goto L25
        L21:
            r9 = r9[r6]
            r9 = r9[r3]
        L25:
            if (r9 != r5) goto L2a
            int r7 = r7 + 1
            goto L32
        L2a:
            if (r7 < r8) goto L2f
            int r7 = r7 + (-2)
            int r4 = r4 + r7
        L2f:
            r5 = 1
            r7 = r5
            r5 = r9
        L32:
            int r6 = r6 + 1
            goto L15
        L35:
            if (r7 < r8) goto L3b
            int r7 = r7 + (-2)
            int r7 = r7 + r4
            r4 = r7
        L3b:
            int r3 = r3 + 1
            goto L10
        L3e:
            return r4
    }

    public static final void g(long r2) {
            O1.r[] r0 = O1.p.f14408b
            r0 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r2 = r2 & r0
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            if (r2 == 0) goto L18
            java.lang.String r2 = "Cannot perform operation for Unspecified type."
            O1.i.a(r2)
        L18:
            return
    }

    public static final float h(float r4) {
            int r0 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r0
            r2 = 8589934591(0x1ffffffff, double:4.2439915814E-314)
            long r0 = r0 & r2
            r2 = 3
            long r2 = (long) r2
            long r0 = r0 / r2
            int r0 = (int) r0
            r1 = 709952852(0x2a510554, float:1.8564778E-13)
            int r0 = r0 + r1
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r1 = r0 * r0
            float r1 = r4 / r1
            float r1 = r0 - r1
            r2 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r1 = r1 * r2
            float r0 = r0 - r1
            float r1 = r0 * r0
            float r4 = r4 / r1
            float r4 = r0 - r4
            float r4 = r4 * r2
            float r0 = r0 - r4
            return r0
    }

    public static void i(androidx.preference.Preference r5) {
            boolean r0 = r5 instanceof androidx.preference.PreferenceCategory
            r1 = 2131559607(0x7f0d04b7, float:1.8744563E38)
            if (r0 != 0) goto L1a
            boolean r0 = r5 instanceof androidx.preference.PreferenceScreen
            if (r0 == 0) goto Lc
            goto L1a
        Lc:
            boolean r0 = r5 instanceof androidx.preference.SeekBarPreference
            if (r0 != 0) goto L19
            boolean r0 = r5 instanceof com.apple.android.music.settings.view.ProfilePreference
            if (r0 == 0) goto L15
            return
        L15:
            if (r5 == 0) goto L3e
            r5.f32934g0 = r1
        L19:
            return
        L1a:
            r0 = r5
            androidx.preference.PreferenceGroup r0 = (androidx.preference.PreferenceGroup) r0
            java.util.ArrayList r2 = r0.f32951q0
            int r2 = r2.size()
            r3 = 0
        L24:
            if (r3 >= r2) goto L30
            androidx.preference.Preference r4 = r0.I(r3)
            i(r4)
            int r3 = r3 + 1
            goto L24
        L30:
            boolean r0 = r5 instanceof androidx.preference.PreferenceScreen
            if (r0 == 0) goto L3e
            java.lang.CharSequence r0 = r5.f32935h
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3e
            r5.f32934g0 = r1
        L3e:
            return
    }

    public static final long j(double r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r2 = p(r0, r2)
            return r2
    }

    public static final long k(int r2) {
            r0 = 4294967296(0x100000000, double:2.121995791E-314)
            float r2 = (float) r2
            long r0 = p(r0, r2)
            return r0
    }

    public static final void l(hk.AbstractC5019a r2, java.lang.String r3) {
            java.lang.String r0 = "Trailing comma before the end of JSON "
            java.lang.String r3 = r0.concat(r3)
            int r0 = r2.f59330a
            int r0 = r0 + (-1)
            java.lang.String r1 = "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them."
            r2.q(r0, r3, r1)
            r2 = 0
            throw r2
    }

    public static final float m(float r1, float r2, float r3) {
            r0 = 1
            float r0 = (float) r0
            float r0 = r0 - r3
            float r0 = r0 * r1
            float r3 = r3 * r2
            float r3 = r3 + r0
            return r3
    }

    public static final int n(float r4, int r5, int r6) {
            int r6 = r6 - r5
            double r0 = (double) r6
            double r2 = (double) r4
            double r0 = r0 * r2
            long r0 = java.lang.Math.round(r0)
            int r4 = (int) r0
            int r5 = r5 + r4
            return r5
    }

    public static final java.lang.CharSequence o(int r5, java.lang.CharSequence r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r6.length()
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 >= r1) goto Le
            goto L1b
        Le:
            r0 = -1
            java.lang.String r1 = "....."
            if (r5 != r0) goto L35
            int r5 = r6.length()
            int r5 = r5 + (-60)
            if (r5 > 0) goto L1c
        L1b:
            return r6
        L1c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            int r1 = r6.length()
            java.lang.CharSequence r5 = r6.subSequence(r5, r1)
            java.lang.String r5 = r5.toString()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
        L35:
            int r0 = r5 + (-30)
            int r5 = r5 + 30
            java.lang.String r2 = ""
            if (r0 > 0) goto L3f
            r3 = r2
            goto L40
        L3f:
            r3 = r1
        L40:
            int r4 = r6.length()
            if (r5 < r4) goto L47
            r1 = r2
        L47:
            java.lang.StringBuilder r2 = G3.f.c(r3)
            if (r0 >= 0) goto L4e
            r0 = 0
        L4e:
            int r3 = r6.length()
            if (r5 <= r3) goto L55
            r5 = r3
        L55:
            java.lang.CharSequence r5 = r6.subSequence(r0, r5)
            java.lang.String r5 = r5.toString()
            r2.append(r5)
            r2.append(r1)
            java.lang.String r5 = r2.toString()
            return r5
    }

    public static final long p(long r4, float r6) {
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r0 = (long) r6
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            O1.r[] r6 = O1.p.f14408b
            return r4
    }

    public static final java.lang.String q(int r1, int r2, java.lang.Object[] r3, p506z0.InterfaceC6988n r4) {
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r4 = r4.y(r0)
            android.content.res.Resources r4 = (android.content.res.Resources) r4
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r1 = r4.getQuantityString(r1, r2, r3)
            return r1
    }

    public static final java.lang.String r(int r1, java.lang.Object[] r2, p506z0.InterfaceC6988n r3) {
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r3 = r3.y(r0)
            android.content.res.Resources r3 = (android.content.res.Resources) r3
            int r0 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r0)
            java.lang.String r1 = r3.getString(r1, r2)
            return r1
    }

    public static final java.lang.String s(p506z0.InterfaceC6988n r1, int r2) {
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r1 = r1.y(r0)
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            java.lang.String r1 = r1.getString(r2)
            return r1
    }

    public static final void t(hk.AbstractC5019a r3, java.lang.Number r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected special floating-point value "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = ". By default, non-finite floating point values are prohibited because they do not conform JSON specification"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r0 = 0
            java.lang.String r1 = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'"
            r2 = 2
            hk.AbstractC5019a.r(r3, r4, r0, r1, r2)
            r3 = 0
            throw r3
    }

    public static final java.lang.String u(java.lang.Number r2, java.lang.String r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected special floating-point value "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " with key "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: "
            r0.append(r2)
            r2 = -1
            java.lang.CharSequence r2 = o(r2, r4)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f14411a
            switch(r2) {
                case 3: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.T()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.N4 r2 = com.google.android.gms.internal.measurement.N4.f53562b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.M4 r2 = (com.google.android.gms.internal.measurement.M4) r2
            long r0 = r2.a()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }
}
