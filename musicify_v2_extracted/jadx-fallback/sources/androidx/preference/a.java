package androidx.preference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends androidx.fragment.app.DialogFragment implements android.content.DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.preference.DialogPreference f32989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.CharSequence f32990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.CharSequence f32991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.CharSequence f32992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.CharSequence f32993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.drawable.BitmapDrawable f32995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32996h;

    /* JADX INFO: renamed from: androidx.preference.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0394a {
        public static void a(android.view.Window r1) {
                android.view.View r1 = r1.getDecorView()
                android.view.WindowInsetsController r1 = r1.getWindowInsetsController()
                int r0 = android.view.WindowInsets.Type.ime()
                r1.show(r0)
                return
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.preference.DialogPreference d1() {
            r2 = this;
            androidx.preference.DialogPreference r0 = r2.f32989a
            if (r0 != 0) goto L1c
            android.os.Bundle r0 = r2.requireArguments()
            java.lang.String r1 = "key"
            java.lang.String r0 = r0.getString(r1)
            androidx.fragment.app.o r1 = r2.getTargetFragment()
            androidx.preference.DialogPreference$a r1 = (androidx.preference.DialogPreference.a) r1
            androidx.preference.Preference r0 = r1.r0(r0)
            androidx.preference.DialogPreference r0 = (androidx.preference.DialogPreference) r0
            r2.f32989a = r0
        L1c:
            androidx.preference.DialogPreference r2 = r2.f32989a
            return r2
    }

    public void e1(android.view.View r2) {
            r1 = this;
            r0 = 16908299(0x102000b, float:2.387726E-38)
            android.view.View r2 = r2.findViewById(r0)
            if (r2 == 0) goto L28
            java.lang.CharSequence r1 = r1.f32993e
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L1d
            boolean r0 = r2 instanceof android.widget.TextView
            if (r0 == 0) goto L1b
            r0 = r2
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r1)
        L1b:
            r1 = 0
            goto L1f
        L1d:
            r1 = 8
        L1f:
            int r0 = r2.getVisibility()
            if (r0 == r1) goto L28
            r2.setVisibility(r1)
        L28:
            return
    }

    public abstract void f1(boolean r1);

    public void g1(androidx.appcompat.app.d.a r1) {
            r0 = this;
            return
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r1, int r2) {
            r0 = this;
            r0.f32996h = r2
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            androidx.fragment.app.o r0 = r5.getTargetFragment()
            boolean r1 = r0 instanceof androidx.preference.DialogPreference.a
            if (r1 == 0) goto Laf
            androidx.preference.DialogPreference$a r0 = (androidx.preference.DialogPreference.a) r0
            android.os.Bundle r1 = r5.requireArguments()
            java.lang.String r2 = "key"
            java.lang.String r1 = r1.getString(r2)
            r2 = 0
            if (r6 != 0) goto L71
            androidx.preference.Preference r6 = r0.r0(r1)
            androidx.preference.DialogPreference r6 = (androidx.preference.DialogPreference) r6
            r5.f32989a = r6
            java.lang.CharSequence r0 = r6.f32886p0
            r5.f32990b = r0
            java.lang.String r0 = r6.f32889s0
            r5.f32991c = r0
            java.lang.String r0 = r6.f32890t0
            r5.f32992d = r0
            java.lang.String r0 = r6.f32887q0
            r5.f32993e = r0
            int r0 = r6.f32891u0
            r5.f32994f = r0
            android.graphics.drawable.Drawable r6 = r6.f32888r0
            if (r6 == 0) goto L6c
            boolean r0 = r6 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L3f
            goto L6c
        L3f:
            int r0 = r6.getIntrinsicWidth()
            int r1 = r6.getIntrinsicHeight()
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r3)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r0)
            int r3 = r1.getWidth()
            int r4 = r1.getHeight()
            r6.setBounds(r2, r2, r3, r4)
            r6.draw(r1)
            android.graphics.drawable.BitmapDrawable r6 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r1 = r5.getResources()
            r6.<init>(r1, r0)
            r5.f32995g = r6
            return
        L6c:
            android.graphics.drawable.BitmapDrawable r6 = (android.graphics.drawable.BitmapDrawable) r6
            r5.f32995g = r6
            return
        L71:
            java.lang.String r0 = "PreferenceDialogFragment.title"
            java.lang.CharSequence r0 = r6.getCharSequence(r0)
            r5.f32990b = r0
            java.lang.String r0 = "PreferenceDialogFragment.positiveText"
            java.lang.CharSequence r0 = r6.getCharSequence(r0)
            r5.f32991c = r0
            java.lang.String r0 = "PreferenceDialogFragment.negativeText"
            java.lang.CharSequence r0 = r6.getCharSequence(r0)
            r5.f32992d = r0
            java.lang.String r0 = "PreferenceDialogFragment.message"
            java.lang.CharSequence r0 = r6.getCharSequence(r0)
            r5.f32993e = r0
            java.lang.String r0 = "PreferenceDialogFragment.layout"
            int r0 = r6.getInt(r0, r2)
            r5.f32994f = r0
            java.lang.String r0 = "PreferenceDialogFragment.icon"
            android.os.Parcelable r6 = r6.getParcelable(r0)
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 == 0) goto Lae
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r1 = r5.getResources()
            r0.<init>(r1, r6)
            r5.f32995g = r0
        Lae:
            return
        Laf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Target fragment must implement TargetFragment interface"
            r5.<init>(r6)
            throw r5
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r4) {
            r3 = this;
            r4 = -2
            r3.f32996h = r4
            androidx.appcompat.app.d$a r4 = new androidx.appcompat.app.d$a
            android.content.Context r0 = r3.requireContext()
            r4.<init>(r0)
            java.lang.CharSequence r0 = r3.f32990b
            androidx.appcompat.app.d$a r4 = r4.setTitle(r0)
            android.graphics.drawable.BitmapDrawable r0 = r3.f32995g
            androidx.appcompat.app.AlertController$b r1 = r4.f29340a
            r1.f29314c = r0
            java.lang.CharSequence r0 = r3.f32991c
            r4.c(r0, r3)
            java.lang.CharSequence r0 = r3.f32992d
            r4.b(r0, r3)
            r3.requireContext()
            int r0 = r3.f32994f
            r1 = 0
            if (r0 != 0) goto L2b
            goto L33
        L2b:
            android.view.LayoutInflater r2 = r3.getLayoutInflater()
            android.view.View r1 = r2.inflate(r0, r1)
        L33:
            if (r1 == 0) goto L3c
            r3.e1(r1)
            r4.setView(r1)
            goto L42
        L3c:
            java.lang.CharSequence r0 = r3.f32993e
            androidx.appcompat.app.AlertController$b r1 = r4.f29340a
            r1.f29317f = r0
        L42:
            r3.g1(r4)
            androidx.appcompat.app.d r4 = r4.create()
            boolean r3 = r3 instanceof W4.a
            if (r3 == 0) goto L54
            android.view.Window r3 = r4.getWindow()
            androidx.preference.a.C0394a.a(r3)
        L54:
            return r4
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r2) {
            r1 = this;
            super.onDismiss(r2)
            int r2 = r1.f32996h
            r0 = -1
            if (r2 != r0) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            r1.f1(r2)
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "PreferenceDialogFragment.title"
            java.lang.CharSequence r1 = r2.f32990b
            r3.putCharSequence(r0, r1)
            java.lang.String r0 = "PreferenceDialogFragment.positiveText"
            java.lang.CharSequence r1 = r2.f32991c
            r3.putCharSequence(r0, r1)
            java.lang.String r0 = "PreferenceDialogFragment.negativeText"
            java.lang.CharSequence r1 = r2.f32992d
            r3.putCharSequence(r0, r1)
            java.lang.String r0 = "PreferenceDialogFragment.message"
            java.lang.CharSequence r1 = r2.f32993e
            r3.putCharSequence(r0, r1)
            java.lang.String r0 = "PreferenceDialogFragment.layout"
            int r1 = r2.f32994f
            r3.putInt(r0, r1)
            android.graphics.drawable.BitmapDrawable r2 = r2.f32995g
            if (r2 == 0) goto L33
            java.lang.String r0 = "PreferenceDialogFragment.icon"
            android.graphics.Bitmap r2 = r2.getBitmap()
            r3.putParcelable(r0, r2)
        L33:
            return
    }
}
