package p338q8;

/* JADX INFO: renamed from: q8.ma, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6012ma extends p338q8.AbstractC5995la implements U8.b.a {

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72963F0 = null;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72964G0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.b f72965A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final U8.b f72966B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final U8.b f72967C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final U8.b f72968D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public long f72969E0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.b f72970z0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 25
            r0.<init>(r1)
            p338q8.C6012ma.f72963F0 = r0
            java.lang.String r1 = "constraint_player_media_controls"
            java.lang.String r2 = "bubble_tip_empty"
            java.lang.String r3 = "nowplaying_emoji_button"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            r2 = 13
            r3 = 14
            r4 = 12
            int[] r2 = new int[]{r4, r2, r3}
            r3 = 2131558881(0x7f0d01e1, float:1.874309E38)
            r4 = 2131558737(0x7f0d0151, float:1.8742798E38)
            r5 = 2131559571(0x7f0d0493, float:1.874449E38)
            int[] r3 = new int[]{r5, r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6012ma.f72964G0 = r0
            r1 = 2131362076(0x7f0a011c, float:1.8343922E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131362075(0x7f0a011b, float:1.834392E38)
            r2 = 16
            r0.put(r1, r2)
            r1 = 2131362072(0x7f0a0118, float:1.8343914E38)
            r2 = 17
            r0.put(r1, r2)
            r1 = 2131364682(0x7f0a0b4a, float:1.8349208E38)
            r2 = 18
            r0.put(r1, r2)
            r1 = 2131362654(0x7f0a035e, float:1.8345095E38)
            r2 = 19
            r0.put(r1, r2)
            r1 = 2131363712(0x7f0a0780, float:1.834724E38)
            r2 = 20
            r0.put(r1, r2)
            r1 = 2131363711(0x7f0a077f, float:1.8347239E38)
            r2 = 21
            r0.put(r1, r2)
            r1 = 2131363710(0x7f0a077e, float:1.8347237E38)
            r2 = 22
            r0.put(r1, r2)
            r1 = 2131364081(0x7f0a08f1, float:1.8347989E38)
            r2 = 23
            r0.put(r1, r2)
            r1 = 2131362630(0x7f0a0346, float:1.8345046E38)
            r2 = 24
            r0.put(r1, r2)
            return
    }

    public C6012ma(androidx.databinding.f r28, android.view.View r29) {
            r27 = this;
            r2 = r29
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6012ma.f72963F0
            android.util.SparseIntArray r1 = p338q8.C6012ma.f72964G0
            r3 = 25
            r4 = r28
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r2, r3, r0, r1)
            r1 = 17
            r1 = r0[r1]
            r3 = r1
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r1 = 16
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 15
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 2
            r5 = r0[r1]
            com.apple.android.music.player.PlayerTransitionImageView r5 = (com.apple.android.music.player.PlayerTransitionImageView) r5
            r6 = 9
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r7 = 6
            r7 = r0[r7]
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            r8 = 5
            r9 = r0[r8]
            android.view.View r9 = (android.view.View) r9
            r10 = 14
            r10 = r0[r10]
            q8.R0 r10 = (p338q8.R0) r10
            r11 = 12
            r11 = r0[r11]
            q8.Aa r11 = (p338q8.Aa) r11
            r12 = 24
            r12 = r0[r12]
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r13 = 19
            r13 = r0[r13]
            android.widget.ImageButton r13 = (android.widget.ImageButton) r13
            r14 = 1
            r15 = r0[r14]
            com.google.android.material.card.MaterialCardView r15 = (com.google.android.material.card.MaterialCardView) r15
            r16 = r0
            r0 = 4
            r17 = r16[r0]
            android.widget.ImageView r17 = (android.widget.ImageView) r17
            r0 = 3
            r19 = r16[r0]
            android.widget.ImageView r19 = (android.widget.ImageView) r19
            r20 = 22
            r20 = r16[r20]
            androidx.constraintlayout.widget.Barrier r20 = (androidx.constraintlayout.widget.Barrier) r20
            r20 = 21
            r20 = r16[r20]
            androidx.constraintlayout.widget.Guideline r20 = (androidx.constraintlayout.widget.Guideline) r20
            r20 = 20
            r20 = r16[r20]
            androidx.constraintlayout.widget.Guideline r20 = (androidx.constraintlayout.widget.Guideline) r20
            r20 = 7
            r20 = r16[r20]
            com.apple.android.music.common.views.Monogram r20 = (com.apple.android.music.common.views.Monogram) r20
            r21 = 0
            r21 = r16[r21]
            androidx.constraintlayout.widget.ConstraintLayout r21 = (androidx.constraintlayout.widget.ConstraintLayout) r21
            r22 = 13
            r22 = r16[r22]
            q8.t2 r22 = (p338q8.AbstractC6122t2) r22
            r23 = 23
            r23 = r16[r23]
            androidx.constraintlayout.widget.Barrier r23 = (androidx.constraintlayout.widget.Barrier) r23
            r23 = 8
            r23 = r16[r23]
            com.apple.android.music.common.CustomImageView r23 = (com.apple.android.music.common.CustomImageView) r23
            r24 = 11
            r24 = r16[r24]
            com.apple.android.music.common.views.CustomTextView r24 = (com.apple.android.music.common.views.CustomTextView) r24
            r25 = 10
            r25 = r16[r25]
            com.apple.android.music.common.views.CustomTextView r25 = (com.apple.android.music.common.views.CustomTextView) r25
            r26 = 18
            r16 = r16[r26]
            android.view.TextureView r16 = (android.view.TextureView) r16
            r0 = r21
            r21 = r16
            r16 = r0
            r0 = r27
            r1 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r9
            r8 = r10
            r9 = r11
            r10 = r12
            r11 = r13
            r12 = r15
            r13 = r17
            r14 = r19
            r15 = r20
            r17 = r22
            r18 = r23
            r19 = r24
            r20 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r3 = -1
            r0.f72969E0 = r3
            java.lang.Class<q8.kb> r1 = p338q8.InterfaceC5979kb.class
            r0.k(r1)
            com.apple.android.music.player.PlayerTransitionImageView r1 = r0.f72878Y
            r3 = 0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72879Z
            r1.setTag(r3)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f72880a0
            r1.setTag(r3)
            android.view.View r1 = r0.f72881b0
            r1.setTag(r3)
            q8.R0 r1 = r0.f72882c0
            if (r1 == 0) goto Le8
            r1.l = r0
        Le8:
            q8.Aa r1 = r0.f72883d0
            if (r1 == 0) goto Lee
            r1.l = r0
        Lee:
            com.google.android.material.card.MaterialCardView r1 = r0.f72886g0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f72887h0
            r1.setTag(r3)
            android.widget.ImageView r1 = r0.f72888i0
            r1.setTag(r3)
            com.apple.android.music.common.views.Monogram r1 = r0.f72889j0
            r1.setTag(r3)
            androidx.constraintlayout.widget.ConstraintLayout r1 = r0.f72890k0
            r1.setTag(r3)
            q8.t2 r1 = r0.f72891l0
            if (r1 == 0) goto L10d
            r1.l = r0
        L10d:
            com.apple.android.music.common.CustomImageView r1 = r0.f72892m0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72893n0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f72894o0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.b r1 = new U8.b
            r2 = 2
            r1.<init>(r0, r2)
            r0.f72970z0 = r1
            U8.b r1 = new U8.b
            r2 = 1
            r1.<init>(r0, r2)
            r0.f72965A0 = r1
            U8.b r1 = new U8.b
            r2 = 5
            r1.<init>(r0, r2)
            r0.f72966B0 = r1
            U8.b r1 = new U8.b
            r2 = 3
            r1.<init>(r0, r2)
            r0.f72967C0 = r1
            U8.b r1 = new U8.b
            r2 = 4
            r1.<init>(r0, r2)
            r0.f72968D0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            switch(r4) {
                case 0: goto Lc4;
                case 1: goto Lb3;
                case 2: goto La2;
                case 3: goto L6f;
                case 4: goto L28;
                case 5: goto L17;
                case 6: goto L6;
                default: goto L4;
            }
        L4:
            goto Ld5
        L6:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L14
            r1 = 64
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            com.apple.android.music.model.BaseShow r6 = (com.apple.android.music.model.BaseShow) r6
            if (r5 != 0) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L25
            r1 = 32
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L39
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L36
            r1 = 16
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            return r0
        L36:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
        L39:
            r4 = 271(0x10f, float:3.8E-43)
            if (r5 != r4) goto L4b
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L48
            r1 = 32768(0x8000, double:1.61895E-319)
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L48
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L48
            return r0
        L48:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L48
            throw r4
        L4b:
            r4 = 441(0x1b9, float:6.18E-43)
            if (r5 != r4) goto L5d
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L5a
            r1 = 65536(0x10000, double:3.2379E-319)
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5a
            return r0
        L5a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L5a
            throw r4
        L5d:
            r4 = 137(0x89, float:1.92E-43)
            if (r5 != r4) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L6c
            r1 = 131072(0x20000, double:6.4758E-319)
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6c
            return r0
        L6c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6c
            throw r4
        L6f:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L80
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L7d
            r1 = 8
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7d
            return r0
        L7d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7d
            throw r4
        L80:
            r4 = 326(0x146, float:4.57E-43)
            if (r5 != r4) goto L91
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L8e
            r1 = 8192(0x2000, double:4.0474E-320)
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8e
            return r0
        L8e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8e
            throw r4
        L91:
            r4 = 376(0x178, float:5.27E-43)
            if (r5 != r4) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> L9f
            r1 = 16384(0x4000, double:8.095E-320)
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9f
            return r0
        L9f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L9f
            throw r4
        La2:
            q8.t2 r6 = (p338q8.AbstractC6122t2) r6
            if (r5 != 0) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> Lb0
            r1 = 4
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb0
            return r0
        Lb0:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb0
            throw r4
        Lb3:
            q8.Aa r6 = (p338q8.Aa) r6
            if (r5 != 0) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> Lc1
            r1 = 2
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> Lc1
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc1
            return r0
        Lc1:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Lc1
            throw r4
        Lc4:
            q8.R0 r6 = (p338q8.R0) r6
            if (r5 != 0) goto Ld5
            monitor-enter(r3)
            long r4 = r3.f72969E0     // Catch: java.lang.Throwable -> Ld2
            r1 = 1
            long r4 = r4 | r1
            r3.f72969E0 = r4     // Catch: java.lang.Throwable -> Ld2
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld2
            return r0
        Ld2:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld2
            throw r4
        Ld5:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r14, int r15) {
            r13 = this;
            r0 = 1
            android.view.View r1 = r13.f30564d
            if (r15 == r0) goto L58
            r0 = 2
            if (r15 == r0) goto L4a
            r0 = 3
            if (r15 == r0) goto L3a
            r0 = 4
            if (r15 == r0) goto L25
            r0 = 5
            if (r15 == r0) goto L12
            goto L67
        L12:
            com.apple.android.music.player.e1 r2 = r13.f72896q0
            com.apple.android.music.model.CollectionItemView r4 = r13.f72898s0
            com.apple.android.music.model.PlaybackItem r3 = r13.f72897r0
            java.lang.String r5 = r13.f72900u0
            if (r2 == 0) goto L67
            android.content.Context r6 = r1.getContext()
            r7 = r14
            r2.G0(r3, r4, r5, r6, r7)
            return
        L25:
            r7 = r14
            com.apple.android.music.player.e1 r14 = r13.f72896q0
            com.apple.android.music.model.CollectionItemView r9 = r13.f72898s0
            com.apple.android.music.model.PlaybackItem r8 = r13.f72897r0
            java.lang.String r10 = r13.f72900u0
            if (r14 == 0) goto L67
            android.content.Context r11 = r1.getContext()
            r12 = r7
            r7 = r14
            r7.G0(r8, r9, r10, r11, r12)
            return
        L3a:
            com.apple.android.music.player.e1 r13 = r13.f72896q0
            if (r13 == 0) goto L67
            com.apple.android.music.common.actionsheet.ReactionsViewModel r13 = r13.f46412g0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r13 = r13.getShowEmojiBarLiveData()
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            r13.postValue(r14)
            return
        L4a:
            com.apple.android.music.player.e1 r14 = r13.f72896q0
            com.apple.android.music.model.PlaybackItem r13 = r13.f72897r0
            if (r14 == 0) goto L67
            android.content.Context r15 = r1.getContext()
            r14.A0(r15, r13)
            return
        L58:
            com.apple.android.music.player.e1 r14 = r13.f72896q0
            com.apple.android.music.model.CollectionItemView r15 = r13.f72898s0
            com.apple.android.music.model.PlaybackItem r13 = r13.f72897r0
            if (r14 == 0) goto L67
            android.content.Context r0 = r1.getContext()
            r14.B0(r0, r13, r15)
        L67:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 356(0x164, float:4.99E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.u0(r3)
            return r1
        Lf:
            r0 = 355(0x163, float:4.97E-43)
            if (r0 != r3) goto L19
            java.lang.String r4 = (java.lang.String) r4
            r2.t0(r4)
            return r1
        L19:
            r0 = 330(0x14a, float:4.62E-43)
            if (r0 != r3) goto L23
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.r0(r4)
            return r1
        L23:
            r0 = 92
            if (r0 != r3) goto L2d
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L2d:
            r0 = 450(0x1c2, float:6.3E-43)
            if (r0 != r3) goto L37
            java.lang.String r4 = (java.lang.String) r4
            r2.v0(r4)
            return r1
        L37:
            r0 = 91
            if (r0 != r3) goto L41
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L41:
            r0 = 341(0x155, float:4.78E-43)
            if (r0 != r3) goto L4b
            java.lang.String r4 = (java.lang.String) r4
            r2.s0(r4)
            return r1
        L4b:
            r0 = 95
            if (r0 != r3) goto L55
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L55:
            r0 = 21
            if (r0 != r3) goto L5f
            java.lang.String r4 = (java.lang.String) r4
            r2.setArtistId(r4)
            return r1
        L5f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r58 = this;
            r1 = r58
            monitor-enter(r58)
            long r2 = r1.f72969E0     // Catch: java.lang.Throwable -> L4f3
            r4 = 0
            r1.f72969E0 = r4     // Catch: java.lang.Throwable -> L4f3
            monitor-exit(r58)     // Catch: java.lang.Throwable -> L4f3
            int r0 = r1.f72904y0
            java.lang.String r6 = r1.f72903x0
            com.apple.android.music.player.Y0 r7 = r1.f72899t0
            com.apple.android.music.model.PlaybackItem r8 = r1.f72897r0
            java.lang.String r9 = r1.f72901v0
            com.apple.android.music.model.CollectionItemView r10 = r1.f72898s0
            java.lang.String r13 = r1.f72902w0
            com.apple.android.music.player.e1 r11 = r1.f72896q0
            r14 = 286728(0x46008, double:1.416625E-318)
            long r16 = r2 & r14
            int r12 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r22 = r4
            if (r12 == 0) goto L2c
            if (r7 == 0) goto L2c
            boolean r5 = r7.f46310g
            int r12 = r7.f46307d
            goto L2e
        L2c:
            r5 = 0
            r12 = 0
        L2e:
            r16 = 493616(0x78830, double:2.438787E-318)
            long r16 = r2 & r16
            int r16 = (r16 > r22 ? 1 : (r16 == r22 ? 0 : -1))
            r24 = 458768(0x70010, double:2.266615E-318)
            r17 = 294928(0x48010, double:1.45714E-318)
            r19 = 4194304(0x400000, double:2.0722615E-317)
            r26 = 262192(0x40030, double:1.2954E-318)
            r28 = 262160(0x40010, double:1.295242E-318)
            r21 = 8
            r30 = 1
            r31 = 0
            r32 = 0
            if (r16 == 0) goto L1ac
            long r33 = r2 & r26
            int r16 = (r33 > r22 ? 1 : (r33 == r22 ? 0 : -1))
            if (r16 == 0) goto L78
            if (r8 == 0) goto L61
            int r33 = r8.getContentType()
            r55 = r14
            r14 = r33
            r33 = r55
            goto L64
        L61:
            r33 = r14
            r14 = 0
        L64:
            r15 = 30
            if (r14 != r15) goto L6b
            r14 = r30
            goto L6c
        L6b:
            r14 = 0
        L6c:
            if (r16 == 0) goto L7b
            if (r14 == 0) goto L73
            long r2 = r2 | r19
            goto L7b
        L73:
            r15 = 2097152(0x200000, double:1.036131E-317)
            long r2 = r2 | r15
            goto L7b
        L78:
            r33 = r14
            r14 = 0
        L7b:
            long r15 = r2 & r17
            int r15 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            if (r15 == 0) goto Lf1
            if (r8 == 0) goto L8c
            int r16 = r8.getLikeState()
            r4 = r16
        L89:
            r35 = r2
            goto L8e
        L8c:
            r4 = 0
            goto L89
        L8e:
            r2 = 2
            if (r4 != r2) goto L94
            r2 = r30
            goto L95
        L94:
            r2 = 0
        L95:
            if (r15 == 0) goto La7
            if (r2 == 0) goto La1
            r3 = 68736253952(0x1001000000, double:3.39602217015E-313)
        L9e:
            long r3 = r35 | r3
            goto La9
        La1:
            r3 = 34368126976(0x800800000, double:1.69801108508E-313)
            goto L9e
        La7:
            r3 = r35
        La9:
            if (r2 == 0) goto Lbb
            android.widget.ImageView r15 = r1.f72887h0
            android.content.res.Resources r15 = r15.getResources()
            r37 = r2
            r2 = 2132020078(0x7f140b6e, float:1.9678509E38)
            java.lang.String r2 = r15.getString(r2)
            goto Lca
        Lbb:
            r37 = r2
            android.widget.ImageView r2 = r1.f72887h0
            android.content.res.Resources r2 = r2.getResources()
            r15 = 2132018520(0x7f140558, float:1.9675349E38)
            java.lang.String r2 = r2.getString(r15)
        Lca:
            if (r37 == 0) goto Ldc
            android.widget.ImageView r15 = r1.f72887h0
            android.content.Context r15 = r15.getContext()
            r35 = r2
            r2 = 2131232248(0x7f0805f8, float:1.80806E38)
            android.graphics.drawable.Drawable r2 = Bj.a.f(r15, r2)
            goto Leb
        Ldc:
            r35 = r2
            android.widget.ImageView r2 = r1.f72887h0
            android.content.Context r2 = r2.getContext()
            r15 = 2131232247(0x7f0805f7, float:1.8080598E38)
            android.graphics.drawable.Drawable r2 = Bj.a.f(r2, r15)
        Leb:
            r55 = r3
            r4 = r2
            r2 = r55
            goto Lf7
        Lf1:
            r35 = r2
            r4 = r31
            r35 = r4
        Lf7:
            long r36 = r2 & r28
            int r15 = (r36 > r22 ? 1 : (r36 == r22 ? 0 : -1))
            if (r15 == 0) goto L17b
            if (r8 == 0) goto L108
            int r32 = r8.getContentType()
            java.lang.String r36 = r8.getArtworkBGColor()
            goto L10c
        L108:
            r36 = r31
            r32 = 0
        L10c:
            java.lang.Integer r32 = java.lang.Integer.valueOf(r32)
            boolean r32 = com.apple.android.music.collection.mediaapi.controller.b.c.a(r32)
            r37 = r2
            int r2 = com.apple.android.music.utils.F.o(r36)
            if (r15 == 0) goto L12c
            if (r32 == 0) goto L126
            r39 = 17180917760(0x400100000, double:8.488501229E-314)
        L123:
            long r36 = r37 | r39
            goto L12e
        L126:
            r39 = 8590458880(0x200080000, double:4.2442506146E-314)
            goto L123
        L12c:
            r36 = r37
        L12e:
            if (r32 == 0) goto L132
            r3 = 0
            goto L134
        L132:
            r3 = r21
        L134:
            if (r32 == 0) goto L146
            android.widget.ImageView r15 = r1.f72888i0
            android.content.res.Resources r15 = r15.getResources()
            r32 = r3
            r3 = 2131166742(0x7f070616, float:1.7947738E38)
            float r3 = r15.getDimension(r3)
            goto L155
        L146:
            r32 = r3
            android.widget.ImageView r3 = r1.f72888i0
            android.content.res.Resources r3 = r3.getResources()
            r15 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = r3.getDimension(r15)
        L155:
            r15 = -1
            if (r2 == r15) goto L15b
            r15 = r30
            goto L15c
        L15b:
            r15 = 0
        L15c:
            long r38 = r36 & r28
            int r38 = (r38 > r22 ? 1 : (r38 == r22 ? 0 : -1))
            if (r38 == 0) goto L169
            if (r15 == 0) goto L177
            r38 = 1342177280(0x50000000, double:6.631236847E-315)
        L167:
            long r36 = r36 | r38
        L169:
            r55 = r15
            r15 = r2
            r56 = r36
            r37 = r3
            r36 = r32
            r2 = r56
            r32 = r55
            goto L184
        L177:
            r38 = 671088640(0x28000000, double:3.315618423E-315)
            goto L167
        L17b:
            r37 = r2
            r15 = 0
            r36 = 0
            r37 = r32
            r32 = 0
        L184:
            long r38 = r2 & r24
            int r38 = (r38 > r22 ? 1 : (r38 == r22 ? 0 : -1))
            if (r38 == 0) goto L1a7
            if (r8 == 0) goto L1a7
            boolean r38 = r8.isExplicit()
            java.lang.String r39 = r8.getTitle()
            r41 = r38
            r42 = r39
        L198:
            r55 = r37
            r37 = r11
            r11 = r35
            r56 = r2
            r2 = r36
            r35 = r56
            r3 = r55
            goto L1c0
        L1a7:
            r42 = r31
            r41 = 0
            goto L198
        L1ac:
            r33 = r14
            r35 = r2
            r37 = r11
            r4 = r31
            r11 = r4
            r42 = r11
            r3 = r32
            r2 = 0
            r14 = 0
            r15 = 0
            r32 = 0
            r41 = 0
        L1c0:
            r38 = 262656(0x40200, double:1.297693E-318)
            long r43 = r35 & r38
            int r40 = (r43 > r22 ? 1 : (r43 == r22 ? 0 : -1))
            if (r40 == 0) goto L1f0
            if (r9 != 0) goto L1ce
            r43 = r30
            goto L1d0
        L1ce:
            r43 = 0
        L1d0:
            if (r40 == 0) goto L1e2
            if (r43 == 0) goto L1dc
            r44 = 1099511627776(0x10000000000, double:5.43230922487E-312)
        L1d9:
            long r35 = r35 | r44
            goto L1e2
        L1dc:
            r44 = 549755813888(0x8000000000, double:2.716154612436E-312)
            goto L1d9
        L1e2:
            if (r43 == 0) goto L1e7
            r40 = r21
            goto L1e9
        L1e7:
            r40 = 0
        L1e9:
            r55 = r40
            r40 = r13
            r13 = r55
            goto L1f3
        L1f0:
            r40 = r13
            r13 = 0
        L1f3:
            r43 = 263680(0x40600, double:1.30275E-318)
            long r45 = r35 & r43
            int r45 = (r45 > r22 ? 1 : (r45 == r22 ? 0 : -1))
            r46 = 263168(0x40400, double:1.300223E-318)
            if (r45 == 0) goto L27d
            long r48 = r35 & r46
            int r45 = (r48 > r22 ? 1 : (r48 == r22 ? 0 : -1))
            if (r45 == 0) goto L224
            if (r40 == 0) goto L20a
            r48 = r30
            goto L20c
        L20a:
            r48 = 0
        L20c:
            if (r45 == 0) goto L21e
            if (r48 == 0) goto L218
            r49 = 4294967296(0x100000000, double:2.121995791E-314)
        L215:
            long r35 = r35 | r49
            goto L21e
        L218:
            r49 = 2147483648(0x80000000, double:1.0609978955E-314)
            goto L215
        L21e:
            if (r48 == 0) goto L221
            goto L224
        L221:
            r45 = r21
            goto L226
        L224:
            r45 = 0
        L226:
            if (r40 != 0) goto L22b
            r48 = r30
            goto L22d
        L22b:
            r48 = 0
        L22d:
            long r49 = r35 & r46
            int r49 = (r49 > r22 ? 1 : (r49 == r22 ? 0 : -1))
            if (r49 == 0) goto L243
            if (r48 == 0) goto L23d
            r49 = 274877906944(0x4000000000, double:1.35807730622E-312)
        L23a:
            long r35 = r35 | r49
            goto L243
        L23d:
            r49 = 137438953472(0x2000000000, double:6.7903865311E-313)
            goto L23a
        L243:
            long r49 = r35 & r43
            int r49 = (r49 > r22 ? 1 : (r49 == r22 ? 0 : -1))
            if (r49 == 0) goto L259
            if (r48 == 0) goto L253
            r49 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
        L250:
            long r35 = r35 | r49
            goto L259
        L253:
            r49 = 2199023255552(0x20000000000, double:1.086461844974E-311)
            goto L250
        L259:
            long r49 = r35 & r46
            int r49 = (r49 > r22 ? 1 : (r49 == r22 ? 0 : -1))
            if (r49 == 0) goto L273
            if (r48 == 0) goto L264
            r49 = 0
            goto L266
        L264:
            r49 = r21
        L266:
            r55 = r45
            r45 = r14
            r14 = r55
            r55 = r49
            r49 = r15
            r15 = r55
            goto L285
        L273:
            r49 = r45
            r45 = r14
            r14 = r49
            r49 = r15
            r15 = 0
            goto L285
        L27d:
            r45 = r14
            r49 = r15
            r14 = 0
            r15 = 0
            r48 = 0
        L285:
            r50 = 264208(0x40810, double:1.30536E-318)
            long r52 = r35 & r50
            int r52 = (r52 > r22 ? 1 : (r52 == r22 ? 0 : -1))
            if (r52 == 0) goto L297
            if (r37 == 0) goto L297
            java.lang.String r52 = com.apple.android.music.player.e1.y0(r8)
            r54 = r52
            goto L299
        L297:
            r54 = r31
        L299:
            long r52 = r35 & r28
            int r52 = (r52 > r22 ? 1 : (r52 == r22 ? 0 : -1))
            if (r52 == 0) goto L2c5
            r52 = r7
            r7 = 2131099694(0x7f06002e, float:1.7811748E38)
            r53 = r10
            if (r32 == 0) goto L2ab
            r10 = r49
            goto L2b1
        L2ab:
            com.google.android.material.card.MaterialCardView r10 = r1.f72886g0
            int r10 = androidx.databinding.ViewDataBinding.p(r10, r7)
        L2b1:
            if (r32 == 0) goto L2b6
            r32 = r10
            goto L2c0
        L2b6:
            r32 = r10
            com.apple.android.music.player.PlayerTransitionImageView r10 = r1.f72878Y
            int r7 = androidx.databinding.ViewDataBinding.p(r10, r7)
            r49 = r7
        L2c0:
            r7 = r32
            r10 = r49
            goto L2cb
        L2c5:
            r52 = r7
            r53 = r10
            r7 = 0
            r10 = 0
        L2cb:
            long r19 = r35 & r19
            int r19 = (r19 > r22 ? 1 : (r19 == r22 ? 0 : -1))
            if (r19 == 0) goto L308
            if (r8 == 0) goto L2e0
            r20 = r8
            com.apple.android.music.model.BaseShow r20 = (com.apple.android.music.model.BaseShow) r20
            r32 = r20
            r20 = r14
            r14 = r32
        L2dd:
            r32 = r15
            goto L2e5
        L2e0:
            r20 = r14
            r14 = r31
            goto L2dd
        L2e5:
            r15 = 5
            r1.n0(r15, r14)
            if (r14 == 0) goto L2f0
            java.lang.String r14 = r14.getArtistId()
            goto L2f2
        L2f0:
            r14 = r31
        L2f2:
            if (r14 != 0) goto L2f5
            goto L2f7
        L2f5:
            r30 = 0
        L2f7:
            if (r19 == 0) goto L305
            if (r30 == 0) goto L301
            r14 = 67108864(0x4000000, double:3.3156184E-316)
        L2fe:
            long r35 = r35 | r14
            goto L305
        L301:
            r14 = 33554432(0x2000000, double:1.6578092E-316)
            goto L2fe
        L305:
            if (r30 == 0) goto L30c
            goto L30e
        L308:
            r20 = r14
            r32 = r15
        L30c:
            r21 = 0
        L30e:
            long r14 = r35 & r26
            int r26 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            if (r26 == 0) goto L317
            if (r45 == 0) goto L317
            goto L319
        L317:
            r21 = 0
        L319:
            long r14 = r35 & r43
            int r27 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            if (r27 == 0) goto L323
            if (r48 == 0) goto L323
            r31 = r9
        L323:
            long r14 = r35 & r28
            int r14 = (r14 > r22 ? 1 : (r14 == r22 ? 0 : -1))
            if (r14 == 0) goto L347
            com.apple.android.music.player.PlayerTransitionImageView r14 = r1.f72878Y
            android.graphics.drawable.ColorDrawable r15 = new android.graphics.drawable.ColorDrawable
            r15.<init>(r10)
            r14.setBackground(r15)
            com.google.android.material.card.MaterialCardView r10 = r1.f72886g0
            r10.setCardBackgroundColor(r7)
            android.widget.ImageView r7 = r1.f72887h0
            r7.setVisibility(r2)
            android.widget.ImageView r2 = r1.f72888i0
            I2.f.e(r2, r3)
            q8.t2 r2 = r1.f72891l0
            r2.p0(r8)
        L347:
            r2 = 262144(0x40000, double:1.295163E-318)
            long r2 = r35 & r2
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L3e0
            com.apple.android.music.player.PlayerTransitionImageView r2 = r1.f72878Y
            r3 = 0
            r2.setDefaultBackgroundVisible(r3)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f72880a0
            android.content.res.Resources r3 = r2.getResources()
            r7 = 2131166472(0x7f070508, float:1.794719E38)
            float r3 = r3.getDimension(r7)
            androidx.constraintlayout.widget.ConstraintLayout r7 = r1.f72880a0
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131166630(0x7f0705a6, float:1.794751E38)
            float r7 = r7.getDimension(r8)
            float r3 = r3 - r7
            p338q8.G0.z(r2, r3)
            q8.R0 r2 = r1.f72882c0
            android.view.View r3 = r1.f30564d
            android.content.res.Resources r3 = r3.getResources()
            r7 = 2131165492(0x7f070134, float:1.7945203E38)
            float r3 = r3.getDimension(r7)
            r2.o0(r3)
            q8.R0 r2 = r1.f72882c0
            android.view.View r3 = r1.f30564d
            android.content.res.Resources r3 = r3.getResources()
            r7 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r3 = r3.getDimension(r7)
            r2.q0(r3)
            q8.R0 r2 = r1.f72882c0
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.p0(r3)
            q8.R0 r2 = r1.f72882c0
            r3 = 0
            r2.r0(r3)
            q8.Aa r2 = r1.f72883d0
            android.view.View r2 = r2.f30564d
            U8.b r3 = r1.f72967C0
            r2.setOnClickListener(r3)
            android.widget.ImageView r2 = r1.f72887h0
            U8.b r3 = r1.f72970z0
            r2.setOnClickListener(r3)
            android.widget.ImageView r2 = r1.f72888i0
            U8.b r3 = r1.f72965A0
            r2.setOnClickListener(r3)
            q8.t2 r2 = r1.f72891l0
            android.view.View r3 = r1.f30564d
            android.content.res.Resources r3 = r3.getResources()
            r7 = 2131166473(0x7f070509, float:1.7947192E38)
            float r3 = r3.getDimension(r7)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            r2.x0(r3)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72893n0
            U8.b r3 = r1.f72966B0
            r2.setOnClickListener(r3)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72894o0
            U8.b r3 = r1.f72968D0
            r2.setOnClickListener(r3)
        L3e0:
            long r2 = r35 & r38
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L3fa
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72879Z
            I2.e.a(r2, r9)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72879Z
            r2.setVisibility(r13)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f72880a0
            r2.setVisibility(r13)
            android.view.View r2 = r1.f72881b0
            r2.setVisibility(r13)
        L3fa:
            r2 = 262400(0x40100, double:1.29643E-318)
            long r2 = r35 & r2
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L408
            q8.Aa r2 = r1.f72883d0
            r2.o0(r6)
        L408:
            r2 = 262272(0x40080, double:1.295796E-318)
            long r2 = r35 & r2
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L416
            q8.Aa r2 = r1.f72883d0
            r2.p0(r0)
        L416:
            long r2 = r35 & r33
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L429
            androidx.databinding.f r0 = r1.f30570k
            q8.kb r0 = r0.o()
            com.google.android.material.card.MaterialCardView r2 = r1.f72886g0
            com.apple.android.music.player.E0 r0 = (com.apple.android.music.player.E0) r0
            r0.P(r2, r12, r5)
        L429:
            long r2 = r35 & r17
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L43e
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 4
            if (r0 < r2) goto L439
            android.widget.ImageView r0 = r1.f72887h0
            r0.setContentDescription(r11)
        L439:
            android.widget.ImageView r0 = r1.f72887h0
            r0.setImageDrawable(r4)
        L43e:
            long r2 = r35 & r46
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L474
            com.apple.android.music.common.views.Monogram r0 = r1.f72889j0
            r2 = r32
            r0.setVisibility(r2)
            com.apple.android.music.common.CustomImageView r0 = r1.f72892m0
            r2 = r20
            r0.setVisibility(r2)
            androidx.databinding.f r0 = r1.f30570k
            r11 = r0
            q8.w0 r11 = (p338q8.InterfaceC6171w0) r11
            com.apple.android.music.common.CustomImageView r12 = r1.f72892m0
            r18 = 0
            r19 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r0 = r21
            r21 = 0
            r2 = r0
            r3 = r31
            r0 = r37
            r13 = r40
            p338q8.G0.m(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L47a
        L474:
            r2 = r21
            r3 = r31
            r0 = r37
        L47a:
            if (r27 == 0) goto L481
            com.apple.android.music.common.views.Monogram r4 = r1.f72889j0
            r4.setUserName(r3)
        L481:
            r3 = 264192(0x40800, double:1.30528E-318)
            long r3 = r35 & r3
            int r3 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r3 == 0) goto L48f
            q8.t2 r3 = r1.f72891l0
            r3.q0(r0)
        L48f:
            r3 = 262208(0x40040, double:1.29548E-318)
            long r3 = r35 & r3
            int r0 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r0 == 0) goto L49f
            q8.t2 r0 = r1.f72891l0
            r3 = r53
            r0.o0(r3)
        L49f:
            r3 = 262152(0x40008, double:1.295203E-318)
            long r3 = r35 & r3
            int r0 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r0 == 0) goto L4af
            q8.t2 r0 = r1.f72891l0
            r3 = r52
            r0.w0(r3)
        L4af:
            long r3 = r35 & r50
            int r0 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r0 == 0) goto L4bc
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72893n0
            r3 = r54
            I2.e.a(r0, r3)
        L4bc:
            if (r26 == 0) goto L4c3
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72893n0
            r0.setVisibility(r2)
        L4c3:
            r2 = 327696(0x50010, double:1.619033E-318)
            long r2 = r35 & r2
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto L4d4
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72894o0
            r2 = r42
            I2.e.a(r0, r2)
            goto L4d6
        L4d4:
            r2 = r42
        L4d6:
            long r3 = r35 & r24
            int r0 = (r3 > r22 ? 1 : (r3 == r22 ? 0 : -1))
            if (r0 == 0) goto L4e3
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72894o0
            r3 = r41
            p338q8.T1.b(r0, r3, r2)
        L4e3:
            q8.Aa r0 = r1.f72883d0
            r0.m()
            q8.t2 r0 = r1.f72891l0
            r0.m()
            q8.R0 r0 = r1.f72882c0
            r0.m()
            return
        L4f3:
            r0 = move-exception
            monitor-exit(r58)     // Catch: java.lang.Throwable -> L4f3
            throw r0
    }

    @Override // p338q8.AbstractC5995la
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 6
            r4.n0(r0, r5)
            r4.f72898s0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L18
            r2 = 64
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 91
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 4
            r4.n0(r0, r5)
            r4.f72897r0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L18
            r2 = 16
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f72896q0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L14
            r2 = 2048(0x800, double:1.012E-320)
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void r0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 3
            r4.n0(r0, r5)
            r4.f72899t0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L18
            r2 = 8
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void s0(java.lang.String r5) {
            r4 = this;
            r4.f72902w0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L14
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 341(0x155, float:4.78E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void setArtistId(java.lang.String r5) {
            r4 = this;
            r4.f72900u0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L14
            r2 = 4096(0x1000, double:2.0237E-320)
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 21
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void t0(java.lang.String r5) {
            r4 = this;
            r4.f72903x0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 355(0x163, float:4.97E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5995la
    public final void u0(int r5) {
            r4 = this;
            r4.f72904y0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 356(0x164, float:4.99E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Aa r0 = r4.f72883d0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.t2 r0 = r4.f72891l0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.R0 r4 = r4.f72882c0
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // p338q8.AbstractC5995la
    public final void v0(java.lang.String r5) {
            r4 = this;
            r4.f72901v0 = r5
            monitor-enter(r4)
            long r0 = r4.f72969E0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f72969E0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 450(0x1c2, float:6.3E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 262144(0x40000, double:1.295163E-318)
            r2.f72969E0 = r0     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            q8.Aa r0 = r2.f72883d0
            r0.x()
            q8.t2 r0 = r2.f72891l0
            r0.x()
            q8.R0 r0 = r2.f72882c0
            r0.x()
            r2.b0()
            return
        L1a:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }
}
