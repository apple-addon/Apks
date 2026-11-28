package Sb;

/* JADX INFO: renamed from: Sb.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2272r1 implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ComponentCallbacksC2867o f20421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<p152h.k>> f20422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<android.content.Intent>> f20423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<p152h.c<android.net.Uri>> f20424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<android.net.Uri, kotlin.Unit> f20427g;

    public C2272r1(androidx.fragment.app.ComponentCallbacksC2867o r1, kotlin.jvm.internal.F<p152h.c<p152h.k>> r2, kotlin.jvm.internal.F<p152h.c<android.content.Intent>> r3, kotlin.jvm.internal.F<p152h.c<android.net.Uri>> r4, java.lang.String r5, java.lang.String r6, p308oi.l<? super android.net.Uri, kotlin.Unit> r7) {
            r0 = this;
            r0.<init>()
            r0.f20421a = r1
            r0.f20422b = r2
            r0.f20423c = r3
            r0.f20424d = r4
            r0.f20425e = r5
            r0.f20426f = r6
            r0.f20427g = r7
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onCreate(androidx.lifecycle.C r8) {
            r7 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r8, r0)
            i.c r8 = new i.c
            r8.<init>()
            Sb.o1 r0 = new Sb.o1
            androidx.fragment.app.o r1 = r7.f20421a
            java.lang.String r2 = r7.f20425e
            kotlin.jvm.internal.F<h.c<android.content.Intent>> r3 = r7.f20423c
            java.lang.String r4 = r7.f20426f
            r0.<init>(r1, r2, r3, r4)
            h.c r8 = r1.registerForActivityResult(r8, r0)
            java.lang.String r0 = "registerForActivityResult(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            kotlin.jvm.internal.F<h.c<h.k>> r2 = r7.f20422b
            r2.f62969a = r8
            i.f r8 = new i.f
            r8.<init>()
            J4.Z r2 = new J4.Z
            oi.l<android.net.Uri, kotlin.Unit> r5 = r7.f20427g
            r6 = 2
            r2.<init>(r5, r6)
            h.c r8 = r1.registerForActivityResult(r8, r2)
            kotlin.jvm.internal.l.f(r8, r0)
            r3.f62969a = r8
            i.h r8 = new i.h
            r8.<init>()
            Sb.p1 r2 = new Sb.p1
            r2.<init>(r1, r3, r4)
            h.c r8 = r1.registerForActivityResult(r8, r2)
            kotlin.jvm.internal.l.f(r8, r0)
            kotlin.jvm.internal.F<h.c<android.net.Uri>> r0 = r7.f20424d
            r0.f62969a = r8
            androidx.lifecycle.u r8 = r1.getLifecycle()
            r8.d(r7)
            return
    }
}
