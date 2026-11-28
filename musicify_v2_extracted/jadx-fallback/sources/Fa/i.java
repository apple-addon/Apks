package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i extends com.airbnb.epoxy.D<Fa.i.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Ha.b f4175k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public java.lang.Integer f4177y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends com.airbnb.epoxy.AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.view.View f4178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.widget.TextView f4179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.widget.TextView f4180c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public android.view.View f4181d;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.airbnb.epoxy.AbstractC3243u
        public final void a(android.view.View r3) {
                r2 = this;
                java.lang.String r0 = "itemView"
                kotlin.jvm.internal.l.g(r3, r0)
                r0 = 2131362572(0x7f0a030c, float:1.8344928E38)
                android.view.View r0 = r3.findViewById(r0)
                java.lang.String r1 = "<set-?>"
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4178a = r0
                r0 = 2131363377(0x7f0a0631, float:1.8346561E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4179b = r0
                r0 = 2131363410(0x7f0a0652, float:1.8346628E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.TextView r0 = (android.widget.TextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4180c = r0
                r2.f4181d = r3
                return
        }
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.i$a r1 = (Fa.i.a) r1
            r0.J(r1)
            return
    }

    public final void J(Fa.i.a r6) {
            r5 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r6, r0)
            android.view.View r0 = r6.f4178a
            r1 = 0
            if (r0 == 0) goto La4
            r2 = 8
            r0.setVisibility(r2)
            android.widget.TextView r0 = r6.f4179b
            if (r0 == 0) goto L9e
            int r3 = r5.f4176x
            r0.setText(r3)
            android.widget.TextView r0 = r6.f4180c
            java.lang.String r3 = "clearAll"
            if (r0 == 0) goto L9a
            r4 = 2132019423(0x7f1408df, float:1.967718E38)
            r0.setText(r4)
            android.widget.TextView r0 = r6.f4180c
            if (r0 == 0) goto L96
            boolean r4 = r5.l
            if (r4 == 0) goto L2d
            r2 = 0
        L2d:
            r0.setVisibility(r2)
            android.widget.TextView r0 = r6.f4180c
            if (r0 == 0) goto L92
            Fa.h r2 = new Fa.h
            r2.<init>(r5)
            r0.setOnClickListener(r2)
            android.view.View r0 = r6.f4181d
            java.lang.String r2 = "root"
            if (r0 == 0) goto L8e
            android.view.ViewGroup$LayoutParams r3 = r0.getLayoutParams()
            if (r3 == 0) goto L86
            android.view.ViewGroup$MarginLayoutParams r3 = (android.view.ViewGroup.MarginLayoutParams) r3
            java.lang.Integer r5 = r5.f4177y
            if (r5 == 0) goto L59
            int r5 = r5.intValue()
            r3.setMarginStart(r5)
            r3.setMarginEnd(r5)
            goto L7a
        L59:
            android.view.View r5 = r6.f4181d
            if (r5 == 0) goto L82
            android.content.res.Resources r5 = r5.getResources()
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r5 = r5.getDimensionPixelSize(r4)
            r3.setMarginStart(r5)
            android.view.View r5 = r6.f4181d
            if (r5 == 0) goto L7e
            android.content.res.Resources r5 = r5.getResources()
            int r5 = r5.getDimensionPixelSize(r4)
            r3.setMarginEnd(r5)
        L7a:
            r0.setLayoutParams(r3)
            return
        L7e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L82:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L86:
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.String r6 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r5.<init>(r6)
            throw r5
        L8e:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L92:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L96:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L9a:
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L9e:
            java.lang.String r5 = "title"
            kotlin.jvm.internal.l.m(r5)
            throw r1
        La4:
            java.lang.String r5 = "topDivider"
            kotlin.jvm.internal.l.m(r5)
            throw r1
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void g(com.airbnb.epoxy.AbstractC3243u r2, java.util.List r3) {
            r1 = this;
            Fa.i$a r2 = (Fa.i.a) r2
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.i(r2)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            Fa.i$a r1 = (Fa.i.a) r1
            r0.J(r1)
            return
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final void j(java.util.List r2, java.lang.Object r3) {
            r1 = this;
            Fa.i$a r3 = (Fa.i.a) r3
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.i(r3)
            return
    }
}
