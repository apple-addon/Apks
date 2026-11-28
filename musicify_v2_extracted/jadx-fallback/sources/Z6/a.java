package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends T4.Y<T, Z6.a.b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.view.LayoutInflater f28190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.common.C3568x f28191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.common.R0 f28192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p338q8.InterfaceC6171w0 f28193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final N8.d f28195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f28196k;
    public p239l7.b l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.lang.String f28197m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Z6.a.ViewOnAttachStateChangeListenerC0316a f28198n;

    /* JADX INFO: renamed from: Z6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnAttachStateChangeListenerC0316a implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z6.a f28199a;

        public ViewOnAttachStateChangeListenerC0316a(Z6.a r1) {
                r0 = this;
                r0.<init>()
                r0.f28199a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                Z6.a r1 = r1.f28199a
                N8.d r1 = r1.f28195j
                if (r1 == 0) goto Lf
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto Lf
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r1.a(r2)
            Lf:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                Z6.a r1 = r1.f28199a
                N8.d r1 = r1.f28195j
                if (r1 == 0) goto Lf
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto Lf
                androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
                r1.m(r2)
            Lf:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public androidx.databinding.ViewDataBinding f28200u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public java.util.ArrayList f28201v;
        public java.lang.String w;

        @Override // androidx.recyclerview.widget.RecyclerView.D
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = super.toString()
                r0.append(r1)
                java.lang.String r1 = " context = "
                r0.append(r1)
                java.lang.String r2 = r2.w
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public a(android.content.Context r1, com.apple.android.music.common.C3568x r2, androidx.recyclerview.widget.m.e<T> r3) {
            r0 = this;
            r0.<init>(r3)
            java.lang.String r3 = "Unknown!"
            r0.f28197m = r3
            Z6.a$a r3 = new Z6.a$a
            r3.<init>(r0)
            r0.f28198n = r3
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r1)
            r0.f28190e = r3
            r0.f28191f = r2
            q8.W2 r2 = new q8.W2
            r2.<init>()
            r0.f28193h = r2
            if (r1 == 0) goto L4f
            boolean r2 = r1 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r2 == 0) goto L33
            r2 = r1
            com.apple.android.music.common.activity.TopNavigationActivity r2 = (com.apple.android.music.common.activity.TopNavigationActivity) r2
            com.apple.android.music.common.BaseActivityFragment r2 = r2.Y0()
            if (r2 == 0) goto L40
            N8.d r2 = r2.getMetricImpressionLogger()
            r0.f28195j = r2
            goto L40
        L33:
            boolean r2 = r1 instanceof N8.q
            if (r2 == 0) goto L40
            r2 = r1
            N8.q r2 = (N8.q) r2
            N8.d r2 = r2.getMetricImpressionLogger()
            r0.f28195j = r2
        L40:
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.f28197m = r1
            androidx.recyclerview.widget.RecyclerView$t r0 = new androidx.recyclerview.widget.RecyclerView$t
            r0.<init>()
        L4f:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void k(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            N8.d r0 = r1.f28195j
            if (r0 == 0) goto Lc
            r0.a(r2)
            Z6.a$a r1 = r1.f28198n
            r2.addOnAttachStateChangeListener(r1)
        Lc:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r4, int r5) {
            r3 = this;
            com.apple.android.music.common.x r0 = r3.f28191f
            int r5 = r0.b(r5)
            q8.w0 r0 = r3.f28193h
            android.view.LayoutInflater r1 = r3.f28190e
            r2 = 0
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r1, r5, r4, r2, r0)
            Z6.a$b r5 = new Z6.a$b
            android.view.View r0 = r4.f30564d
            r5.<init>(r0)
            java.lang.String r0 = ""
            r5.w = r0
            r5.f28200u = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5.f28201v = r4
            java.lang.String r3 = r3.f28197m
            r5.w = r3
            return r5
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(androidx.recyclerview.widget.RecyclerView r2) {
            r1 = this;
            N8.d r0 = r1.f28195j
            if (r0 == 0) goto Lc
            r0.m(r2)
            Z6.a$a r1 = r1.f28198n
            r2.removeOnAttachStateChangeListener(r1)
        Lc:
            return
    }

    public final void x(int r14, com.apple.android.music.model.CollectionItemView r15) {
            r13 = this;
            N8.d r0 = r13.f28195j
            if (r0 == 0) goto L63
            if (r15 == 0) goto L63
            boolean r0 = r15.isImpressionEnabled()
            if (r0 == 0) goto L63
            boolean r0 = r15 instanceof com.apple.android.music.model.notifications.InappPayload
            if (r0 == 0) goto L16
            r0 = r15
            com.apple.android.music.model.notifications.InappPayload r0 = (com.apple.android.music.model.notifications.InappPayload) r0
            r0.incrementViewCount()
        L16:
            boolean r0 = r15.isGroupedCollection()
            if (r0 != 0) goto L2f
            java.lang.String r5 = r15.getId()
            java.lang.String r6 = r13.f28196k
            int r3 = r13.f28194i
            int r4 = r15.getContentType()
            N8.d r1 = r13.f28195j
            r2 = r14
            r1.g(r2, r3, r4, r5, r6)
            return
        L2f:
            r2 = r14
            boolean r14 = r15 instanceof com.apple.android.music.model.PageModule
            if (r14 == 0) goto L63
            com.apple.android.music.model.PageModule r15 = (com.apple.android.music.model.PageModule) r15
            java.util.List r14 = r15.getContentItems()
            if (r14 == 0) goto L63
            java.util.List r14 = r15.getContentItems()
            java.util.Iterator r14 = r14.iterator()
        L44:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L63
            java.lang.Object r15 = r14.next()
            com.apple.android.music.model.CollectionItemView r15 = (com.apple.android.music.model.CollectionItemView) r15
            java.lang.String r11 = r15.getId()
            java.lang.String r12 = r13.f28196k
            int r9 = r13.f28194i
            int r10 = r15.getContentType()
            N8.d r7 = r13.f28195j
            r8 = r2
            r7.g(r8, r9, r10, r11, r12)
            goto L44
        L63:
            return
    }
}
