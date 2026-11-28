package p093e3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final void a(android.widget.RemoteViews r16, Z2.o1 r17, int r18, java.lang.String r19, p236l3.f r20, int r21, int r22) {
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L16
            java.lang.String r6 = "setMaxLines"
            r0.setInt(r2, r6, r5)
        L16:
            if (r4 != 0) goto L1c
            r0.setTextViewText(r2, r3)
            return
        L1c:
            android.text.SpannableString r5 = new android.text.SpannableString
            r5.<init>(r3)
            int r3 = r5.length()
            r6 = 2
            O1.p r7 = r4.f63418b
            if (r7 == 0) goto L42
            long r7 = r7.f14410a
            boolean r9 = O1.p.d(r7)
            if (r9 == 0) goto L3a
            float r7 = O1.p.c(r7)
            r0.setTextViewTextSize(r2, r6, r7)
            goto L42
        L3a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Only Sp is currently supported for font sizes"
            r0.<init>(r1)
            throw r0
        L42:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            android.content.Context r8 = r1.f27841a
            l3.b r9 = r4.f63419c
            if (r9 == 0) goto L6a
            r10 = 700(0x2bc, float:9.81E-43)
            int r9 = r9.f63408a
            if (r9 != r10) goto L57
            r9 = 2132083199(0x7f1501ff, float:1.9806534E38)
            goto L62
        L57:
            r10 = 500(0x1f4, float:7.0E-43)
            if (r9 != r10) goto L5f
            r9 = 2132083201(0x7f150201, float:1.9806538E38)
            goto L62
        L5f:
            r9 = 2132083202(0x7f150202, float:1.980654E38)
        L62:
            android.text.style.TextAppearanceSpan r10 = new android.text.style.TextAppearanceSpan
            r10.<init>(r8, r9)
            r7.add(r10)
        L6a:
            r9 = 31
            l3.c r10 = r4.f63420d
            if (r10 == 0) goto Ld2
            int r11 = android.os.Build.VERSION.SDK_INT
            r12 = 4
            r13 = 5
            r14 = 3
            r15 = 1
            int r10 = r10.f63409a
            if (r11 < r9) goto La3
            if (r10 != r14) goto L7e
            r13 = r15
            goto L91
        L7e:
            if (r10 != r15) goto L82
            r13 = r14
            goto L91
        L82:
            if (r10 != r6) goto L85
            goto L91
        L85:
            r1 = 8388611(0x800003, float:1.1754948E-38)
            if (r10 != r12) goto L8c
        L8a:
            r13 = r1
            goto L91
        L8c:
            if (r10 != r13) goto L8a
            r13 = 8388613(0x800005, float:1.175495E-38)
        L91:
            r1 = r13 | r22
            if (r11 < r9) goto L9b
            java.lang.String r6 = "setGravity"
            r0.setInt(r2, r6, r1)
            goto Ld2
        L9b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "setGravity is only available on SDK 31 and higher"
            r0.<init>(r1)
            throw r0
        La3:
            android.text.style.AlignmentSpan$Standard r11 = new android.text.style.AlignmentSpan$Standard
            if (r10 != r14) goto Laa
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER
            goto Lcc
        Laa:
            boolean r1 = r1.f27843c
            if (r10 != r15) goto Lb6
            if (r1 == 0) goto Lb3
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto Lcc
        Lb3:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto Lcc
        Lb6:
            if (r10 != r6) goto Lc0
            if (r1 == 0) goto Lbd
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto Lcc
        Lbd:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto Lcc
        Lc0:
            if (r10 != r12) goto Lc5
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto Lcc
        Lc5:
            if (r10 != r13) goto Lca
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto Lcc
        Lca:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
        Lcc:
            r11.<init>(r1)
            r7.add(r11)
        Ld2:
            java.util.Iterator r1 = r7.iterator()
        Ld6:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto Le9
            java.lang.Object r6 = r1.next()
            android.text.ParcelableSpan r6 = (android.text.ParcelableSpan) r6
            r7 = 0
            r10 = 17
            r5.setSpan(r6, r7, r3, r10)
            goto Ld6
        Le9:
            r0.setTextViewText(r2, r5)
            m3.a r1 = r4.f63417a
            boolean r3 = r1 instanceof p254m3.c
            if (r3 == 0) goto Lfe
            m3.c r1 = (p254m3.c) r1
            long r3 = r1.f65082a
            int r1 = F3.m.L(r3)
            r0.setTextColor(r2, r1)
            return
        Lfe:
            boolean r3 = r1 instanceof p254m3.d
            java.lang.String r4 = "setTextColor"
            if (r3 == 0) goto L124
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r9) goto L110
            m3.d r1 = (p254m3.d) r1
            int r1 = r1.f65083a
            B2.d.g(r0, r2, r4, r1)
            return
        L110:
            m3.d r1 = (p254m3.d) r1
            int r1 = r1.f65083a
            int r1 = r8.getColor(r1)
            long r3 = F3.m.c(r1)
            int r1 = F3.m.L(r3)
            r0.setTextColor(r2, r1)
            return
        L124:
            boolean r3 = r1 instanceof p114f3.c
            if (r3 == 0) goto L14c
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r9) goto L13e
            f3.c r1 = (p114f3.c) r1
            long r5 = r1.f57869a
            int r3 = F3.m.L(r5)
            long r5 = r1.f57870b
            int r1 = F3.m.L(r5)
            B2.d.f(r0, r2, r4, r3, r1)
            return
        L13e:
            f3.c r1 = (p114f3.c) r1
            long r3 = r1.a(r8)
            int r1 = F3.m.L(r3)
            r0.setTextColor(r2, r1)
            return
        L14c:
            java.util.Objects.toString(r1)
            return
    }
}
