package Sb;

/* JADX INFO: renamed from: Sb.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2279s1 implements Sb.InterfaceC2238m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f20447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<p152h.k>> f20448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f20449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f20450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<android.net.Uri>> f20451e;

    public C2279s1(androidx.fragment.app.ComponentCallbacksC2867o r1, kotlin.jvm.internal.F<p152h.c<p152h.k>> r2, p308oi.a<kotlin.Unit> r3, p308oi.a<kotlin.Unit> r4, kotlin.jvm.internal.F<p152h.c<android.net.Uri>> r5) {
            r0 = this;
            r0.<init>()
            r0.f20447a = r1
            r0.f20448b = r2
            r0.f20449c = r3
            r0.f20450d = r4
            r0.f20451e = r5
            return
    }

    @Override // Sb.InterfaceC2238m1
    public final void b(java.lang.String r9, java.lang.Integer r10) {
            r8 = this;
            androidx.fragment.app.o r5 = r8.f20447a
            r0 = 1
            if (r10 == 0) goto La
            int r10 = r10.intValue()
            goto L25
        La:
            android.content.Context r10 = r5.getContext()
            if (r10 == 0) goto L22
            android.content.pm.PackageManager r10 = r10.getPackageManager()
            if (r10 == 0) goto L22
            java.lang.String r1 = "android.hardware.camera.any"
            boolean r10 = r10.hasSystemFeature(r1)
            if (r10 != r0) goto L22
            r10 = 2130903072(0x7f030020, float:1.7412952E38)
            goto L25
        L22:
            r10 = 2130903073(0x7f030021, float:1.7412954E38)
        L25:
            android.app.AlertDialog$Builder r7 = new android.app.AlertDialog$Builder
            o.d r1 = new o.d
            android.content.Context r2 = r5.getContext()
            r3 = 2132082693(0x7f150005, float:1.9805507E38)
            r1.<init>(r2, r3)
            r7.<init>(r1)
            r7.setCancelable(r0)
            r7.setTitle(r9)
            android.content.Context r9 = r5.requireContext()
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String[] r1 = r9.getStringArray(r10)
            java.lang.String r9 = "getStringArray(...)"
            kotlin.jvm.internal.l.f(r1, r9)
            r9 = r1
            java.lang.CharSequence[] r9 = (java.lang.CharSequence[]) r9
            Sb.n1 r0 = new Sb.n1
            kotlin.jvm.internal.F<h.c<h.k>> r2 = r8.f20448b
            oi.a<kotlin.Unit> r3 = r8.f20449c
            oi.a<kotlin.Unit> r4 = r8.f20450d
            kotlin.jvm.internal.F<h.c<android.net.Uri>> r6 = r8.f20451e
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.setItems(r9, r0)
            android.app.AlertDialog r8 = r7.create()
            r8.show()
            return
    }
}
