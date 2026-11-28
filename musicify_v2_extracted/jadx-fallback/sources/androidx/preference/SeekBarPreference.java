package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends androidx.preference.Preference {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final androidx.preference.SeekBarPreference.b f32958A0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f32959p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f32960q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f32961r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f32962s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f32963t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public android.widget.SeekBar f32964u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public android.widget.TextView f32965v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final boolean f32966w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final boolean f32967x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final boolean f32968y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final androidx.preference.SeekBarPreference.a f32969z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.widget.SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.SeekBarPreference f32970a;

        public a(androidx.preference.SeekBarPreference r1) {
                r0 = this;
                r0.<init>()
                r0.f32970a = r1
                return
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(android.widget.SeekBar r1, int r2, boolean r3) {
                r0 = this;
                androidx.preference.SeekBarPreference r0 = r0.f32970a
                if (r3 == 0) goto L10
                boolean r3 = r0.f32968y0
                if (r3 != 0) goto Lc
                boolean r3 = r0.f32963t0
                if (r3 != 0) goto L10
            Lc:
                r0.J(r1)
                return
            L10:
                int r1 = r0.f32960q0
                int r2 = r2 + r1
                android.widget.TextView r0 = r0.f32965v0
                if (r0 == 0) goto L1e
                java.lang.String r1 = java.lang.String.valueOf(r2)
                r0.setText(r1)
            L1e:
                return
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(android.widget.SeekBar r1) {
                r0 = this;
                androidx.preference.SeekBarPreference r0 = r0.f32970a
                r1 = 1
                r0.f32963t0 = r1
                return
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(android.widget.SeekBar r3) {
                r2 = this;
                r0 = 0
                androidx.preference.SeekBarPreference r2 = r2.f32970a
                r2.f32963t0 = r0
                int r0 = r3.getProgress()
                int r1 = r2.f32960q0
                int r0 = r0 + r1
                int r1 = r2.f32959p0
                if (r0 == r1) goto L13
                r2.J(r3)
            L13:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnKeyListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.preference.SeekBarPreference f32971a;

        public b(androidx.preference.SeekBarPreference r1) {
                r0 = this;
                r0.<init>()
                r0.f32971a = r1
                return
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(android.view.View r2, int r3, android.view.KeyEvent r4) {
                r1 = this;
                int r2 = r4.getAction()
                r0 = 0
                if (r2 == 0) goto L8
                return r0
            L8:
                androidx.preference.SeekBarPreference r1 = r1.f32971a
                boolean r2 = r1.f32966w0
                if (r2 != 0) goto L17
                r2 = 21
                if (r3 == r2) goto L16
                r2 = 22
                if (r3 != r2) goto L17
            L16:
                return r0
            L17:
                r2 = 23
                if (r3 == r2) goto L2a
                r2 = 66
                if (r3 != r2) goto L20
                goto L2a
            L20:
                android.widget.SeekBar r1 = r1.f32964u0
                if (r1 != 0) goto L25
                return r0
            L25:
                boolean r1 = r1.onKeyDown(r3, r4)
                return r1
            L2a:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends androidx.preference.Preference.b {
        public static final android.os.Parcelable.Creator<androidx.preference.SeekBarPreference.c> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32974c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<androidx.preference.SeekBarPreference.c> {
            @Override // android.os.Parcelable.Creator
            public final androidx.preference.SeekBarPreference.c createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    androidx.preference.SeekBarPreference$c r0 = new androidx.preference.SeekBarPreference$c
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final androidx.preference.SeekBarPreference.c[] newArray(int r1) {
                    r0 = this;
                    androidx.preference.SeekBarPreference$c[] r0 = new androidx.preference.SeekBarPreference.c[r1]
                    return r0
            }
        }

        static {
                androidx.preference.SeekBarPreference$c$a r0 = new androidx.preference.SeekBarPreference$c$a
                r0.<init>()
                androidx.preference.SeekBarPreference.c.CREATOR = r0
                return
        }

        public c() {
                r1 = this;
                android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
                r1.<init>(r0)
                return
        }

        public c(android.os.Parcel r2) {
                r1 = this;
                r1.<init>(r2)
                int r0 = r2.readInt()
                r1.f32972a = r0
                int r0 = r2.readInt()
                r1.f32973b = r0
                int r2 = r2.readInt()
                r1.f32974c = r2
                return
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r2 = r0.f32972a
                r1.writeInt(r2)
                int r2 = r0.f32973b
                r1.writeInt(r2)
                int r0 = r0.f32974c
                r1.writeInt(r0)
                return
        }
    }

    public SeekBarPreference(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SeekBarPreference(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969808(0x7f0404d0, float:1.7548308E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public SeekBarPreference(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            return
    }

    public SeekBarPreference(android.content.Context r3, android.util.AttributeSet r4, int r5, int r6) {
            r2 = this;
            r2.<init>(r3, r4, r5, r6)
            androidx.preference.SeekBarPreference$a r0 = new androidx.preference.SeekBarPreference$a
            r0.<init>(r2)
            r2.f32969z0 = r0
            androidx.preference.SeekBarPreference$b r0 = new androidx.preference.SeekBarPreference$b
            r0.<init>(r2)
            r2.f32958A0 = r0
            int[] r0 = W4.i.f24788k
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r6)
            r4 = 3
            r5 = 0
            int r4 = r3.getInt(r4, r5)
            r2.f32960q0 = r4
            r4 = 1
            r6 = 100
            int r6 = r3.getInt(r4, r6)
            int r0 = r2.f32960q0
            if (r6 >= r0) goto L2b
            r6 = r0
        L2b:
            int r0 = r2.f32961r0
            if (r6 == r0) goto L34
            r2.f32961r0 = r6
            r2.r()
        L34:
            r6 = 4
            int r6 = r3.getInt(r6, r5)
            int r0 = r2.f32962s0
            if (r6 == r0) goto L4f
            int r0 = r2.f32961r0
            int r1 = r2.f32960q0
            int r0 = r0 - r1
            int r6 = java.lang.Math.abs(r6)
            int r6 = java.lang.Math.min(r0, r6)
            r2.f32962s0 = r6
            r2.r()
        L4f:
            r6 = 2
            boolean r4 = r3.getBoolean(r6, r4)
            r2.f32966w0 = r4
            r4 = 5
            boolean r4 = r3.getBoolean(r4, r5)
            r2.f32967x0 = r4
            r4 = 6
            boolean r4 = r3.getBoolean(r4, r5)
            r2.f32968y0 = r4
            r3.recycle()
            return
    }

    @Override // androidx.preference.Preference
    public final android.os.Parcelable A() {
            r2 = this;
            super.A()
            android.view.AbsSavedState r0 = android.view.AbsSavedState.EMPTY_STATE
            boolean r1 = r2.f32914T
            if (r1 == 0) goto La
            return r0
        La:
            androidx.preference.SeekBarPreference$c r0 = new androidx.preference.SeekBarPreference$c
            r0.<init>()
            int r1 = r2.f32959p0
            r0.f32972a = r1
            int r1 = r2.f32960q0
            r0.f32973b = r1
            int r2 = r2.f32961r0
            r0.f32974c = r2
            return r0
    }

    @Override // androidx.preference.Preference
    public final void B(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L7
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L7:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            boolean r0 = r2.G()
            if (r0 != 0) goto L14
            goto L20
        L14:
            W4.f r0 = r2.f32923b
            android.content.SharedPreferences r0 = r0.c()
            java.lang.String r1 = r2.f32946x
            int r3 = r0.getInt(r1, r3)
        L20:
            r2.H(r3)
            return
    }

    public void H(int r2) {
            r1 = this;
            r0 = 1
            r1.I(r2, r0)
            return
    }

    public final void I(int r4, boolean r5) {
            r3 = this;
            int r0 = r3.f32960q0
            if (r4 >= r0) goto L5
            r4 = r0
        L5:
            int r0 = r3.f32961r0
            if (r4 <= r0) goto La
            r4 = r0
        La:
            int r0 = r3.f32959p0
            if (r4 == r0) goto L52
            r3.f32959p0 = r4
            android.widget.TextView r0 = r3.f32965v0
            if (r0 == 0) goto L1b
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r0.setText(r1)
        L1b:
            boolean r0 = r3.G()
            if (r0 != 0) goto L22
            goto L4d
        L22:
            int r0 = ~r4
            boolean r1 = r3.G()
            if (r1 != 0) goto L2a
            goto L36
        L2a:
            W4.f r1 = r3.f32923b
            android.content.SharedPreferences r1 = r1.c()
            java.lang.String r2 = r3.f32946x
            int r0 = r1.getInt(r2, r0)
        L36:
            if (r4 != r0) goto L39
            goto L4d
        L39:
            W4.f r0 = r3.f32923b
            android.content.SharedPreferences$Editor r0 = r0.b()
            java.lang.String r1 = r3.f32946x
            r0.putInt(r1, r4)
            W4.f r4 = r3.f32923b
            boolean r4 = r4.f24764e
            if (r4 != 0) goto L4d
            r0.apply()
        L4d:
            if (r5 == 0) goto L52
            r3.r()
        L52:
            return
    }

    public final void J(android.widget.SeekBar r3) {
            r2 = this;
            int r0 = r2.f32960q0
            int r1 = r3.getProgress()
            int r1 = r1 + r0
            int r0 = r2.f32959p0
            if (r1 == r0) goto L2f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            boolean r0 = r2.a(r0)
            if (r0 == 0) goto L1a
            r3 = 0
            r2.I(r1, r3)
            return
        L1a:
            int r0 = r2.f32959p0
            int r1 = r2.f32960q0
            int r0 = r0 - r1
            r3.setProgress(r0)
            int r3 = r2.f32959p0
            android.widget.TextView r2 = r2.f32965v0
            if (r2 == 0) goto L2f
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.setText(r3)
        L2f:
            return
    }

    @Override // androidx.preference.Preference
    public void v(W4.h r3) {
            r2 = this;
            super.v(r3)
            androidx.preference.SeekBarPreference$b r0 = r2.f32958A0
            android.view.View r1 = r3.f33215a
            r1.setOnKeyListener(r0)
            r0 = 2131364259(0x7f0a09a3, float:1.834835E38)
            android.view.View r0 = r3.s(r0)
            android.widget.SeekBar r0 = (android.widget.SeekBar) r0
            r2.f32964u0 = r0
            r0 = 2131364263(0x7f0a09a7, float:1.8348358E38)
            android.view.View r3 = r3.s(r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            r2.f32965v0 = r3
            boolean r0 = r2.f32967x0
            if (r0 == 0) goto L29
            r0 = 0
            r3.setVisibility(r0)
            goto L31
        L29:
            r0 = 8
            r3.setVisibility(r0)
            r3 = 0
            r2.f32965v0 = r3
        L31:
            android.widget.SeekBar r3 = r2.f32964u0
            if (r3 != 0) goto L36
            return
        L36:
            androidx.preference.SeekBarPreference$a r0 = r2.f32969z0
            r3.setOnSeekBarChangeListener(r0)
            android.widget.SeekBar r3 = r2.f32964u0
            int r0 = r2.f32961r0
            int r1 = r2.f32960q0
            int r0 = r0 - r1
            r3.setMax(r0)
            int r3 = r2.f32962s0
            if (r3 == 0) goto L4f
            android.widget.SeekBar r0 = r2.f32964u0
            r0.setKeyProgressIncrement(r3)
            goto L57
        L4f:
            android.widget.SeekBar r3 = r2.f32964u0
            int r3 = r3.getKeyProgressIncrement()
            r2.f32962s0 = r3
        L57:
            android.widget.SeekBar r3 = r2.f32964u0
            int r0 = r2.f32959p0
            int r1 = r2.f32960q0
            int r0 = r0 - r1
            r3.setProgress(r0)
            int r3 = r2.f32959p0
            android.widget.TextView r0 = r2.f32965v0
            if (r0 == 0) goto L6e
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.setText(r3)
        L6e:
            android.widget.SeekBar r3 = r2.f32964u0
            boolean r2 = r2.q()
            r3.setEnabled(r2)
            return
    }

    @Override // androidx.preference.Preference
    public final java.lang.Object y(android.content.res.TypedArray r1, int r2) {
            r0 = this;
            r0 = 0
            int r0 = r1.getInt(r2, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // androidx.preference.Preference
    public final void z(android.os.Parcelable r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<androidx.preference.SeekBarPreference$c> r1 = androidx.preference.SeekBarPreference.c.class
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10
            super.z(r3)
            return
        L10:
            androidx.preference.SeekBarPreference$c r3 = (androidx.preference.SeekBarPreference.c) r3
            android.os.Parcelable r0 = r3.getSuperState()
            super.z(r0)
            int r0 = r3.f32972a
            r2.f32959p0 = r0
            int r0 = r3.f32973b
            r2.f32960q0 = r0
            int r3 = r3.f32974c
            r2.f32961r0 = r3
            r2.r()
            return
    }
}
