package p101eb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.apple.android.music.common.views.H {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p015ad.h f57200n = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.Paint f57201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Paint f57202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f57203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f57204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f57205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.ArrayList f57206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.content.Context f57207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.music.model.CollectionItemView f57208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.View f57209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.widget.TextView f57210k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f57211m;

    /* JADX INFO: renamed from: eb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0673a extends p037bd.g<android.graphics.Bitmap> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.graphics.Bitmap f57212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f57213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p101eb.a f57214d;

        public C0673a(p101eb.a r1) {
                r0 = this;
                r0.f57214d = r1
                r0.<init>()
                return
        }

        @Override // p037bd.i
        public final void d(java.lang.Object r4) {
                r3 = this;
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                r3.f57212b = r4
                ad.h r4 = p101eb.a.f57200n
                eb.a r3 = r3.f57214d
                android.view.View r4 = r3.f42341a
                int r0 = r3.f57211m
                int r1 = r3.f57204e
                int r1 = r0 - r1
                int r2 = r3.f57203d
                int r1 = r1 + r2
                int r3 = r3.l
                r2 = 0
                r4.invalidate(r2, r1, r3, r0)
                return
        }

        @Override // p037bd.a, p037bd.i
        public final void i(android.graphics.drawable.Drawable r4) {
                r3 = this;
                android.graphics.Bitmap r4 = r3.f57212b
                if (r4 == 0) goto Lf
                boolean r4 = r4.isRecycled()
                if (r4 != 0) goto Lf
                android.graphics.Bitmap r4 = r3.f57212b
                r4.recycle()
            Lf:
                r4 = 0
                r3.f57212b = r4
                ad.h r4 = p101eb.a.f57200n
                eb.a r3 = r3.f57214d
                android.view.View r4 = r3.f42341a
                int r0 = r3.f57211m
                int r1 = r3.f57204e
                int r1 = r0 - r1
                int r2 = r3.f57203d
                int r1 = r1 + r2
                int r3 = r3.l
                r2 = 0
                r4.invalidate(r2, r1, r3, r0)
                return
        }
    }

    static {
            ad.h r0 = new ad.h
            r0.<init>()
            Rc.m$c r1 = Rc.m.f17119b
            Rc.k r2 = new Rc.k
            r2.<init>()
            ad.a r0 = r0.F(r1, r2)
            ad.h r0 = (p015ad.h) r0
            p101eb.a.f57200n = r0
            return
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void a(android.graphics.Canvas r13) {
            r12 = this;
            r0 = 1
            int r1 = r12.l
            if (r1 == 0) goto Lfe
            int r1 = r12.f57211m
            if (r1 == 0) goto Lfe
            java.util.ArrayList r1 = r12.f57206g
            if (r1 == 0) goto Lfe
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Lfe
            r1 = 0
            r2 = r1
        L15:
            java.util.ArrayList r3 = r12.f57206g
            int r3 = r3.size()
            if (r2 >= r3) goto Lfe
            java.util.ArrayList r3 = r12.f57206g
            java.lang.Object r3 = r3.get(r2)
            eb.a$a r3 = (p101eb.a.C0673a) r3
            int r4 = r12.f57205f
            int r4 = r4 * r2
            int r5 = r12.l
            int r6 = r12.f57204e
            int r5 = r5 - r6
            int r7 = r12.f57203d
            int r5 = r5 - r7
            int r5 = r5 - r4
            int r8 = r12.f57211m
            int r8 = r8 - r6
            int r8 = r8 - r7
            android.graphics.Bitmap r6 = r3.f57212b
            if (r6 != 0) goto Lc3
            java.lang.String r6 = r3.f57213c
            if (r6 == 0) goto Lc3
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto Lc3
            int r6 = r12.f57203d
            r7 = 2
            int r6 = r6 * r7
            android.view.View r9 = r12.f57209j
            if (r9 != 0) goto L77
            android.widget.FrameLayout r9 = new android.widget.FrameLayout
            android.content.Context r10 = r12.f57207h
            r9.<init>(r10)
            android.view.ViewGroup$LayoutParams r10 = new android.view.ViewGroup$LayoutParams
            int r11 = r12.f57203d
            int r11 = r11 * r7
            r10.<init>(r11, r11)
            r9.setLayoutParams(r10)
            android.content.Context r10 = r12.f57207h
            android.view.LayoutInflater r10 = android.view.LayoutInflater.from(r10)
            r11 = 2131560342(0x7f0d0796, float:1.8746054E38)
            android.view.View r9 = r10.inflate(r11, r9, r0)
            r12.f57209j = r9
            r10 = 2131363750(0x7f0a07a6, float:1.8347318E38)
            android.view.View r9 = r9.findViewById(r10)
            android.widget.TextView r9 = (android.widget.TextView) r9
            r12.f57210k = r9
        L77:
            java.lang.String r9 = r3.f57213c
            int r10 = com.apple.android.music.common.views.Monogram.f42389f
            java.lang.String r9 = com.apple.android.music.utils.C4153i.f(r9)
            int r10 = r9.length()
            int r7 = java.lang.Math.min(r10, r7)
            android.widget.TextView r10 = r12.f57210k
            java.lang.String r7 = r9.substring(r1, r7)
            r10.setText(r7)
            android.view.View r7 = r12.f57209j
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r1)
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r1)
            r7.measure(r9, r10)
            android.view.View r7 = r12.f57209j
            r7.layout(r1, r1, r6, r6)
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r6, r6, r7)
            android.graphics.Canvas r7 = new android.graphics.Canvas
            r7.<init>(r6)
            android.view.View r9 = r12.f57209j
            r9.draw(r7)
            android.graphics.Bitmap r7 = r3.f57212b
            if (r7 == 0) goto Lc1
            boolean r7 = r7.isRecycled()
            if (r7 != 0) goto Lc1
            android.graphics.Bitmap r7 = r3.f57212b
            r7.recycle()
        Lc1:
            r3.f57212b = r6
        Lc3:
            android.graphics.Bitmap r6 = r3.f57212b
            if (r6 == 0) goto Lfb
            boolean r6 = r6.isRecycled()
            if (r6 != 0) goto Lfb
            int r6 = r12.l
            int r7 = r12.f57204e
            int r6 = r6 - r7
            int r6 = r6 - r4
            float r6 = (float) r6
            int r9 = r12.f57211m
            int r9 = r9 - r7
            float r7 = (float) r9
            int r9 = r12.f57203d
            float r9 = (float) r9
            android.graphics.Paint r10 = r12.f57201b
            r13.drawCircle(r6, r7, r9, r10)
            android.graphics.Bitmap r3 = r3.f57212b
            float r5 = (float) r5
            float r6 = (float) r8
            r7 = 0
            r13.drawBitmap(r3, r5, r6, r7)
            int r3 = r12.l
            int r5 = r12.f57204e
            int r3 = r3 - r5
            int r3 = r3 - r4
            float r3 = (float) r3
            int r4 = r12.f57211m
            int r4 = r4 - r5
            float r4 = (float) r4
            int r5 = r12.f57203d
            float r5 = (float) r5
            android.graphics.Paint r6 = r12.f57202c
            r13.drawCircle(r3, r4, r5, r6)
        Lfb:
            int r2 = r2 + r0
            goto L15
        Lfe:
            return
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final boolean c() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.views.H, com.apple.android.music.common.views.InterfaceC3539f0
    public final void d(int r2, int r3) {
            r1 = this;
            int r0 = r1.l
            if (r0 != r2) goto La
            int r0 = r1.f57211m
            if (r0 == r3) goto L9
            goto La
        L9:
            return
        La:
            r1.l = r2
            r1.f57211m = r3
            com.apple.android.music.model.CollectionItemView r2 = r1.f57208i
            r1.f(r2)
            return
    }

    public final void e(int r2, int r3, android.content.Context r4, com.apple.android.music.model.CollectionItemView r5) {
            r1 = this;
            r1.f57207h = r4
            r1.l = r2
            r1.f57211m = r3
            android.graphics.Paint r2 = r1.f57201b
            if (r2 != 0) goto L6f
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r1.f57201b = r2
            android.content.res.Resources r3 = r4.getResources()
            r0 = 2131100528(0x7f060370, float:1.781344E38)
            int r3 = r3.getColor(r0)
            r2.setColor(r3)
            android.graphics.Paint r2 = r1.f57201b
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.FILL
            r2.setStyle(r3)
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r1.f57202c = r2
            r3 = 1073741824(0x40000000, float:2.0)
            r2.setStrokeWidth(r3)
            android.graphics.Paint r2 = r1.f57202c
            r3 = -1
            r2.setColor(r3)
            android.graphics.Paint r2 = r1.f57202c
            android.graphics.Paint$Style r3 = android.graphics.Paint.Style.STROKE
            r2.setStyle(r3)
            android.graphics.Paint r2 = r1.f57202c
            r3 = 1
            r2.setAntiAlias(r3)
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131166643(0x7f0705b3, float:1.7947537E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r1.f57203d = r2
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131166638(0x7f0705ae, float:1.7947527E38)
            int r2 = r2.getDimensionPixelSize(r3)
            r1.f57205f = r2
            android.content.res.Resources r2 = r4.getResources()
            r3 = 2131166635(0x7f0705ab, float:1.794752E38)
            int r2 = r2.getDimensionPixelSize(r3)
            int r3 = r1.f57203d
            int r2 = r2 + r3
            r1.f57204e = r2
        L6f:
            r1.f(r5)
            return
    }

    public final void f(com.apple.android.music.model.CollectionItemView r8) {
            r7 = this;
            r7.f57208i = r8
            r0 = 0
            r7.f57206g = r0
            if (r8 == 0) goto L81
            java.util.Collection r8 = r8.getSocialProfiles()
            if (r8 == 0) goto L81
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.f57206g = r0
            java.util.Iterator r8 = r8.iterator()
        L18:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L81
            java.lang.Object r0 = r8.next()
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L18
            boolean r1 = r0 instanceof com.apple.android.music.model.SocialProfile
            if (r1 == 0) goto L18
            r1 = r0
            com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
            eb.a$a r2 = new eb.a$a
            r2.<init>(r7)
            java.lang.String r3 = r1.getTitle()
            if (r3 == 0) goto L3e
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L42
        L3e:
            java.lang.String r3 = r1.getSubTitle()
        L42:
            r2.f57213c = r3
            java.util.ArrayList r1 = r7.f57206g
            r1.add(r2)
            int r1 = r7.f57203d
            int r1 = r1 * 2
            long r3 = r0.getPersistentId()
            boolean r3 = p179i7.a.i(r3)
            ad.h r4 = p101eb.a.f57200n
            if (r3 == 0) goto L6c
            long r5 = r0.getPersistentId()
            java.lang.String r0 = p179i7.a.f(r5)
            i7.e$c r3 = new i7.e$c
            r3.<init>(r0, r1, r1, r2)
            r3.f59703d = r4
            p179i7.e.f(r3)
            goto L18
        L6c:
            java.lang.String r3 = r0.getImageUrl()
            if (r3 == 0) goto L18
            i7.e$c r3 = new i7.e$c
            java.lang.String r0 = r0.getImageUrl()
            r3.<init>(r0, r1, r1, r2)
            r3.f59703d = r4
            p179i7.e.f(r3)
            goto L18
        L81:
            return
    }
}
