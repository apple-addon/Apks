package p330q;

/* JADX INFO: renamed from: q.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5744x extends android.widget.Spinner {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @android.annotation.SuppressLint({"ResourceType"})
    public static final int[] f68880j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p330q.C5725d f68881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f68882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p330q.C5743w f68883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.widget.SpinnerAdapter f68884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f68885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p330q.C5744x.g f68886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.graphics.Rect f68888h;

    /* JADX INFO: renamed from: q.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p330q.C5744x f68889a;

        public a(p330q.C5744x r1) {
                r0 = this;
                r0.<init>()
                r0.f68889a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r4 = this;
                q.x r0 = r4.f68889a
                q.x$g r1 = r0.getInternalPopup()
                boolean r1 = r1.b()
                if (r1 != 0) goto L19
                int r1 = r0.getTextDirection()
                int r2 = r0.getTextAlignment()
                q.x$g r3 = r0.f68886f
                r3.k(r1, r2)
            L19:
                android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                if (r0 == 0) goto L22
                r0.removeOnGlobalLayoutListener(r4)
            L22:
                return
        }
    }

    /* JADX INFO: renamed from: q.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static void a(android.widget.ThemedSpinnerAdapter r1, android.content.res.Resources.Theme r2) {
                android.content.res.Resources$Theme r0 = r1.getDropDownViewTheme()
                boolean r0 = java.util.Objects.equals(r0, r2)
                if (r0 != 0) goto Ld
                r1.setDropDownViewTheme(r2)
            Ld:
                return
        }
    }

    /* JADX INFO: renamed from: q.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements p330q.C5744x.g, android.content.DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.app.d f68890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p330q.C5744x.d f68891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.CharSequence f68892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p330q.C5744x f68893d;

        public c(p330q.C5744x r1) {
                r0 = this;
                r0.<init>()
                r0.f68893d = r1
                return
        }

        @Override // p330q.C5744x.g
        public final boolean b() {
                r0 = this;
                androidx.appcompat.app.d r0 = r0.f68890a
                if (r0 == 0) goto L9
                boolean r0 = r0.isShowing()
                return r0
            L9:
                r0 = 0
                return r0
        }

        @Override // p330q.C5744x.g
        public final int c() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p330q.C5744x.g
        public final void dismiss() {
                r1 = this;
                androidx.appcompat.app.d r0 = r1.f68890a
                if (r0 == 0) goto La
                r0.dismiss()
                r0 = 0
                r1.f68890a = r0
            La:
                return
        }

        @Override // p330q.C5744x.g
        public final void e(int r1) {
                r0 = this;
                return
        }

        @Override // p330q.C5744x.g
        public final java.lang.CharSequence f() {
                r0 = this;
                java.lang.CharSequence r0 = r0.f68892c
                return r0
        }

        @Override // p330q.C5744x.g
        public final android.graphics.drawable.Drawable g() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p330q.C5744x.g
        public final void h(java.lang.CharSequence r1) {
                r0 = this;
                r0.f68892c = r1
                return
        }

        @Override // p330q.C5744x.g
        public final void i(int r1) {
                r0 = this;
                return
        }

        @Override // p330q.C5744x.g
        public final void j(int r1) {
                r0 = this;
                return
        }

        @Override // p330q.C5744x.g
        public final void k(int r5, int r6) {
                r4 = this;
                q.x$d r0 = r4.f68891b
                if (r0 != 0) goto L5
                return
            L5:
                androidx.appcompat.app.d$a r0 = new androidx.appcompat.app.d$a
                q.x r1 = r4.f68893d
                android.content.Context r2 = r1.getPopupContext()
                r0.<init>(r2)
                java.lang.CharSequence r2 = r4.f68892c
                if (r2 == 0) goto L17
                r0.setTitle(r2)
            L17:
                q.x$d r2 = r4.f68891b
                int r1 = r1.getSelectedItemPosition()
                androidx.appcompat.app.AlertController$b r3 = r0.f29340a
                r3.f29323m = r2
                r3.f29324n = r4
                r3.f29329s = r1
                r1 = 1
                r3.f29328r = r1
                androidx.appcompat.app.d r0 = r0.create()
                r4.f68890a = r0
                androidx.appcompat.app.AlertController r0 = r0.f29339f
                androidx.appcompat.app.AlertController$RecycleListView r0 = r0.f29290f
                r0.setTextDirection(r5)
                r0.setTextAlignment(r6)
                androidx.appcompat.app.d r4 = r4.f68890a
                r4.show()
                return
        }

        @Override // p330q.C5744x.g
        public final int l() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p330q.C5744x.g
        public final void n(android.widget.ListAdapter r1) {
                r0 = this;
                q.x$d r1 = (p330q.C5744x.d) r1
                r0.f68891b = r1
                return
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(android.content.DialogInterface r4, int r5) {
                r3 = this;
                q.x r4 = r3.f68893d
                r4.setSelection(r5)
                android.widget.AdapterView$OnItemClickListener r0 = r4.getOnItemClickListener()
                if (r0 == 0) goto L15
                q.x$d r0 = r3.f68891b
                long r0 = r0.getItemId(r5)
                r2 = 0
                r4.performItemClick(r2, r5, r0)
            L15:
                r3.dismiss()
                return
        }

        @Override // p330q.C5744x.g
        public final void p(android.graphics.drawable.Drawable r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: renamed from: q.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements android.widget.ListAdapter, android.widget.SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.widget.SpinnerAdapter f68894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.widget.ListAdapter f68895b;

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
                r0 = this;
                android.widget.ListAdapter r0 = r0.f68895b
                if (r0 == 0) goto L9
                boolean r0 = r0.areAllItemsEnabled()
                return r0
            L9:
                r0 = 1
                return r0
        }

        @Override // android.widget.Adapter
        public final int getCount() {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.getCount()
                return r0
        }

        @Override // android.widget.SpinnerAdapter
        public final android.view.View getDropDownView(int r1, android.view.View r2, android.view.ViewGroup r3) {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                android.view.View r0 = r0.getDropDownView(r1, r2, r3)
                return r0
        }

        @Override // android.widget.Adapter
        public final java.lang.Object getItem(int r1) {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                java.lang.Object r0 = r0.getItem(r1)
                return r0
        }

        @Override // android.widget.Adapter
        public final long getItemId(int r1) {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 != 0) goto L7
                r0 = -1
                return r0
            L7:
                long r0 = r0.getItemId(r1)
                return r0
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.widget.Adapter
        public final android.view.View getView(int r1, android.view.View r2, android.view.ViewGroup r3) {
                r0 = this;
                android.view.View r0 = r0.getDropDownView(r1, r2, r3)
                return r0
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 == 0) goto Lc
                boolean r0 = r0.hasStableIds()
                if (r0 == 0) goto Lc
                r0 = 1
                return r0
            Lc:
                r0 = 0
                return r0
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
                r0 = this;
                int r0 = r0.getCount()
                if (r0 != 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int r1) {
                r0 = this;
                android.widget.ListAdapter r0 = r0.f68895b
                if (r0 == 0) goto L9
                boolean r0 = r0.isEnabled(r1)
                return r0
            L9:
                r0 = 1
                return r0
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(android.database.DataSetObserver r1) {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 == 0) goto L7
                r0.registerDataSetObserver(r1)
            L7:
                return
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(android.database.DataSetObserver r1) {
                r0 = this;
                android.widget.SpinnerAdapter r0 = r0.f68894a
                if (r0 == 0) goto L7
                r0.unregisterDataSetObserver(r1)
            L7:
                return
        }
    }

    /* JADX INFO: renamed from: q.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends p330q.K implements p330q.C5744x.g {

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public java.lang.CharSequence f68896c0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public p330q.C5744x.d f68897d0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public final android.graphics.Rect f68898e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f68899f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public final /* synthetic */ p330q.C5744x f68900g0;

        /* JADX INFO: renamed from: q.x$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.widget.AdapterView.OnItemClickListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p330q.C5744x.e f68901a;

            public a(p330q.C5744x.e r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f68901a = r1
                    return
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(android.widget.AdapterView<?> r1, android.view.View r2, int r3, long r4) {
                    r0 = this;
                    q.x$e r0 = r0.f68901a
                    q.x r1 = r0.f68900g0
                    r1.setSelection(r3)
                    q.x r1 = r0.f68900g0
                    android.widget.AdapterView$OnItemClickListener r4 = r1.getOnItemClickListener()
                    if (r4 == 0) goto L18
                    q.x$d r4 = r0.f68897d0
                    long r4 = r4.getItemId(r3)
                    r1.performItemClick(r2, r3, r4)
                L18:
                    r0.dismiss()
                    return
            }
        }

        /* JADX INFO: renamed from: q.x$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p330q.C5744x.e f68902a;

            public b(p330q.C5744x.e r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f68902a = r1
                    return
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                    r2 = this;
                    q.x$e r2 = r2.f68902a
                    q.x r0 = r2.f68900g0
                    r2.getClass()
                    boolean r1 = r0.isAttachedToWindow()
                    if (r1 == 0) goto L1c
                    android.graphics.Rect r1 = r2.f68898e0
                    boolean r0 = r0.getGlobalVisibleRect(r1)
                    if (r0 == 0) goto L1c
                    r2.s()
                    r2.a()
                    return
                L1c:
                    r2.dismiss()
                    return
            }
        }

        /* JADX INFO: renamed from: q.x$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public class c implements android.widget.PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p330q.C5744x.e.b f68903a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p330q.C5744x.e f68904b;

            public c(p330q.C5744x.e r1, p330q.C5744x.e.b r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f68904b = r1
                    r0.f68903a = r2
                    return
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                    r1 = this;
                    q.x$e r0 = r1.f68904b
                    q.x r0 = r0.f68900g0
                    android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                    if (r0 == 0) goto Lf
                    q.x$e$b r1 = r1.f68903a
                    r0.removeGlobalOnLayoutListener(r1)
                Lf:
                    return
            }
        }

        public e(p330q.C5744x r1, android.content.Context r2, android.util.AttributeSet r3, int r4) {
                r0 = this;
                r0.f68900g0 = r1
                r0.<init>(r2, r3, r4)
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r0.f68898e0 = r2
                r0.f68705L = r1
                r1 = 1
                r0.f68716a0 = r1
                q.q r2 = r0.f68718b0
                r2.setFocusable(r1)
                q.x$e$a r1 = new q.x$e$a
                r1.<init>(r0)
                r0.f68706M = r1
                return
        }

        @Override // p330q.C5744x.g
        public final java.lang.CharSequence f() {
                r0 = this;
                java.lang.CharSequence r0 = r0.f68896c0
                return r0
        }

        @Override // p330q.C5744x.g
        public final void h(java.lang.CharSequence r1) {
                r0 = this;
                r0.f68896c0 = r1
                return
        }

        @Override // p330q.C5744x.g
        public final void j(int r1) {
                r0 = this;
                r0.f68899f0 = r1
                return
        }

        @Override // p330q.C5744x.g
        public final void k(int r5, int r6) {
                r4 = this;
                q.q r0 = r4.f68718b0
                boolean r1 = r0.isShowing()
                r4.s()
                r2 = 2
                q.q r3 = r4.f68718b0
                r3.setInputMethodMode(r2)
                r4.a()
                q.G r2 = r4.f68719c
                r3 = 1
                r2.setChoiceMode(r3)
                r2.setTextDirection(r5)
                r2.setTextAlignment(r6)
                q.x r5 = r4.f68900g0
                int r6 = r5.getSelectedItemPosition()
                q.G r2 = r4.f68719c
                boolean r0 = r0.isShowing()
                if (r0 == 0) goto L3e
                if (r2 == 0) goto L3e
                r0 = 0
                r2.setListSelectionHidden(r0)
                r2.setSelection(r6)
                int r0 = r2.getChoiceMode()
                if (r0 == 0) goto L3e
                r2.setItemChecked(r6, r3)
            L3e:
                if (r1 == 0) goto L41
                goto L59
            L41:
                android.view.ViewTreeObserver r5 = r5.getViewTreeObserver()
                if (r5 == 0) goto L59
                q.x$e$b r6 = new q.x$e$b
                r6.<init>(r4)
                r5.addOnGlobalLayoutListener(r6)
                q.x$e$c r5 = new q.x$e$c
                r5.<init>(r4, r6)
                q.q r4 = r4.f68718b0
                r4.setOnDismissListener(r5)
            L59:
                return
        }

        @Override // p330q.K, p330q.C5744x.g
        public final void n(android.widget.ListAdapter r1) {
                r0 = this;
                super.n(r1)
                q.x$d r1 = (p330q.C5744x.d) r1
                r0.f68897d0 = r1
                return
        }

        public final void s() {
                r10 = this;
                q.q r0 = r10.f68718b0
                android.graphics.drawable.Drawable r1 = r0.getBackground()
                q.x r2 = r10.f68900g0
                r3 = 1
                android.graphics.Rect r4 = r2.f68888h
                if (r1 == 0) goto L1d
                r1.getPadding(r4)
                int r1 = r2.getLayoutDirection()
                if (r1 != r3) goto L19
                int r1 = r4.right
                goto L22
            L19:
                int r1 = r4.left
                int r1 = -r1
                goto L22
            L1d:
                r1 = 0
                r4.right = r1
                r4.left = r1
            L22:
                int r5 = r2.getPaddingLeft()
                int r6 = r2.getPaddingRight()
                int r7 = r2.getWidth()
                int r8 = r2.f68887g
                r9 = -2
                if (r8 != r9) goto L5f
                q.x$d r8 = r10.f68897d0
                android.graphics.drawable.Drawable r0 = r0.getBackground()
                int r0 = r2.a(r8, r0)
                android.content.Context r8 = r2.getContext()
                android.content.res.Resources r8 = r8.getResources()
                android.util.DisplayMetrics r8 = r8.getDisplayMetrics()
                int r8 = r8.widthPixels
                int r9 = r4.left
                int r8 = r8 - r9
                int r4 = r4.right
                int r8 = r8 - r4
                if (r0 <= r8) goto L54
                r0 = r8
            L54:
                int r4 = r7 - r5
                int r4 = r4 - r6
                int r0 = java.lang.Math.max(r0, r4)
                r10.r(r0)
                goto L6c
            L5f:
                r0 = -1
                if (r8 != r0) goto L69
                int r0 = r7 - r5
                int r0 = r0 - r6
                r10.r(r0)
                goto L6c
            L69:
                r10.r(r8)
            L6c:
                int r0 = r2.getLayoutDirection()
                if (r0 != r3) goto L7b
                int r7 = r7 - r6
                int r0 = r10.f68721e
                int r7 = r7 - r0
                int r0 = r10.f68899f0
                int r7 = r7 - r0
                int r7 = r7 + r1
                goto L80
            L7b:
                int r0 = r10.f68899f0
                int r5 = r5 + r0
                int r7 = r5 + r1
            L80:
                r10.f68722f = r7
                return
        }
    }

    /* JADX INFO: renamed from: q.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends android.view.View.BaseSavedState {
        public static final android.os.Parcelable.Creator<p330q.C5744x.f> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f68905a;

        /* JADX INFO: renamed from: q.x$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<p330q.C5744x.f> {
            @Override // android.os.Parcelable.Creator
            public final p330q.C5744x.f createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    q.x$f r0 = new q.x$f
                    r0.<init>(r1)
                    byte r1 = r1.readByte()
                    if (r1 == 0) goto Ld
                    r1 = 1
                    goto Le
                Ld:
                    r1 = 0
                Le:
                    r0.f68905a = r1
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final p330q.C5744x.f[] newArray(int r1) {
                    r0 = this;
                    q.x$f[] r0 = new p330q.C5744x.f[r1]
                    return r0
            }
        }

        static {
                q.x$f$a r0 = new q.x$f$a
                r0.<init>()
                p330q.C5744x.f.CREATOR = r0
                return
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                boolean r0 = r0.f68905a
                byte r0 = (byte) r0
                r1.writeByte(r0)
                return
        }
    }

    /* JADX INFO: renamed from: q.x$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        boolean b();

        int c();

        void dismiss();

        void e(int r1);

        java.lang.CharSequence f();

        android.graphics.drawable.Drawable g();

        void h(java.lang.CharSequence r1);

        void i(int r1);

        void j(int r1);

        void k(int r1, int r2);

        int l();

        void n(android.widget.ListAdapter r1);

        void p(android.graphics.drawable.Drawable r1);
    }

    static {
            r0 = 16843505(0x10102f1, float:2.3695668E-38)
            int[] r0 = new int[]{r0}
            p330q.C5744x.f68880j = r0
            return
    }

    public C5744x(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public C5744x(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 2130969874(0x7f040512, float:1.7548442E38)
            r1.<init>(r2, r3, r0)
            return
    }

    public C5744x(android.content.Context r12, android.util.AttributeSet r13, int r14) {
            r11 = this;
            r11.<init>(r12, r13, r14)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r11.f68888h = r0
            android.content.Context r0 = r11.getContext()
            p330q.S.a(r11, r0)
            int[] r0 = p191j.a.w
            q.X r1 = p330q.X.f(r12, r13, r0, r14)
            q.d r2 = new q.d
            r2.<init>(r11)
            r11.f68881a = r2
            r2 = 4
            android.content.res.TypedArray r3 = r1.f68786b
            r4 = 0
            int r2 = r3.getResourceId(r2, r4)
            if (r2 == 0) goto L30
            o.d r5 = new o.d
            r5.<init>(r12, r2)
            r11.f68882b = r5
            goto L32
        L30:
            r11.f68882b = r12
        L32:
            r2 = -1
            r5 = 0
            int[] r6 = p330q.C5744x.f68880j     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            android.content.res.TypedArray r6 = r12.obtainStyledAttributes(r13, r6, r14, r4)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L4e
            boolean r7 = r6.hasValue(r4)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L56
            if (r7 == 0) goto L48
            int r2 = r6.getInt(r4, r4)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L56
            goto L48
        L45:
            r11 = move-exception
            r5 = r6
            goto L50
        L48:
            r6.recycle()
            goto L59
        L4c:
            r11 = move-exception
            goto L50
        L4e:
            r6 = r5
            goto L56
        L50:
            if (r5 == 0) goto L55
            r5.recycle()
        L55:
            throw r11
        L56:
            if (r6 == 0) goto L59
            goto L48
        L59:
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L91
            if (r2 == r7) goto L60
            goto L9e
        L60:
            q.x$e r2 = new q.x$e
            android.content.Context r8 = r11.f68882b
            r2.<init>(r11, r8, r13, r14)
            android.content.Context r8 = r11.f68882b
            q.X r0 = p330q.X.f(r8, r13, r0, r14)
            android.content.res.TypedArray r8 = r0.f68786b
            r9 = 3
            r10 = -2
            int r8 = r8.getLayoutDimension(r9, r10)
            r11.f68887g = r8
            android.graphics.drawable.Drawable r8 = r0.b(r7)
            r2.p(r8)
            java.lang.String r6 = r3.getString(r6)
            r2.f68896c0 = r6
            r0.g()
            r11.f68886f = r2
            q.w r0 = new q.w
            r0.<init>(r11, r11, r2)
            r11.f68883c = r0
            goto L9e
        L91:
            q.x$c r0 = new q.x$c
            r0.<init>(r11)
            r11.f68886f = r0
            java.lang.String r2 = r3.getString(r6)
            r0.f68892c = r2
        L9e:
            java.lang.CharSequence[] r0 = r3.getTextArray(r4)
            if (r0 == 0) goto Lb5
            android.widget.ArrayAdapter r2 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r2.<init>(r12, r3, r0)
            r12 = 2131560292(0x7f0d0764, float:1.8745952E38)
            r2.setDropDownViewResource(r12)
            r11.setAdapter(r2)
        Lb5:
            r1.g()
            r11.f68885e = r7
            android.widget.SpinnerAdapter r12 = r11.f68884d
            if (r12 == 0) goto Lc3
            r11.setAdapter(r12)
            r11.f68884d = r5
        Lc3:
            q.d r11 = r11.f68881a
            r11.d(r13, r14)
            return
    }

    public final int a(android.widget.SpinnerAdapter r11, android.graphics.drawable.Drawable r12) {
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            int r1 = r10.getMeasuredWidth()
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r2 = r10.getMeasuredHeight()
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            int r3 = r10.getSelectedItemPosition()
            int r3 = java.lang.Math.max(r0, r3)
            int r4 = r11.getCount()
            int r5 = r3 + 15
            int r4 = java.lang.Math.min(r4, r5)
            int r5 = r4 - r3
            int r5 = 15 - r5
            int r3 = r3 - r5
            int r3 = java.lang.Math.max(r0, r3)
            r5 = 0
            r6 = r3
            r7 = r5
            r3 = r0
        L33:
            if (r6 >= r4) goto L5e
            int r8 = r11.getItemViewType(r6)
            if (r8 == r0) goto L3d
            r7 = r5
            r0 = r8
        L3d:
            android.view.View r7 = r11.getView(r6, r7, r10)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            if (r8 != 0) goto L50
            android.view.ViewGroup$LayoutParams r8 = new android.view.ViewGroup$LayoutParams
            r9 = -2
            r8.<init>(r9, r9)
            r7.setLayoutParams(r8)
        L50:
            r7.measure(r1, r2)
            int r8 = r7.getMeasuredWidth()
            int r3 = java.lang.Math.max(r3, r8)
            int r6 = r6 + 1
            goto L33
        L5e:
            if (r12 == 0) goto L6c
            android.graphics.Rect r10 = r10.f68888h
            r12.getPadding(r10)
            int r11 = r10.left
            int r10 = r10.right
            int r11 = r11 + r10
            int r11 = r11 + r3
            return r11
        L6c:
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
            r0 = this;
            super.drawableStateChanged()
            q.d r0 = r0.f68881a
            if (r0 == 0) goto La
            r0.a()
        La:
            return
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L9
            int r1 = r0.c()
            return r1
        L9:
            int r1 = super.getDropDownHorizontalOffset()
            return r1
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L9
            int r1 = r0.l()
            return r1
        L9:
            int r1 = super.getDropDownVerticalOffset()
            return r1
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L7
            int r1 = r1.f68887g
            return r1
        L7:
            int r1 = super.getDropDownWidth()
            return r1
    }

    public final p330q.C5744x.g getInternalPopup() {
            r0 = this;
            q.x$g r0 = r0.f68886f
            return r0
    }

    @Override // android.widget.Spinner
    public android.graphics.drawable.Drawable getPopupBackground() {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L9
            android.graphics.drawable.Drawable r1 = r0.g()
            return r1
        L9:
            android.graphics.drawable.Drawable r1 = super.getPopupBackground()
            return r1
    }

    @Override // android.widget.Spinner
    public android.content.Context getPopupContext() {
            r0 = this;
            android.content.Context r0 = r0.f68882b
            return r0
    }

    @Override // android.widget.Spinner
    public java.lang.CharSequence getPrompt() {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L9
            java.lang.CharSequence r1 = r0.f()
            return r1
        L9:
            java.lang.CharSequence r1 = super.getPrompt()
            return r1
    }

    public android.content.res.ColorStateList getSupportBackgroundTintList() {
            r0 = this;
            q.d r0 = r0.f68881a
            if (r0 == 0) goto L9
            android.content.res.ColorStateList r0 = r0.b()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public android.graphics.PorterDuff.Mode getSupportBackgroundTintMode() {
            r0 = this;
            q.d r0 = r0.f68881a
            if (r0 == 0) goto L9
            android.graphics.PorterDuff$Mode r0 = r0.c()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            q.x$g r1 = r1.f68886f
            if (r1 == 0) goto L10
            boolean r0 = r1.b()
            if (r0 == 0) goto L10
            r1.dismiss()
        L10:
            return
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int r3, int r4) {
            r2 = this;
            super.onMeasure(r3, r4)
            q.x$g r4 = r2.f68886f
            if (r4 == 0) goto L32
            int r4 = android.view.View.MeasureSpec.getMode(r3)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r4 != r0) goto L32
            int r4 = r2.getMeasuredWidth()
            android.widget.SpinnerAdapter r0 = r2.getAdapter()
            android.graphics.drawable.Drawable r1 = r2.getBackground()
            int r0 = r2.a(r0, r1)
            int r4 = java.lang.Math.max(r4, r0)
            int r3 = android.view.View.MeasureSpec.getSize(r3)
            int r3 = java.lang.Math.min(r4, r3)
            int r4 = r2.getMeasuredHeight()
            r2.setMeasuredDimension(r3, r4)
        L32:
            return
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(android.os.Parcelable r2) {
            r1 = this;
            q.x$f r2 = (p330q.C5744x.f) r2
            android.os.Parcelable r0 = r2.getSuperState()
            super.onRestoreInstanceState(r0)
            boolean r2 = r2.f68905a
            if (r2 == 0) goto L1b
            android.view.ViewTreeObserver r2 = r1.getViewTreeObserver()
            if (r2 == 0) goto L1b
            q.x$a r0 = new q.x$a
            r0.<init>(r1)
            r2.addOnGlobalLayoutListener(r0)
        L1b:
            return
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final android.os.Parcelable onSaveInstanceState() {
            r2 = this;
            q.x$f r0 = new q.x$f
            android.os.Parcelable r1 = super.onSaveInstanceState()
            r0.<init>(r1)
            q.x$g r2 = r2.f68886f
            if (r2 == 0) goto L15
            boolean r2 = r2.b()
            if (r2 == 0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            r0.f68905a = r2
            return r0
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(android.view.MotionEvent r2) {
            r1 = this;
            q.w r0 = r1.f68883c
            if (r0 == 0) goto Lc
            boolean r0 = r0.onTouch(r1, r2)
            if (r0 == 0) goto Lc
            r1 = 1
            return r1
        Lc:
            boolean r1 = super.onTouchEvent(r2)
            return r1
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
            r2 = this;
            q.x$g r0 = r2.f68886f
            if (r0 == 0) goto L19
            boolean r0 = r0.b()
            if (r0 != 0) goto L17
            int r0 = r2.getTextDirection()
            int r1 = r2.getTextAlignment()
            q.x$g r2 = r2.f68886f
            r2.k(r0, r1)
        L17:
            r2 = 1
            return r2
        L19:
            boolean r2 = super.performClick()
            return r2
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(android.widget.Adapter r1) {
            r0 = this;
            android.widget.SpinnerAdapter r1 = (android.widget.SpinnerAdapter) r1
            r0.setAdapter(r1)
            return
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner
    public void setAdapter(android.widget.SpinnerAdapter r4) {
            r3 = this;
            boolean r0 = r3.f68885e
            if (r0 != 0) goto L7
            r3.f68884d = r4
            return
        L7:
            super.setAdapter(r4)
            q.x$g r0 = r3.f68886f
            if (r0 == 0) goto L48
            android.content.Context r1 = r3.f68882b
            if (r1 != 0) goto L16
            android.content.Context r1 = r3.getContext()
        L16:
            q.x$d r3 = new q.x$d
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r3.<init>()
            r3.f68894a = r4
            boolean r2 = r4 instanceof android.widget.ListAdapter
            if (r2 == 0) goto L2a
            r2 = r4
            android.widget.ListAdapter r2 = (android.widget.ListAdapter) r2
            r3.f68895b = r2
        L2a:
            if (r1 == 0) goto L45
            boolean r2 = r4 instanceof android.widget.ThemedSpinnerAdapter
            if (r2 == 0) goto L36
            android.widget.ThemedSpinnerAdapter r4 = (android.widget.ThemedSpinnerAdapter) r4
            p330q.C5744x.b.a(r4, r1)
            goto L45
        L36:
            boolean r1 = r4 instanceof p330q.T
            if (r1 == 0) goto L45
            q.T r4 = (p330q.T) r4
            android.content.res.Resources$Theme r1 = r4.getDropDownViewTheme()
            if (r1 != 0) goto L45
            r4.a()
        L45:
            r0.n(r3)
        L48:
            return
    }

    @Override // android.view.View
    public void setBackgroundDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            super.setBackgroundDrawable(r1)
            q.d r0 = r0.f68881a
            if (r0 == 0) goto La
            r0.e()
        La:
            return
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
            r0 = this;
            super.setBackgroundResource(r1)
            q.d r0 = r0.f68881a
            if (r0 == 0) goto La
            r0.f(r1)
        La:
            return
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int r2) {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto Lb
            r0.j(r2)
            r0.e(r2)
            return
        Lb:
            super.setDropDownHorizontalOffset(r2)
            return
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int r2) {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L8
            r0.i(r2)
            return
        L8:
            super.setDropDownVerticalOffset(r2)
            return
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int r2) {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L7
            r1.f68887g = r2
            return
        L7:
            super.setDropDownWidth(r2)
            return
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L8
            r0.p(r2)
            return
        L8:
            super.setPopupBackgroundDrawable(r2)
            return
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getPopupContext()
            android.graphics.drawable.Drawable r2 = Bj.a.f(r0, r2)
            r1.setPopupBackgroundDrawable(r2)
            return
    }

    @Override // android.widget.Spinner
    public void setPrompt(java.lang.CharSequence r2) {
            r1 = this;
            q.x$g r0 = r1.f68886f
            if (r0 == 0) goto L8
            r0.h(r2)
            return
        L8:
            super.setPrompt(r2)
            return
    }

    public void setSupportBackgroundTintList(android.content.res.ColorStateList r1) {
            r0 = this;
            q.d r0 = r0.f68881a
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    public void setSupportBackgroundTintMode(android.graphics.PorterDuff.Mode r1) {
            r0 = this;
            q.d r0 = r0.f68881a
            if (r0 == 0) goto L7
            r0.i(r1)
        L7:
            return
    }
}
