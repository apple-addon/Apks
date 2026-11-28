package Fa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o extends com.airbnb.epoxy.D<Fa.o.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.Album f4203k;
    public boolean l;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends com.airbnb.epoxy.AbstractC3243u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.widget.SearchView f4204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.common.views.CustomTextView f4205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.view.View f4206c;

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
                r0 = 2131364248(0x7f0a0998, float:1.8348328E38)
                android.view.View r0 = r3.findViewById(r0)
                androidx.appcompat.widget.SearchView r0 = (androidx.appcompat.widget.SearchView) r0
                java.lang.String r1 = "<set-?>"
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4204a = r0
                r0 = 2131362172(0x7f0a017c, float:1.8344117E38)
                android.view.View r0 = r3.findViewById(r0)
                android.widget.ImageButton r0 = (android.widget.ImageButton) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r0 = 2131362603(0x7f0a032b, float:1.8344991E38)
                android.view.View r0 = r3.findViewById(r0)
                com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
                kotlin.jvm.internal.l.g(r0, r1)
                r2.f4205b = r0
                r2.f4206c = r3
                return
        }

        public final com.apple.android.music.common.views.CustomTextView b() {
                r0 = this;
                com.apple.android.music.common.views.CustomTextView r0 = r0.f4205b
                if (r0 == 0) goto L5
                return r0
            L5:
                java.lang.String r0 = "dummyView"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }
    }

    @Override // com.airbnb.epoxy.D
    public final /* bridge */ /* synthetic */ void C(com.airbnb.epoxy.AbstractC3243u r1) {
            r0 = this;
            Fa.o$a r1 = (Fa.o.a) r1
            r0.J(r1)
            return
    }

    public final void J(Fa.o.a r7) {
            r6 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r7, r0)
            android.view.View r0 = r7.f4206c
            java.lang.String r1 = "root"
            r2 = 0
            if (r0 == 0) goto Lc1
            Fa.p r6 = (Fa.p) r6
            boolean r6 = r6.l
            r3 = 0
            if (r6 == 0) goto L15
            r6 = r3
            goto L16
        L15:
            r6 = 4
        L16:
            r0.setVisibility(r6)
            androidx.appcompat.widget.SearchView r6 = r7.f4204a
            java.lang.String r0 = "searchView"
            if (r6 == 0) goto Lbd
            r6.setIconifiedByDefault(r3)
            int r6 = p202ja.M0.b()
            if (r6 != 0) goto L2a
            r6 = 1
            goto L2b
        L2a:
            r6 = r3
        L2b:
            if (r6 == 0) goto L3d
            com.apple.android.music.common.views.CustomTextView r4 = r7.b()
            android.content.Context r4 = r4.getContext()
            r5 = 2132019424(0x7f1408e0, float:1.9677183E38)
            java.lang.String r4 = r4.getString(r5)
            goto L4c
        L3d:
            com.apple.android.music.common.views.CustomTextView r4 = r7.b()
            android.content.Context r4 = r4.getContext()
            r5 = 2132019448(0x7f1408f8, float:1.9677231E38)
            java.lang.String r4 = r4.getString(r5)
        L4c:
            kotlin.jvm.internal.l.d(r4)
            if (r6 == 0) goto L61
            com.apple.android.music.common.views.CustomTextView r6 = r7.b()
            android.content.Context r6 = r6.getContext()
            r5 = 2132017738(0x7f14024a, float:1.9673763E38)
            java.lang.String r6 = r6.getString(r5)
            goto L70
        L61:
            com.apple.android.music.common.views.CustomTextView r6 = r7.b()
            android.content.Context r6 = r6.getContext()
            r5 = 2132017739(0x7f14024b, float:1.9673765E38)
            java.lang.String r6 = r6.getString(r5)
        L70:
            kotlin.jvm.internal.l.d(r6)
            androidx.appcompat.widget.SearchView r5 = r7.f4204a
            if (r5 == 0) goto Lb9
            r5.setQueryHint(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r7.b()
            r0.setVisibility(r3)
            com.apple.android.music.common.views.CustomTextView r0 = r7.b()
            r0.setContentDescription(r6)
            android.view.View r6 = r7.f4206c
            if (r6 == 0) goto Lb5
            android.content.res.Resources r7 = r6.getResources()
            r0 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r7 = r7.getDimensionPixelSize(r0)
            android.content.res.Resources r1 = r6.getResources()
            int r0 = r1.getDimensionPixelSize(r0)
            android.content.res.Resources r1 = r6.getResources()
            r3 = 2131166146(0x7f0703c2, float:1.794653E38)
            int r1 = r1.getDimensionPixelSize(r3)
            int r3 = r6.getPaddingTop()
            r6.setPaddingRelative(r7, r3, r0, r1)
            r6.setBackground(r2)
            return
        Lb5:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        Lb9:
            kotlin.jvm.internal.l.m(r0)
            throw r2
        Lbd:
            kotlin.jvm.internal.l.m(r0)
            throw r2
        Lc1:
            kotlin.jvm.internal.l.m(r1)
            throw r2
    }

    @Override // com.airbnb.epoxy.D, com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(java.lang.Object r1) {
            r0 = this;
            Fa.o$a r1 = (Fa.o.a) r1
            r0.J(r1)
            return
    }
}
