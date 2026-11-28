package com.apple.android.music.player.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/player/viewmodel/EmojiBar;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "", "emojiArrString", "", "setEmojis", "([Ljava/lang/String;)V", "emoji", "setSelectedEmoji", "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "h", "Landroidx/lifecycle/MutableLiveData;", "getOnEmojiBarEmojiSelectedLiveData", "()Landroidx/lifecycle/MutableLiveData;", "onEmojiBarEmojiSelectedLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiBar extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.View f47106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.view.View f47107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.LayoutInflater f47108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f47109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String[] f47111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f47112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.String> f47113h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f47114j;

    public EmojiBar(android.content.Context r7) {
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>(r7)
            r7 = 0
            java.lang.String[] r0 = new java.lang.String[r7]
            r6.f47111f = r0
            r0 = 1
            r6.f47112g = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r6.f47113h = r0
            r6.setOrientation(r7)
            android.content.Context r7 = r6.getContext()
            r0 = 2131232749(0x7f0807ed, float:1.8081616E38)
            android.graphics.drawable.Drawable r7 = r7.getDrawable(r0)
            r6.setBackground(r7)
            java.lang.String r4 = "👎"
            java.lang.String r5 = "💔"
            java.lang.String r0 = "👍"
            java.lang.String r1 = "❤️"
            java.lang.String r2 = "🎉"
            java.lang.String r3 = "🔥"
            java.lang.String[] r7 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            r6.setEmojis(r7)
            r7 = 17
            r6.setGravity(r7)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r0 = 2131165494(0x7f070136, float:1.7945207E38)
            float r7 = r7.getDimension(r0)
            android.content.Context r0 = r6.getContext()
            com.apple.android.music.utils.f1.c(r7, r0)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r0 = 2131166146(0x7f0703c2, float:1.794653E38)
            float r7 = r7.getDimension(r0)
            int r7 = (int) r7
            r6.f47110e = r7
            android.content.Context r7 = r6.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            r6.f47108c = r7
            return
    }

    public EmojiBar(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.g(r8, r0)
            r6.<init>(r7, r8)
            r7 = 0
            java.lang.String[] r8 = new java.lang.String[r7]
            r6.f47111f = r8
            r8 = 1
            r6.f47112g = r8
            androidx.lifecycle.MutableLiveData r8 = new androidx.lifecycle.MutableLiveData
            r8.<init>()
            r6.f47113h = r8
            r6.setOrientation(r7)
            android.content.Context r7 = r6.getContext()
            r8 = 2131232749(0x7f0807ed, float:1.8081616E38)
            android.graphics.drawable.Drawable r7 = r7.getDrawable(r8)
            r6.setBackground(r7)
            java.lang.String r4 = "👎"
            java.lang.String r5 = "💔"
            java.lang.String r0 = "👍"
            java.lang.String r1 = "❤️"
            java.lang.String r2 = "🎉"
            java.lang.String r3 = "🔥"
            java.lang.String[] r7 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            r6.setEmojis(r7)
            r7 = 17
            r6.setGravity(r7)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131165494(0x7f070136, float:1.7945207E38)
            float r7 = r7.getDimension(r8)
            android.content.Context r8 = r6.getContext()
            com.apple.android.music.utils.f1.c(r7, r8)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131166146(0x7f0703c2, float:1.794653E38)
            float r7 = r7.getDimension(r8)
            int r7 = (int) r7
            r6.f47110e = r7
            android.content.Context r7 = r6.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            r6.f47108c = r7
            return
    }

    public EmojiBar(android.content.Context r7, android.util.AttributeSet r8, int r9) {
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.g(r8, r0)
            r6.<init>(r7, r8, r9)
            r7 = 0
            java.lang.String[] r8 = new java.lang.String[r7]
            r6.f47111f = r8
            r8 = 1
            r6.f47112g = r8
            androidx.lifecycle.MutableLiveData r8 = new androidx.lifecycle.MutableLiveData
            r8.<init>()
            r6.f47113h = r8
            r6.setOrientation(r7)
            android.content.Context r7 = r6.getContext()
            r8 = 2131232749(0x7f0807ed, float:1.8081616E38)
            android.graphics.drawable.Drawable r7 = r7.getDrawable(r8)
            r6.setBackground(r7)
            java.lang.String r4 = "👎"
            java.lang.String r5 = "💔"
            java.lang.String r0 = "👍"
            java.lang.String r1 = "❤️"
            java.lang.String r2 = "🎉"
            java.lang.String r3 = "🔥"
            java.lang.String[] r7 = new java.lang.String[]{r0, r1, r2, r3, r4, r5}
            r6.setEmojis(r7)
            r7 = 17
            r6.setGravity(r7)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131165494(0x7f070136, float:1.7945207E38)
            float r7 = r7.getDimension(r8)
            android.content.Context r8 = r6.getContext()
            com.apple.android.music.utils.f1.c(r7, r8)
            android.content.Context r7 = r6.getContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131166146(0x7f0703c2, float:1.794653E38)
            float r7 = r7.getDimension(r8)
            int r7 = (int) r7
            r6.f47110e = r7
            android.content.Context r7 = r6.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            r6.f47108c = r7
            return
    }

    public final void a() {
            r5 = this;
            boolean r0 = r5.f47114j
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L41
            android.view.View r0 = r5.f47106a
            if (r0 == 0) goto Lf
            r5.removeView(r0)
            r5.f47106a = r2
        Lf:
            android.view.View r0 = r5.f47107b
            if (r0 != 0) goto La6
            java.lang.String r0 = r5.f47109d
            if (r0 == 0) goto L3d
            android.view.View r0 = r5.b(r0)
            r0.toString()
            r5.addView(r0)
            r2 = 1091567616(0x41100000, float:9.0)
            android.content.Context r3 = r5.getContext()
            float r2 = com.apple.android.music.utils.f1.b(r2, r3)
            int r2 = (int) r2
            r3 = 1086324736(0x40c00000, float:6.0)
            android.content.Context r4 = r5.getContext()
            float r3 = com.apple.android.music.utils.f1.b(r3, r4)
            int r3 = (int) r3
            r0.setPadding(r2, r1, r3, r1)
            r5.f47107b = r0
            return
        L3d:
            C3.C0993k.e()
            return
        L41:
            boolean r0 = r5.f47112g
            if (r0 == 0) goto La6
            android.view.View r0 = r5.f47107b
            if (r0 == 0) goto L4e
            r5.removeView(r0)
            r5.f47107b = r2
        L4e:
            android.view.View r0 = r5.f47106a
            if (r0 != 0) goto La6
            android.view.LayoutInflater r0 = r5.f47108c
            if (r0 == 0) goto L5d
            r3 = 2131559495(0x7f0d0447, float:1.8744336E38)
            android.view.View r2 = r0.inflate(r3, r2)
        L5d:
            r5.f47106a = r2
            if (r2 == 0) goto L6a
            com.apple.android.music.collection.mediaapi.fragment.s r0 = new com.apple.android.music.collection.mediaapi.fragment.s
            r3 = 1
            r0.<init>(r5, r3)
            r2.setOnClickListener(r0)
        L6a:
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r2 = -2
            r0.<init>(r2, r2)
            android.content.Context r2 = r5.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165491(0x7f070133, float:1.79452E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r0.height = r2
            r0.width = r2
            int r2 = r5.f47110e
            int r2 = r2 / 2
            android.content.Context r3 = r5.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166629(0x7f0705a5, float:1.7947509E38)
            float r3 = r3.getDimension(r4)
            int r3 = (int) r3
            r0.setMargins(r2, r1, r3, r1)
            android.view.View r1 = r5.f47106a
            if (r1 == 0) goto La1
            r1.setLayoutParams(r0)
        La1:
            android.view.View r0 = r5.f47106a
            r5.addView(r0)
        La6:
            return
    }

    public final android.view.View b(java.lang.String r6) {
            r5 = this;
            android.view.LayoutInflater r0 = r5.f47108c
            kotlin.jvm.internal.l.d(r0)
            q8.W2 r1 = androidx.databinding.g.f30585b
            r2 = 0
            r3 = 0
            r4 = 2131558926(0x7f0d020e, float:1.8743182E38)
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r0, r4, r2, r3, r1)
            java.lang.String r1 = "inflate(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            q8.r3 r0 = (p338q8.C6089r3) r0
            r0.o0(r6)
            java.lang.String r1 = r5.f47109d
            boolean r1 = kotlin.jvm.internal.l.c(r6, r1)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.p0(r1)
            com.apple.android.music.common.views.S r1 = new com.apple.android.music.common.views.S
            r2 = 1
            r1.<init>(r6, r2, r5)
            android.view.View r5 = r0.f30564d
            r5.setOnClickListener(r1)
            return r5
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getOnEmojiBarEmojiSelectedLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.f47113h
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r5 = this;
            super.onAttachedToWindow()
            java.lang.String[] r0 = r5.f47111f
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L16
            r4 = r0[r3]
            android.view.View r4 = r5.b(r4)
            r5.addView(r4)
            int r3 = r3 + 1
            goto L8
        L16:
            r5.a()
            boolean r0 = r5.f47114j
            r1 = 1088421888(0x40e00000, float:7.0)
            if (r0 == 0) goto L35
            android.content.Context r0 = r5.getContext()
            float r0 = com.apple.android.music.utils.f1.b(r1, r0)
            int r0 = (int) r0
            android.content.Context r3 = r5.getContext()
            float r1 = com.apple.android.music.utils.f1.b(r1, r3)
            int r1 = (int) r1
            r5.setPadding(r0, r2, r1, r2)
            return
        L35:
            boolean r0 = r5.f47112g
            if (r0 == 0) goto L50
            android.content.Context r0 = r5.getContext()
            float r0 = com.apple.android.music.utils.f1.b(r1, r0)
            int r0 = (int) r0
            r1 = 1077936128(0x40400000, float:3.0)
            android.content.Context r3 = r5.getContext()
            float r1 = com.apple.android.music.utils.f1.b(r1, r3)
            int r1 = (int) r1
            r5.setPadding(r0, r2, r1, r2)
        L50:
            return
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            android.content.res.Resources r3 = r1.getResources()
            r0 = 2131165490(0x7f070132, float:1.7945199E38)
            float r3 = r3.getDimension(r0)
            int r3 = (int) r3
            r0 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            super.onMeasure(r2, r3)
            return
    }

    public final void setEmojis(java.lang.String[] r2) {
            r1 = this;
            java.lang.String r0 = "emojiArrString"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f47111f = r2
            return
    }

    public final void setSelectedEmoji(java.lang.String r7) {
            r6 = this;
            r6.f47109d = r7
            r0 = 0
            r1 = r0
            r2 = r1
        L5:
            int r3 = r6.getChildCount()
            r4 = 1
            if (r2 >= r3) goto Le
            r3 = r4
            goto Lf
        Le:
            r3 = r0
        Lf:
            if (r3 == 0) goto L44
            int r3 = r2 + 1
            android.view.View r2 = r6.getChildAt(r2)
            if (r2 == 0) goto L3e
            int r4 = r1 + 1
            if (r1 < 0) goto L39
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.c(r2)
            q8.r3 r1 = (p338q8.C6089r3) r1
            if (r1 == 0) goto L36
            java.lang.Object r2 = r1.f73094Z
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r5 = r6.f47109d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.p0(r2)
        L36:
            r2 = r3
            r1 = r4
            goto L5
        L39:
            p042bi.o.z()
            r6 = 0
            throw r6
        L3e:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            r6.<init>()
            throw r6
        L44:
            if (r7 == 0) goto L54
            java.lang.String[] r1 = r6.f47111f
            boolean r1 = p042bi.n.N(r1, r7)
            if (r1 != 0) goto L54
            r6.f47114j = r4
            r6.a()
            return
        L54:
            if (r7 != 0) goto L5f
            android.view.View r7 = r6.f47107b
            if (r7 == 0) goto L5f
            r6.f47114j = r0
            r6.a()
        L5f:
            return
    }
}
