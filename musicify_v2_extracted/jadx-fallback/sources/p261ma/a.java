package p261ma;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.provider.WidgetImageProvider$openCoilImage$1", f = "WidgetImageProvider.kt", l = {120}, m = "invokeSuspend")
public final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.ParcelFileDescriptor.AutoCloseOutputStream f65178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.os.ParcelFileDescriptor.AutoCloseOutputStream f65179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.os.ParcelFileDescriptor f65181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f65182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f65183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f65184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f65185h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f65186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f65187k;

    public a(android.os.ParcelFileDescriptor r1, java.lang.String r2, float r3, boolean r4, float r5, android.content.Context r6, int r7, kotlin.coroutines.Continuation<? super p261ma.a> r8) {
            r0 = this;
            r0.f65181d = r1
            r0.f65182e = r2
            r0.f65183f = r3
            r0.f65184g = r4
            r0.f65185h = r5
            r0.f65186j = r6
            r0.f65187k = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            ma.a r0 = new ma.a
            android.content.Context r6 = r9.f65186j
            int r7 = r9.f65187k
            android.os.ParcelFileDescriptor r1 = r9.f65181d
            java.lang.String r2 = r9.f65182e
            float r3 = r9.f65183f
            boolean r4 = r9.f65184g
            float r5 = r9.f65185h
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ma.a r0 = (p261ma.a) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f65180c
            android.os.ParcelFileDescriptor r2 = r12.f65181d
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 != r3) goto L17
            android.os.ParcelFileDescriptor$AutoCloseOutputStream r0 = r12.f65179b
            android.os.ParcelFileDescriptor$AutoCloseOutputStream r12 = r12.f65178a
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L14
            goto L8f
        L14:
            r13 = move-exception
            goto Lb7
        L17:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1f:
            p020ai.r.b(r13)
            android.os.ParcelFileDescriptor$AutoCloseOutputStream r13 = new android.os.ParcelFileDescriptor$AutoCloseOutputStream     // Catch: java.lang.Exception -> Lbd
            r13.<init>(r2)     // Catch: java.lang.Exception -> Lbd
            float r1 = r12.f65183f     // Catch: java.lang.Exception -> Lbd
            boolean r4 = r12.f65184g     // Catch: java.lang.Exception -> Lbd
            float r5 = r12.f65185h     // Catch: java.lang.Exception -> Lbd
            android.content.Context r6 = r12.f65186j     // Catch: java.lang.Exception -> Lbd
            java.lang.String r7 = r12.f65182e     // Catch: java.lang.Exception -> Lbd
            int r8 = r12.f65187k     // Catch: java.lang.Exception -> Lbd
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L46
            r9.<init>()     // Catch: java.lang.Throwable -> L46
            r10 = 0
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 <= 0) goto L4c
            l6.b r10 = new l6.b     // Catch: java.lang.Throwable -> L46
            r10.<init>(r1, r1, r1, r1)     // Catch: java.lang.Throwable -> L46
            r9.add(r10)     // Catch: java.lang.Throwable -> L46
            goto L4c
        L46:
            r12 = move-exception
            r11 = r13
            r13 = r12
            r12 = r11
            goto Lb7
        L4c:
            if (r4 == 0) goto L5d
            T7.d r4 = new T7.d     // Catch: java.lang.Throwable -> L46
            r10 = 2131099691(0x7f06002b, float:1.7811742E38)
            int r10 = r6.getColor(r10)     // Catch: java.lang.Throwable -> L46
            r4.<init>(r1, r5, r10)     // Catch: java.lang.Throwable -> L46
            r9.add(r4)     // Catch: java.lang.Throwable -> L46
        L5d:
            i6.g$a r1 = new i6.g$a     // Catch: java.lang.Throwable -> L46
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L46
            r1.f59616c = r7     // Catch: java.lang.Throwable -> L46
            r1.e(r8, r8)     // Catch: java.lang.Throwable -> L46
            boolean r4 = r9.isEmpty()     // Catch: java.lang.Throwable -> L46
            if (r4 != 0) goto L73
            java.util.List r4 = p276n6.b.a(r9)     // Catch: java.lang.Throwable -> L46
            r1.f59620g = r4     // Catch: java.lang.Throwable -> L46
        L73:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L46
            r1.l = r4     // Catch: java.lang.Throwable -> L46
            i6.g r1 = r1.a()     // Catch: java.lang.Throwable -> L46
            X5.g r4 = com.apple.android.music.common.coil.f.a()     // Catch: java.lang.Throwable -> L46
            r12.f65178a = r13     // Catch: java.lang.Throwable -> L46
            r12.f65179b = r13     // Catch: java.lang.Throwable -> L46
            r12.f65180c = r3     // Catch: java.lang.Throwable -> L46
            java.lang.Object r12 = r4.b(r1, r12)     // Catch: java.lang.Throwable -> L46
            if (r12 != r0) goto L8c
            return r0
        L8c:
            r0 = r13
            r13 = r12
            r12 = r0
        L8f:
            i6.h r13 = (p178i6.h) r13     // Catch: java.lang.Throwable -> L14
            android.graphics.drawable.Drawable r13 = r13.a()     // Catch: java.lang.Throwable -> L14
            boolean r1 = r13 instanceof android.graphics.drawable.BitmapDrawable     // Catch: java.lang.Throwable -> L14
            r3 = 0
            if (r1 == 0) goto L9d
            android.graphics.drawable.BitmapDrawable r13 = (android.graphics.drawable.BitmapDrawable) r13     // Catch: java.lang.Throwable -> L14
            goto L9e
        L9d:
            r13 = r3
        L9e:
            if (r13 == 0) goto La5
            android.graphics.Bitmap r13 = r13.getBitmap()     // Catch: java.lang.Throwable -> L14
            goto La6
        La5:
            r13 = r3
        La6:
            if (r13 != 0) goto Laa
            int r1 = com.apple.android.music.provider.WidgetImageProvider.f47961b     // Catch: java.lang.Throwable -> L14
        Laa:
            if (r13 == 0) goto Lb3
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L14
            r4 = 100
            r13.compress(r1, r4, r0)     // Catch: java.lang.Throwable -> L14
        Lb3:
            Bd.c.g(r12, r3)     // Catch: java.lang.Exception -> Lbd
            goto Lc2
        Lb7:
            throw r13     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r0 = move-exception
            Bd.c.g(r12, r13)     // Catch: java.lang.Exception -> Lbd
            throw r0     // Catch: java.lang.Exception -> Lbd
        Lbd:
            int r12 = com.apple.android.music.provider.WidgetImageProvider.f47961b
            r2.close()     // Catch: java.io.IOException -> Lc2
        Lc2:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
