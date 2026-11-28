package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<S> extends com.google.android.material.datepicker.A<S> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public android.view.View f54668H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.material.datepicker.InterfaceC4846d<S> f54670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.datepicker.C4843a f54671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.material.datepicker.AbstractC4848f f54672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.material.datepicker.v f54673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.material.datepicker.j.d f54674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.datepicker.C4845c f54675h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f54676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f54677k;
    public android.view.View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.view.View f54678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public android.view.View f54679y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p468x2.C6757a {
        @Override // p468x2.C6757a
        public final void d(android.view.View r2, p488y2.j r3) {
                r1 = this;
                android.view.View$AccessibilityDelegate r1 = r1.f82839a
                android.view.accessibility.AccessibilityNodeInfo r0 = r3.f84798a
                r1.onInitializeAccessibilityNodeInfo(r2, r0)
                r1 = 0
                r3.i(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends com.google.android.material.datepicker.C {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ int f54680h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.datepicker.j f54681i0;

        public b(com.google.android.material.datepicker.j r1, int r2, int r3) {
                r0 = this;
                r0.f54681i0 = r1
                r0.f54680h0 = r3
                r0.<init>(r2)
                return
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void U0(androidx.recyclerview.widget.RecyclerView.z r3, int[] r4) {
                r2 = this;
                int r3 = r2.f54680h0
                r0 = 1
                r1 = 0
                com.google.android.material.datepicker.j r2 = r2.f54681i0
                if (r3 != 0) goto L19
                androidx.recyclerview.widget.RecyclerView r3 = r2.f54677k
                int r3 = r3.getWidth()
                r4[r1] = r3
                androidx.recyclerview.widget.RecyclerView r2 = r2.f54677k
                int r2 = r2.getWidth()
                r4[r0] = r2
                return
            L19:
                androidx.recyclerview.widget.RecyclerView r3 = r2.f54677k
                int r3 = r3.getHeight()
                r4[r1] = r3
                androidx.recyclerview.widget.RecyclerView r2 = r2.f54677k
                int r2 = r2.getHeight()
                r4[r0] = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.datepicker.j f54682a;

        public c(com.google.android.material.datepicker.j r1) {
                r0 = this;
                r0.<init>()
                r0.f54682a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.google.android.material.datepicker.j.d> {
        private static final /* synthetic */ com.google.android.material.datepicker.j.d[] $VALUES = null;
        public static final com.google.android.material.datepicker.j.d DAY = null;
        public static final com.google.android.material.datepicker.j.d YEAR = null;

        static {
                com.google.android.material.datepicker.j$d r0 = new com.google.android.material.datepicker.j$d
                java.lang.String r1 = "DAY"
                r2 = 0
                r0.<init>(r1, r2)
                com.google.android.material.datepicker.j.d.DAY = r0
                com.google.android.material.datepicker.j$d r1 = new com.google.android.material.datepicker.j$d
                java.lang.String r2 = "YEAR"
                r3 = 1
                r1.<init>(r2, r3)
                com.google.android.material.datepicker.j.d.YEAR = r1
                com.google.android.material.datepicker.j$d[] r0 = new com.google.android.material.datepicker.j.d[]{r0, r1}
                com.google.android.material.datepicker.j.d.$VALUES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.google.android.material.datepicker.j.d valueOf(java.lang.String r1) {
                java.lang.Class<com.google.android.material.datepicker.j$d> r0 = com.google.android.material.datepicker.j.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.google.android.material.datepicker.j$d r1 = (com.google.android.material.datepicker.j.d) r1
                return r1
        }

        public static com.google.android.material.datepicker.j.d[] values() {
                com.google.android.material.datepicker.j$d[] r0 = com.google.android.material.datepicker.j.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.google.android.material.datepicker.j$d[] r0 = (com.google.android.material.datepicker.j.d[]) r0
                return r0
        }
    }

    public j() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.material.datepicker.A
    public final void d1(com.google.android.material.datepicker.r.c r1) {
            r0 = this;
            java.util.LinkedHashSet<com.google.android.material.datepicker.z<S>> r0 = r0.f54628a
            r0.add(r1)
            return
    }

    public final void e1(com.google.android.material.datepicker.v r7) {
            r6 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r6.f54677k
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            com.google.android.material.datepicker.y r0 = (com.google.android.material.datepicker.y) r0
            com.google.android.material.datepicker.a r1 = r0.f54749d
            com.google.android.material.datepicker.v r1 = r1.f54636a
            int r1 = r1.p(r7)
            com.google.android.material.datepicker.v r2 = r6.f54673f
            com.google.android.material.datepicker.a r0 = r0.f54749d
            com.google.android.material.datepicker.v r0 = r0.f54636a
            int r0 = r0.p(r2)
            int r0 = r1 - r0
            int r2 = java.lang.Math.abs(r0)
            r3 = 3
            r4 = 0
            r5 = 1
            if (r2 <= r3) goto L27
            r2 = r5
            goto L28
        L27:
            r2 = r4
        L28:
            if (r0 <= 0) goto L2b
            r4 = r5
        L2b:
            r6.f54673f = r7
            if (r2 == 0) goto L43
            if (r4 == 0) goto L43
            androidx.recyclerview.widget.RecyclerView r7 = r6.f54677k
            int r0 = r1 + (-3)
            r7.q0(r0)
            androidx.recyclerview.widget.RecyclerView r7 = r6.f54677k
            com.google.android.material.datepicker.i r0 = new com.google.android.material.datepicker.i
            r0.<init>(r6, r1)
            r7.post(r0)
            return
        L43:
            if (r2 == 0) goto L57
            androidx.recyclerview.widget.RecyclerView r7 = r6.f54677k
            int r0 = r1 + 3
            r7.q0(r0)
            androidx.recyclerview.widget.RecyclerView r7 = r6.f54677k
            com.google.android.material.datepicker.i r0 = new com.google.android.material.datepicker.i
            r0.<init>(r6, r1)
            r7.post(r0)
            return
        L57:
            androidx.recyclerview.widget.RecyclerView r7 = r6.f54677k
            com.google.android.material.datepicker.i r0 = new com.google.android.material.datepicker.i
            r0.<init>(r6, r1)
            r7.post(r0)
            return
    }

    public final void f1(com.google.android.material.datepicker.j.d r5) {
            r4 = this;
            r4.f54674g = r5
            com.google.android.material.datepicker.j$d r0 = com.google.android.material.datepicker.j.d.YEAR
            r1 = 8
            r2 = 0
            if (r5 != r0) goto L3c
            androidx.recyclerview.widget.RecyclerView r5 = r4.f54676j
            androidx.recyclerview.widget.RecyclerView$n r5 = r5.getLayoutManager()
            androidx.recyclerview.widget.RecyclerView r0 = r4.f54676j
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            com.google.android.material.datepicker.G r0 = (com.google.android.material.datepicker.G) r0
            com.google.android.material.datepicker.v r3 = r4.f54673f
            int r3 = r3.f54734c
            com.google.android.material.datepicker.j<?> r0 = r0.f54632d
            com.google.android.material.datepicker.a r0 = r0.f54671d
            com.google.android.material.datepicker.v r0 = r0.f54636a
            int r0 = r0.f54734c
            int r3 = r3 - r0
            r5.H0(r3)
            android.view.View r5 = r4.f54679y
            r5.setVisibility(r2)
            android.view.View r5 = r4.f54668H
            r5.setVisibility(r1)
            android.view.View r5 = r4.l
            r5.setVisibility(r1)
            android.view.View r4 = r4.f54678x
            r4.setVisibility(r1)
            return
        L3c:
            com.google.android.material.datepicker.j$d r0 = com.google.android.material.datepicker.j.d.DAY
            if (r5 != r0) goto L59
            android.view.View r5 = r4.f54679y
            r5.setVisibility(r1)
            android.view.View r5 = r4.f54668H
            r5.setVisibility(r2)
            android.view.View r5 = r4.l
            r5.setVisibility(r2)
            android.view.View r5 = r4.f54678x
            r5.setVisibility(r2)
            com.google.android.material.datepicker.v r5 = r4.f54673f
            r4.e1(r5)
        L59:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            if (r2 != 0) goto L9
            android.os.Bundle r2 = r1.getArguments()
        L9:
            java.lang.String r0 = "THEME_RES_ID_KEY"
            int r0 = r2.getInt(r0)
            r1.f54669b = r0
            java.lang.String r0 = "GRID_SELECTOR_KEY"
            android.os.Parcelable r0 = r2.getParcelable(r0)
            com.google.android.material.datepicker.d r0 = (com.google.android.material.datepicker.InterfaceC4846d) r0
            r1.f54670c = r0
            java.lang.String r0 = "CALENDAR_CONSTRAINTS_KEY"
            android.os.Parcelable r0 = r2.getParcelable(r0)
            com.google.android.material.datepicker.a r0 = (com.google.android.material.datepicker.C4843a) r0
            r1.f54671d = r0
            java.lang.String r0 = "DAY_VIEW_DECORATOR_KEY"
            android.os.Parcelable r0 = r2.getParcelable(r0)
            com.google.android.material.datepicker.f r0 = (com.google.android.material.datepicker.AbstractC4848f) r0
            r1.f54672e = r0
            java.lang.String r0 = "CURRENT_MONTH_KEY"
            android.os.Parcelable r2 = r2.getParcelable(r0)
            com.google.android.material.datepicker.v r2 = (com.google.android.material.datepicker.v) r2
            r1.f54673f = r2
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r11, android.view.ViewGroup r12, android.os.Bundle r13) {
            r10 = this;
            android.view.ContextThemeWrapper r1 = new android.view.ContextThemeWrapper
            android.content.Context r13 = r10.getContext()
            int r0 = r10.f54669b
            r1.<init>(r13, r0)
            com.google.android.material.datepicker.c r13 = new com.google.android.material.datepicker.c
            r13.<init>(r1)
            r10.f54675h = r13
            android.view.LayoutInflater r11 = r11.cloneInContext(r1)
            com.google.android.material.datepicker.a r13 = r10.f54671d
            com.google.android.material.datepicker.v r13 = r13.f54636a
            r6 = 16843277(0x101020d, float:2.369503E-38)
            boolean r0 = com.google.android.material.datepicker.r.f1(r1, r6)
            r2 = 0
            r7 = 1
            if (r0 == 0) goto L2a
            r0 = 2131559526(0x7f0d0466, float:1.8744399E38)
            r3 = r7
            goto L2e
        L2a:
            r0 = 2131559521(0x7f0d0461, float:1.8744388E38)
            r3 = r2
        L2e:
            android.view.View r11 = r11.inflate(r0, r12, r2)
            android.content.Context r12 = r10.requireContext()
            android.content.res.Resources r12 = r12.getResources()
            r0 = 2131166305(0x7f070461, float:1.7946852E38)
            int r0 = r12.getDimensionPixelSize(r0)
            r4 = 2131166306(0x7f070462, float:1.7946854E38)
            int r4 = r12.getDimensionPixelOffset(r4)
            int r4 = r4 + r0
            r0 = 2131166304(0x7f070460, float:1.794685E38)
            int r0 = r12.getDimensionPixelOffset(r0)
            int r0 = r0 + r4
            r4 = 2131166289(0x7f070451, float:1.794682E38)
            int r4 = r12.getDimensionPixelSize(r4)
            int r5 = com.google.android.material.datepicker.w.f54739g
            r8 = 2131166284(0x7f07044c, float:1.794681E38)
            int r8 = r12.getDimensionPixelSize(r8)
            int r8 = r8 * r5
            int r5 = r5 - r7
            r9 = 2131166303(0x7f07045f, float:1.7946848E38)
            int r9 = r12.getDimensionPixelOffset(r9)
            int r9 = r9 * r5
            int r9 = r9 + r8
            r5 = 2131166281(0x7f070449, float:1.7946803E38)
            int r12 = r12.getDimensionPixelOffset(r5)
            int r0 = r0 + r4
            int r0 = r0 + r9
            int r0 = r0 + r12
            r11.setMinimumHeight(r0)
            r12 = 2131363837(0x7f0a07fd, float:1.8347494E38)
            android.view.View r12 = r11.findViewById(r12)
            android.widget.GridView r12 = (android.widget.GridView) r12
            com.google.android.material.datepicker.j$a r0 = new com.google.android.material.datepicker.j$a
            r0.<init>()
            p468x2.E.k(r12, r0)
            com.google.android.material.datepicker.a r0 = r10.f54671d
            int r0 = r0.f54640e
            com.google.android.material.datepicker.g r4 = new com.google.android.material.datepicker.g
            if (r0 <= 0) goto L96
            r4.<init>(r0)
            goto L99
        L96:
            r4.<init>()
        L99:
            r12.setAdapter(r4)
            int r13 = r13.f54735d
            r12.setNumColumns(r13)
            r12.setEnabled(r2)
            r12 = 2131363840(0x7f0a0800, float:1.83475E38)
            android.view.View r12 = r11.findViewById(r12)
            androidx.recyclerview.widget.RecyclerView r12 = (androidx.recyclerview.widget.RecyclerView) r12
            r10.f54677k = r12
            com.google.android.material.datepicker.j$b r12 = new com.google.android.material.datepicker.j$b
            r10.getContext()
            r12.<init>(r10, r3, r3)
            androidx.recyclerview.widget.RecyclerView r13 = r10.f54677k
            r13.setLayoutManager(r12)
            androidx.recyclerview.widget.RecyclerView r12 = r10.f54677k
            java.lang.String r13 = "MONTHS_VIEW_GROUP_TAG"
            r12.setTag(r13)
            com.google.android.material.datepicker.y r0 = new com.google.android.material.datepicker.y
            com.google.android.material.datepicker.d<S> r2 = r10.f54670c
            com.google.android.material.datepicker.a r3 = r10.f54671d
            com.google.android.material.datepicker.f r4 = r10.f54672e
            com.google.android.material.datepicker.j$c r5 = new com.google.android.material.datepicker.j$c
            r5.<init>(r10)
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.recyclerview.widget.RecyclerView r12 = r10.f54677k
            r12.setAdapter(r0)
            android.content.res.Resources r12 = r1.getResources()
            r13 = 2131427418(0x7f0b005a, float:1.8476452E38)
            int r12 = r12.getInteger(r13)
            r13 = 2131363843(0x7f0a0803, float:1.8347506E38)
            android.view.View r2 = r11.findViewById(r13)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r10.f54676j = r2
            if (r2 == 0) goto L111
            r2.setHasFixedSize(r7)
            androidx.recyclerview.widget.RecyclerView r2 = r10.f54676j
            androidx.recyclerview.widget.GridLayoutManager r3 = new androidx.recyclerview.widget.GridLayoutManager
            r3.<init>(r12, r7)
            r2.setLayoutManager(r3)
            androidx.recyclerview.widget.RecyclerView r12 = r10.f54676j
            com.google.android.material.datepicker.G r2 = new com.google.android.material.datepicker.G
            r2.<init>(r10)
            r12.setAdapter(r2)
            androidx.recyclerview.widget.RecyclerView r12 = r10.f54676j
            com.google.android.material.datepicker.l r2 = new com.google.android.material.datepicker.l
            r2.<init>(r10)
            r12.g(r2)
        L111:
            r12 = 2131363754(0x7f0a07aa, float:1.8347326E38)
            android.view.View r2 = r11.findViewById(r12)
            if (r2 == 0) goto L18c
            android.view.View r12 = r11.findViewById(r12)
            com.google.android.material.button.MaterialButton r12 = (com.google.android.material.button.MaterialButton) r12
            java.lang.String r2 = "SELECTOR_TOGGLE_TAG"
            r12.setTag(r2)
            com.google.android.material.datepicker.m r2 = new com.google.android.material.datepicker.m
            r2.<init>(r10)
            p468x2.E.k(r12, r2)
            r2 = 2131363756(0x7f0a07ac, float:1.834733E38)
            android.view.View r2 = r11.findViewById(r2)
            r10.l = r2
            java.lang.String r3 = "NAVIGATION_PREV_TAG"
            r2.setTag(r3)
            r2 = 2131363755(0x7f0a07ab, float:1.8347328E38)
            android.view.View r2 = r11.findViewById(r2)
            r10.f54678x = r2
            java.lang.String r3 = "NAVIGATION_NEXT_TAG"
            r2.setTag(r3)
            android.view.View r13 = r11.findViewById(r13)
            r10.f54679y = r13
            r13 = 2131363836(0x7f0a07fc, float:1.8347492E38)
            android.view.View r13 = r11.findViewById(r13)
            r10.f54668H = r13
            com.google.android.material.datepicker.j$d r13 = com.google.android.material.datepicker.j.d.DAY
            r10.f1(r13)
            com.google.android.material.datepicker.v r13 = r10.f54673f
            java.lang.String r13 = r13.o()
            r12.setText(r13)
            androidx.recyclerview.widget.RecyclerView r13 = r10.f54677k
            com.google.android.material.datepicker.n r2 = new com.google.android.material.datepicker.n
            r2.<init>(r10, r0, r12)
            r13.j(r2)
            com.google.android.material.datepicker.o r13 = new com.google.android.material.datepicker.o
            r13.<init>(r10)
            r12.setOnClickListener(r13)
            android.view.View r12 = r10.f54678x
            com.google.android.material.datepicker.p r13 = new com.google.android.material.datepicker.p
            r13.<init>(r10, r0)
            r12.setOnClickListener(r13)
            android.view.View r12 = r10.l
            com.google.android.material.datepicker.h r13 = new com.google.android.material.datepicker.h
            r13.<init>(r10, r0)
            r12.setOnClickListener(r13)
        L18c:
            boolean r12 = com.google.android.material.datepicker.r.f1(r1, r6)
            if (r12 != 0) goto L19c
            androidx.recyclerview.widget.A r12 = new androidx.recyclerview.widget.A
            r12.<init>()
            androidx.recyclerview.widget.RecyclerView r13 = r10.f54677k
            r12.b(r13)
        L19c:
            androidx.recyclerview.widget.RecyclerView r12 = r10.f54677k
            com.google.android.material.datepicker.v r13 = r10.f54673f
            com.google.android.material.datepicker.a r0 = r0.f54749d
            com.google.android.material.datepicker.v r0 = r0.f54636a
            int r13 = r0.p(r13)
            r12.q0(r13)
            androidx.recyclerview.widget.RecyclerView r10 = r10.f54677k
            com.google.android.material.datepicker.k r12 = new com.google.android.material.datepicker.k
            r12.<init>()
            p468x2.E.k(r10, r12)
            return r11
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "THEME_RES_ID_KEY"
            int r1 = r2.f54669b
            r3.putInt(r0, r1)
            java.lang.String r0 = "GRID_SELECTOR_KEY"
            com.google.android.material.datepicker.d<S> r1 = r2.f54670c
            r3.putParcelable(r0, r1)
            java.lang.String r0 = "CALENDAR_CONSTRAINTS_KEY"
            com.google.android.material.datepicker.a r1 = r2.f54671d
            r3.putParcelable(r0, r1)
            java.lang.String r0 = "DAY_VIEW_DECORATOR_KEY"
            com.google.android.material.datepicker.f r1 = r2.f54672e
            r3.putParcelable(r0, r1)
            java.lang.String r0 = "CURRENT_MONTH_KEY"
            com.google.android.material.datepicker.v r2 = r2.f54673f
            r3.putParcelable(r0, r2)
            return
    }
}
