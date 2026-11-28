package p338q8;

/* JADX INFO: renamed from: q8.db, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5861db extends p338q8.AbstractC5844cb {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomEditText f72162e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p338q8.C5861db.a f72163f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72164g0;

    /* JADX INFO: renamed from: q8.db$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.C5861db f72165a;

        public a(p338q8.C5861db r1) {
                r0 = this;
                r0.<init>()
                r0.f72165a = r1
                return
        }
    }

    public C5861db(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r0, r1, r1)
            r2 = 1
            r2 = r0[r2]
            r6 = r2
            android.view.View r6 = (android.view.View) r6
            r2 = 2
            r2 = r0[r2]
            r7 = r2
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            r2 = 4
            r2 = r0[r2]
            r8 = r2
            com.apple.android.music.common.views.ExpandCollapseTextView r8 = (com.apple.android.music.common.views.ExpandCollapseTextView) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            q8.db$a r9 = new q8.db$a
            r9.<init>(r3)
            r3.f72163f0 = r9
            r9 = -1
            r3.f72164g0 = r9
            java.lang.Class<q8.w0> r9 = p338q8.InterfaceC6171w0.class
            r3.k(r9)
            android.view.View r9 = r3.f72012X
            r9.setTag(r1)
            r9 = 0
            r9 = r0[r9]
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r9.setTag(r1)
            r9 = 3
            r9 = r0[r9]
            com.apple.android.music.common.views.CustomEditText r9 = (com.apple.android.music.common.views.CustomEditText) r9
            r3.f72162e0 = r9
            r9.setTag(r1)
            android.view.View r9 = r3.f72016b0
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r9.setTag(r1)
            com.apple.android.music.common.views.ExpandCollapseTextView r9 = r3.f72013Y
            r9.setTag(r1)
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72164g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72164g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72164g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f72164g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72014Z = r6
            monitor-enter(r5)
            long r6 = r5.f72164g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72164g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 124(0x7c, float:1.74E-43)
            if (r1 != r6) goto L3b
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r5.f72017c0 = r7
            monitor-enter(r5)
            long r6 = r5.f72164g0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f72164g0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72018d0 = r7
            monitor-enter(r5)
            long r6 = r5.f72164g0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f72164g0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r2 = 120(0x78, float:1.68E-43)
            if (r2 != r6) goto L79
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f72015a0 = r6
            monitor-enter(r5)
            long r6 = r5.f72164g0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f72164g0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f72164g0     // Catch: java.lang.Throwable -> L1b5
            r4 = 0
            r1.f72164g0 = r4     // Catch: java.lang.Throwable -> L1b5
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1b5
            boolean r0 = r1.f72014Z
            java.lang.Object r6 = r1.f72017c0
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            java.io.Serializable r7 = r1.f72018d0
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            boolean r8 = r1.f72015a0
            r9 = 42
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 == 0) goto L29
            if (r11 == 0) goto L29
            if (r0 == 0) goto L26
            r11 = 8192(0x2000, double:4.0474E-320)
        L24:
            long r2 = r2 | r11
            goto L29
        L26:
            r11 = 4096(0x1000, double:2.0237E-320)
            goto L24
        L29:
            r11 = 36
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 1
            r15 = 0
            if (r13 == 0) goto L46
            if (r6 == 0) goto L38
            r16 = r14
            goto L3a
        L38:
            r16 = r15
        L3a:
            if (r13 == 0) goto L48
            if (r16 == 0) goto L43
            r17 = 512(0x200, double:2.53E-321)
        L40:
            long r2 = r2 | r17
            goto L48
        L43:
            r17 = 256(0x100, double:1.265E-321)
            goto L40
        L46:
            r16 = r15
        L48:
            r17 = 49
            long r19 = r2 & r17
            int r13 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r19 = 33
            r21 = 0
            if (r13 == 0) goto Lce
            if (r7 == 0) goto L5b
            java.lang.String r13 = r7.getDescription()
            goto L5d
        L5b:
            r13 = r21
        L5d:
            long r22 = r2 & r19
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            r23 = r4
            if (r22 == 0) goto Lc8
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            java.text.DateFormat r5 = p338q8.G0.f69971a
            java.lang.String r5 = r7.getDescription()
            if (r5 == 0) goto Lb4
            java.lang.String r5 = r7.getDescription()
            android.text.Spanned r5 = android.text.Html.fromHtml(r5)
            java.lang.String r5 = r5.toString()
            r25 = r9
            boolean r9 = r7 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r9 == 0) goto Lb8
            boolean r9 = r7.isPreOrder()
            if (r9 == 0) goto Lb8
            java.lang.String r9 = " "
            java.lang.StringBuilder r5 = A.e.e(r5, r9)
            android.content.res.Resources r4 = r4.getResources()
            java.text.DateFormat r9 = p338q8.G0.f69971a
            com.apple.android.music.model.AlbumCollectionItem r7 = (com.apple.android.music.model.AlbumCollectionItem) r7
            java.util.Date r7 = r7.getReleaseDate()
            java.lang.String r7 = r9.format(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            r9 = 2132019225(0x7f140819, float:1.9676779E38)
            java.lang.String r4 = r4.getString(r9, r7)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            goto Lb8
        Lb4:
            r25 = r9
            java.lang.String r5 = ""
        Lb8:
            if (r5 != 0) goto Lbc
            r4 = r14
            goto Lbd
        Lbc:
            r4 = r15
        Lbd:
            if (r22 == 0) goto Ld6
            if (r4 == 0) goto Lc5
            r9 = 2048(0x800, double:1.012E-320)
        Lc3:
            long r2 = r2 | r9
            goto Ld6
        Lc5:
            r9 = 1024(0x400, double:5.06E-321)
            goto Lc3
        Lc8:
            r25 = r9
            r4 = r15
            r5 = r21
            goto Ld6
        Lce:
            r23 = r4
            r25 = r9
            r4 = r15
            r5 = r21
            r13 = r5
        Ld6:
            long r9 = r2 & r11
            int r7 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            if (r7 == 0) goto Le5
            if (r16 == 0) goto Le3
            boolean r6 = r6.booleanValue()
            goto Le6
        Le3:
            r6 = r14
            goto Le6
        Le5:
            r6 = r15
        Le6:
            long r9 = r2 & r19
            int r7 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            if (r7 == 0) goto Lf1
            if (r4 == 0) goto Lf3
            java.lang.String r5 = ""
            goto Lf3
        Lf1:
            r5 = r21
        Lf3:
            long r9 = r2 & r25
            int r4 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
            if (r4 == 0) goto L115
            if (r0 == 0) goto Lfc
            r8 = r14
        Lfc:
            if (r4 == 0) goto L108
            if (r8 == 0) goto L105
            r9 = 32896(0x8080, double:1.6253E-319)
        L103:
            long r2 = r2 | r9
            goto L108
        L105:
            r9 = 16448(0x4040, double:8.1264E-320)
            goto L103
        L108:
            r0 = 8
            if (r8 == 0) goto L10e
            r4 = r15
            goto L10f
        L10e:
            r4 = r0
        L10f:
            if (r8 == 0) goto L112
            r15 = r0
        L112:
            r0 = r15
            r15 = r4
            goto L116
        L115:
            r0 = r15
        L116:
            r7 = 32
            long r7 = r7 & r2
            int r4 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r4 == 0) goto L184
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            android.view.View r7 = r1.f72012X
            r4.x(r7)
            com.apple.android.music.common.views.CustomEditText r4 = r1.f72162e0
            java.text.DateFormat r7 = p338q8.G0.f69971a
            q8.D0 r7 = new q8.D0
            r7.<init>()
            r4.setOnFocusChangeListener(r7)
            com.apple.android.music.common.views.CustomEditText r4 = r1.f72162e0
            q8.db$a r7 = r1.f72163f0
            if (r7 != 0) goto L13d
            r8 = r21
            goto L142
        L13d:
            I2.d r8 = new I2.d
            r8.<init>(r7)
        L142:
            int r7 = I2.b.f6957a
            r7 = 2131364537(0x7f0a0ab9, float:1.8348914E38)
            java.lang.Object r9 = r4.getTag(r7)
            r4.setTag(r7, r8)
            android.text.TextWatcher r9 = (android.text.TextWatcher) r9
            if (r9 == 0) goto L155
            r4.removeTextChangedListener(r9)
        L155:
            if (r8 == 0) goto L15a
            r4.addTextChangedListener(r8)
        L15a:
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r27 = r4.p()
            android.view.View r4 = r1.f72016b0
            r28 = r4
            android.widget.FrameLayout r28 = (android.widget.FrameLayout) r28
            android.content.res.Resources r4 = r28.getResources()
            r7 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r29 = r4.getDimension(r7)
            android.view.View r4 = r1.f72016b0
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            android.content.res.Resources r4 = r4.getResources()
            float r30 = r4.getDimension(r7)
            r31 = 0
            r32 = 0
            r27.u(r28, r29, r30, r31, r32)
        L184:
            long r7 = r2 & r17
            int r4 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r4 == 0) goto L18f
            com.apple.android.music.common.views.CustomEditText r4 = r1.f72162e0
            I2.e.a(r4, r13)
        L18f:
            long r7 = r2 & r25
            int r4 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r4 == 0) goto L19f
            com.apple.android.music.common.views.CustomEditText r4 = r1.f72162e0
            r4.setVisibility(r15)
            com.apple.android.music.common.views.ExpandCollapseTextView r4 = r1.f72013Y
            r4.setVisibility(r0)
        L19f:
            long r7 = r2 & r19
            int r0 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            if (r0 == 0) goto L1aa
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f72013Y
            I2.e.a(r0, r5)
        L1aa:
            long r2 = r2 & r11
            int r0 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r0 == 0) goto L1b4
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r1.f72013Y
            r0.setEllipsizeEnabled(r6)
        L1b4:
            return
        L1b5:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1b5
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72164g0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f72164g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
