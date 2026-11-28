package p074d6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.intercept.EngineInterceptor$transform$3", f = "EngineInterceptor.kt", l = {246}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super p074d6.a.C0659a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List f56640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p178i6.k f56641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f56643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f56645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p074d6.a f56646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p074d6.a.C0659a f56647h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p178i6.k f56648j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p238l6.c> f56649k;
    public final /* synthetic */ X5.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f56650x;

    public h(p074d6.a r1, p074d6.a.C0659a r2, p178i6.k r3, java.util.List<? extends p238l6.c> r4, X5.c r5, p178i6.g r6, kotlin.coroutines.Continuation<? super p074d6.h> r7) {
            r0 = this;
            r0.f56646g = r1
            r0.f56647h = r2
            r0.f56648j = r3
            r0.f56649k = r4
            r0.l = r5
            r0.f56650x = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            d6.h r0 = new d6.h
            X5.c r5 = r8.l
            i6.g r6 = r8.f56650x
            d6.a r1 = r8.f56646g
            d6.a$a r2 = r8.f56647h
            i6.k r3 = r8.f56648j
            java.util.List<l6.c> r4 = r8.f56649k
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.f56645f = r9
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super p074d6.a.C0659a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            d6.h r0 = (p074d6.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f56644e
            d6.a$a r3 = r0.f56647h
            i6.g r4 = r0.f56650x
            X5.c r5 = r0.l
            r6 = 1
            if (r2 == 0) goto L31
            if (r2 != r6) goto L29
            int r2 = r0.f56643d
            int r7 = r0.f56642c
            i6.k r8 = r0.f56641b
            java.util.List r9 = r0.f56640a
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.f56645f
            Nj.G r10 = (Nj.G) r10
            p020ai.r.b(r18)
            r13 = r6
            r6 = r10
            r10 = r9
            r9 = r18
            goto Le4
        L29:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L31:
            p020ai.r.b(r18)
            java.lang.Object r2 = r0.f56645f
            Nj.G r2 = (Nj.G) r2
            d6.a r7 = r0.f56646g
            android.graphics.drawable.Drawable r8 = r3.f56584a
            boolean r9 = r8 instanceof android.graphics.drawable.BitmapDrawable
            java.util.List<l6.c> r10 = r0.f56649k
            i6.k r11 = r0.f56648j
            r13 = 46
            java.lang.String r14 = " to apply transformations: "
            java.lang.String r6 = "EngineInterceptor"
            D1.v r7 = r7.f56582d
            if (r9 == 0) goto L85
            r9 = r8
            android.graphics.drawable.BitmapDrawable r9 = (android.graphics.drawable.BitmapDrawable) r9
            android.graphics.Bitmap r9 = r9.getBitmap()
            android.graphics.Bitmap$Config r16 = r9.getConfig()
            if (r16 != 0) goto L5b
            android.graphics.Bitmap$Config r16 = android.graphics.Bitmap.Config.ARGB_8888
        L5b:
            r12 = r16
            android.graphics.Bitmap$Config[] r15 = p276n6.g.f65741a
            boolean r15 = p042bi.n.N(r15, r12)
            if (r15 == 0) goto L66
            goto Lb7
        L66:
            if (r7 == 0) goto Lab
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r15 = "Converting bitmap with config "
            r9.<init>(r15)
            r9.append(r12)
            r9.append(r14)
            r9.append(r10)
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            r12 = 0
            r13 = 4
            r7.h(r6, r13, r9, r12)
            goto Lab
        L85:
            if (r7 == 0) goto Lab
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r12 = "Converting drawable of type "
            r9.<init>(r12)
            java.lang.Class r12 = r8.getClass()
            java.lang.String r12 = r12.getCanonicalName()
            r9.append(r12)
            r9.append(r14)
            r9.append(r10)
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            r12 = 0
            r13 = 4
            r7.h(r6, r13, r9, r12)
        Lab:
            android.graphics.Bitmap$Config r6 = r11.f59637b
            j6.g r7 = r11.f59639d
            j6.f r9 = r11.f59640e
            boolean r12 = r11.f59641f
            android.graphics.Bitmap r9 = p276n6.i.a(r8, r6, r7, r9, r12)
        Lb7:
            r5.getClass()
            int r6 = r10.size()
            r7 = 0
            r8 = r6
            r6 = r2
            r2 = r8
            r8 = r11
        Lc3:
            if (r7 >= r2) goto Leb
            java.lang.Object r11 = r10.get(r7)
            l6.c r11 = (p238l6.c) r11
            j6.g r12 = r8.f59639d
            r0.f56645f = r6
            r13 = r10
            java.util.List r13 = (java.util.List) r13
            r0.f56640a = r13
            r0.f56641b = r8
            r0.f56642c = r7
            r0.f56643d = r2
            r13 = 1
            r0.f56644e = r13
            android.graphics.Bitmap r9 = r11.b(r9, r12)
            if (r9 != r1) goto Le4
            return r1
        Le4:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            Nj.H.f(r6)
            int r7 = r7 + r13
            goto Lc3
        Leb:
            r5.getClass()
            android.content.Context r0 = r4.f59590a
            android.content.res.Resources r0 = r0.getResources()
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            r1.<init>(r0, r9)
            d6.a$a r0 = new d6.a$a
            boolean r2 = r3.f56585b
            Z5.f r4 = r3.f56586c
            java.lang.String r3 = r3.f56587d
            r0.<init>(r1, r2, r4, r3)
            return r0
    }
}
