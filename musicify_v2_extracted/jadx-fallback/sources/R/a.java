package R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final p312p1.C5665j0 a(p507z1.C7015c r16) {
            r0 = r16
            p1.j0 r1 = new p1.j0
            bi.x r2 = p042bi.x.f36258a
            java.util.ArrayList r3 = r0.f86348c
            if (r3 != 0) goto Lc
            r4 = r2
            goto Ld
        Lc:
            r4 = r3
        Ld:
            boolean r4 = r4.isEmpty()
            java.lang.String r0 = r0.f86347b
            if (r4 == 0) goto L17
            goto L16c
        L17:
            android.text.SpannableString r4 = new android.text.SpannableString
            r4.<init>(r0)
            R.c r0 = new R.c
            r0.<init>()
            android.os.Parcel r5 = android.os.Parcel.obtain()
            r0.f16282a = r5
            if (r3 != 0) goto L2a
            goto L2b
        L2a:
            r2 = r3
        L2b:
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r6 = 0
        L33:
            if (r6 >= r3) goto L16b
            java.lang.Object r7 = r2.get(r6)
            z1.c$d r7 = (p507z1.C7015c.d) r7
            T r8 = r7.f86357a
            z1.L r8 = (p507z1.L) r8
            android.os.Parcel r9 = r0.f16282a
            r9.recycle()
            android.os.Parcel r9 = android.os.Parcel.obtain()
            r0.f16282a = r9
            K1.k r9 = r8.f86281a
            long r9 = r9.a()
            long r11 = V0.C2558y.f23311i
            boolean r9 = V0.C2558y.c(r9, r11)
            r10 = 1
            if (r9 != 0) goto L67
            r0.a(r10)
            K1.k r9 = r8.f86281a
            long r13 = r9.a()
            android.os.Parcel r9 = r0.f16282a
            r9.writeLong(r13)
        L67:
            long r13 = O1.p.f14409c
            r9 = r6
            long r5 = r8.f86282b
            boolean r15 = O1.p.a(r5, r13)
            r10 = 2
            if (r15 != 0) goto L79
            r0.a(r10)
            r0.c(r5)
        L79:
            r5 = 3
            D1.p r6 = r8.f86283c
            if (r6 == 0) goto L88
            r0.a(r5)
            android.os.Parcel r15 = r0.f16282a
            int r6 = r6.f2521a
            r15.writeInt(r6)
        L88:
            D1.n r6 = r8.f86284d
            if (r6 == 0) goto L9d
            r15 = 4
            r0.a(r15)
            int r6 = r6.f2513a
            if (r6 != 0) goto L96
        L94:
            r15 = 0
            goto L9a
        L96:
            r15 = 1
            if (r6 != r15) goto L94
            r15 = 1
        L9a:
            r0.a(r15)
        L9d:
            D1.o r6 = r8.f86285e
            if (r6 == 0) goto Lbc
            r15 = 5
            r0.a(r15)
            int r6 = r6.f2514a
            if (r6 != 0) goto Lab
        La9:
            r10 = 0
            goto Lb9
        Lab:
            r15 = 65535(0xffff, float:9.1834E-41)
            if (r6 != r15) goto Lb2
            r10 = 1
            goto Lb9
        Lb2:
            r15 = 1
            if (r6 != r15) goto Lb6
            goto Lb9
        Lb6:
            if (r6 != r10) goto La9
            r10 = r5
        Lb9:
            r0.a(r10)
        Lbc:
            java.lang.String r5 = r8.f86287g
            if (r5 == 0) goto Lc9
            r6 = 6
            r0.a(r6)
            android.os.Parcel r6 = r0.f16282a
            r6.writeString(r5)
        Lc9:
            long r5 = r8.f86288h
            boolean r10 = O1.p.a(r5, r13)
            if (r10 != 0) goto Ld8
            r10 = 7
            r0.a(r10)
            r0.c(r5)
        Ld8:
            K1.a r5 = r8.f86289i
            if (r5 == 0) goto Le6
            r6 = 8
            r0.a(r6)
            float r5 = r5.f9856a
            r0.b(r5)
        Le6:
            K1.l r5 = r8.f86290j
            if (r5 == 0) goto Lf9
            r6 = 9
            r0.a(r6)
            float r6 = r5.f9882a
            r0.b(r6)
            float r5 = r5.f9883b
            r0.b(r5)
        Lf9:
            long r5 = r8.l
            boolean r10 = V0.C2558y.c(r5, r11)
            if (r10 != 0) goto L10b
            r10 = 10
            r0.a(r10)
            android.os.Parcel r10 = r0.f16282a
            r10.writeLong(r5)
        L10b:
            K1.i r5 = r8.f86292m
            if (r5 == 0) goto L11b
            r6 = 11
            r0.a(r6)
            android.os.Parcel r6 = r0.f16282a
            int r5 = r5.f9878a
            r6.writeInt(r5)
        L11b:
            V0.e0 r5 = r8.f86293n
            if (r5 == 0) goto L14c
            r6 = 12
            r0.a(r6)
            android.os.Parcel r6 = r0.f16282a
            long r10 = r5.f23246a
            r6.writeLong(r10)
            long r10 = r5.f23247b
            r6 = 32
            long r12 = r10 >> r6
            int r6 = (int) r12
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r0.b(r6)
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r12
            int r6 = (int) r10
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r0.b(r6)
            float r5 = r5.f23248c
            r0.b(r5)
        L14c:
            android.text.Annotation r5 = new android.text.Annotation
            android.os.Parcel r6 = r0.f16282a
            byte[] r6 = r6.marshall()
            r8 = 0
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r8)
            java.lang.String r10 = "androidx.compose.text.SpanStyle"
            r5.<init>(r10, r6)
            r6 = 33
            int r10 = r7.f86358b
            int r7 = r7.f86359c
            r4.setSpan(r5, r10, r7, r6)
            int r6 = r9 + 1
            goto L33
        L16b:
            r0 = r4
        L16c:
            java.lang.String r2 = "plain text"
            android.content.ClipData r0 = android.content.ClipData.newPlainText(r2, r0)
            r1.<init>(r0)
            return r1
    }
}
