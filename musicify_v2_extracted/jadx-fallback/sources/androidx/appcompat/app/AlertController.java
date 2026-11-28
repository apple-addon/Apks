package androidx.appcompat.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final int f29278A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f29279B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f29280C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f29281D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f29282E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final androidx.appcompat.app.AlertController.c f29283F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final androidx.appcompat.app.AlertController.a f29284G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f29285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.app.d f29286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.Window f29287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.CharSequence f29288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.CharSequence f29289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.appcompat.app.AlertController.RecycleListView f29290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.view.View f29291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.widget.Button f29293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.CharSequence f29294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.os.Message f29295k;
    public android.widget.Button l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.CharSequence f29296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public android.os.Message f29297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public android.widget.Button f29298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.lang.CharSequence f29299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public android.os.Message f29300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.core.widget.NestedScrollView f29301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public android.graphics.drawable.Drawable f29302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public android.widget.ImageView f29303t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public android.widget.TextView f29304u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public android.widget.TextView f29305v;
    public android.view.View w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.widget.ListAdapter f29306x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f29307y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f29308z;

    /* JADX INFO: compiled from: MusicApp */
    public static class RecycleListView extends android.widget.ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29310b;

        public RecycleListView(android.content.Context r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        public RecycleListView(android.content.Context r2, android.util.AttributeSet r3) {
                r1 = this;
                r1.<init>(r2, r3)
                int[] r0 = p191j.a.f59963u
                android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
                r3 = 0
                r0 = -1
                int r3 = r2.getDimensionPixelOffset(r3, r0)
                r1.f29310b = r3
                r3 = 1
                int r2 = r2.getDimensionPixelOffset(r3, r0)
                r1.f29309a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.appcompat.app.AlertController f29311a;

        public a(androidx.appcompat.app.AlertController r1) {
                r0 = this;
                r0.<init>()
                r0.f29311a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r2) {
                r1 = this;
                androidx.appcompat.app.AlertController r1 = r1.f29311a
                android.widget.Button r0 = r1.f29293i
                if (r2 != r0) goto Lf
                android.os.Message r0 = r1.f29295k
                if (r0 == 0) goto Lf
                android.os.Message r2 = android.os.Message.obtain(r0)
                goto L2a
            Lf:
                android.widget.Button r0 = r1.l
                if (r2 != r0) goto L1c
                android.os.Message r0 = r1.f29297n
                if (r0 == 0) goto L1c
                android.os.Message r2 = android.os.Message.obtain(r0)
                goto L2a
            L1c:
                android.widget.Button r0 = r1.f29298o
                if (r2 != r0) goto L29
                android.os.Message r2 = r1.f29300q
                if (r2 == 0) goto L29
                android.os.Message r2 = android.os.Message.obtain(r2)
                goto L2a
            L29:
                r2 = 0
            L2a:
                if (r2 == 0) goto L2f
                r2.sendToTarget()
            L2f:
                androidx.appcompat.app.AlertController$c r2 = r1.f29283F
                androidx.appcompat.app.d r1 = r1.f29286b
                r0 = 1
                android.os.Message r1 = r2.obtainMessage(r0, r1)
                r1.sendToTarget()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.ContextThemeWrapper f29312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.LayoutInflater f29313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.graphics.drawable.Drawable f29314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.CharSequence f29315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public android.view.View f29316e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.CharSequence f29317f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.CharSequence f29318g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f29319h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.CharSequence f29320i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f29321j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public androidx.appcompat.view.menu.g f29322k;
        public java.lang.CharSequence[] l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public java.lang.Object f29323m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public android.content.DialogInterface.OnClickListener f29324n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public android.view.View f29325o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean[] f29326p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f29327q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f29328r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f29329s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public W4.d.a f29330t;

        public b(android.view.ContextThemeWrapper r2) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f29329s = r0
                r1.f29312a = r2
                java.lang.String r0 = "layout_inflater"
                java.lang.Object r2 = r2.getSystemService(r0)
                android.view.LayoutInflater r2 = (android.view.LayoutInflater) r2
                r1.f29313b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.ref.WeakReference<android.content.DialogInterface> f29331a;

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r3) {
                r2 = this;
                int r0 = r3.what
                r1 = -3
                if (r0 == r1) goto L17
                r1 = -2
                if (r0 == r1) goto L17
                r1 = -1
                if (r0 == r1) goto L17
                r2 = 1
                if (r0 == r2) goto Lf
                return
            Lf:
                java.lang.Object r2 = r3.obj
                android.content.DialogInterface r2 = (android.content.DialogInterface) r2
                r2.dismiss()
                return
            L17:
                java.lang.Object r0 = r3.obj
                android.content.DialogInterface$OnClickListener r0 = (android.content.DialogInterface.OnClickListener) r0
                java.lang.ref.WeakReference<android.content.DialogInterface> r2 = r2.f29331a
                java.lang.Object r2 = r2.get()
                android.content.DialogInterface r2 = (android.content.DialogInterface) r2
                int r3 = r3.what
                r0.onClick(r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends android.widget.ArrayAdapter<java.lang.CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int r1) {
                r0 = this;
                long r0 = (long) r1
                return r0
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    public AlertController(android.content.Context r4, androidx.appcompat.app.d r5, android.view.Window r6) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f29292h = r0
            r1 = -1
            r3.f29307y = r1
            androidx.appcompat.app.AlertController$a r1 = new androidx.appcompat.app.AlertController$a
            r1.<init>(r3)
            r3.f29284G = r1
            r3.f29285a = r4
            r3.f29286b = r5
            r3.f29287c = r6
            androidx.appcompat.app.AlertController$c r6 = new androidx.appcompat.app.AlertController$c
            r6.<init>()
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r5)
            r6.f29331a = r1
            r3.f29283F = r6
            int[] r6 = p191j.a.f59948e
            r1 = 2130968628(0x7f040034, float:1.7545915E38)
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r2, r6, r1, r0)
            int r6 = r4.getResourceId(r0, r0)
            r3.f29308z = r6
            r6 = 2
            r4.getResourceId(r6, r0)
            r6 = 4
            int r6 = r4.getResourceId(r6, r0)
            r3.f29278A = r6
            r6 = 5
            int r6 = r4.getResourceId(r6, r0)
            r3.f29279B = r6
            r6 = 7
            int r6 = r4.getResourceId(r6, r0)
            r3.f29280C = r6
            r6 = 3
            int r6 = r4.getResourceId(r6, r0)
            r3.f29281D = r6
            r6 = 6
            r1 = 1
            boolean r6 = r4.getBoolean(r6, r1)
            r3.f29282E = r6
            r4.getDimensionPixelSize(r1, r0)
            r4.recycle()
            k.f r3 = r5.c()
            r3.n(r1)
            return
    }

    public static boolean a(android.view.View r4) {
            boolean r0 = r4.onCheckIsTextEditor()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r4 instanceof android.view.ViewGroup
            r2 = 0
            if (r0 != 0) goto Le
            return r2
        Le:
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            int r0 = r4.getChildCount()
        L14:
            if (r0 <= 0) goto L23
            int r0 = r0 + (-1)
            android.view.View r3 = r4.getChildAt(r0)
            boolean r3 = a(r3)
            if (r3 == 0) goto L14
            return r1
        L23:
            return r2
    }

    public static android.view.ViewGroup b(android.view.View r2, android.view.View r3) {
            if (r2 != 0) goto Lf
            boolean r2 = r3 instanceof android.view.ViewStub
            if (r2 == 0) goto Lc
            android.view.ViewStub r3 = (android.view.ViewStub) r3
            android.view.View r3 = r3.inflate()
        Lc:
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            return r3
        Lf:
            if (r3 == 0) goto L1e
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L1e
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r0.removeView(r3)
        L1e:
            boolean r3 = r2 instanceof android.view.ViewStub
            if (r3 == 0) goto L28
            android.view.ViewStub r2 = (android.view.ViewStub) r2
            android.view.View r2 = r2.inflate()
        L28:
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            return r2
    }

    public final void c(int r2, java.lang.CharSequence r3, android.content.DialogInterface.OnClickListener r4) {
            r1 = this;
            if (r4 == 0) goto L9
            androidx.appcompat.app.AlertController$c r0 = r1.f29283F
            android.os.Message r4 = r0.obtainMessage(r2, r4)
            goto La
        L9:
            r4 = 0
        La:
            r0 = -3
            if (r2 == r0) goto L25
            r0 = -2
            if (r2 == r0) goto L20
            r0 = -1
            if (r2 != r0) goto L18
            r1.f29294j = r3
            r1.f29295k = r4
            return
        L18:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Button does not exist"
            r1.<init>(r2)
            throw r1
        L20:
            r1.f29296m = r3
            r1.f29297n = r4
            return
        L25:
            r1.f29299p = r3
            r1.f29300q = r4
            return
    }
}
