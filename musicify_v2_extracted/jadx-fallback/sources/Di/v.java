package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends Dj.a.b<Ei.InterfaceC1072e, Di.t.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f2962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<Di.t.a> f2963b;

    public v(java.lang.String r1, kotlin.jvm.internal.F<Di.t.a> r2) {
            r0 = this;
            r0.<init>()
            r0.f2962a = r1
            r0.f2963b = r2
            return
    }

    @Override // Dj.a.d
    public final java.lang.Object a() {
            r0 = this;
            kotlin.jvm.internal.F<Di.t$a> r0 = r0.f2963b
            T r0 = r0.f62969a
            Di.t$a r0 = (Di.t.a) r0
            if (r0 != 0) goto La
            Di.t$a r0 = Di.t.a.NOT_CONSIDERED
        La:
            return r0
    }

    @Override // Dj.a.d
    public final boolean c(java.lang.Object r2) {
            r1 = this;
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            java.lang.String r0 = "javaClassDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.f2962a
            java.lang.String r2 = com.apple.android.music.library3.librarypin.p.p(r2, r0)
            java.util.LinkedHashSet r0 = Di.y.f2967b
            boolean r0 = r0.contains(r2)
            kotlin.jvm.internal.F<Di.t$a> r1 = r1.f2963b
            if (r0 == 0) goto L1c
            Di.t$a r2 = Di.t.a.HIDDEN
            r1.f62969a = r2
            goto L42
        L1c:
            java.util.LinkedHashSet r0 = Di.y.f2969d
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L29
            Di.t$a r2 = Di.t.a.VISIBLE
            r1.f62969a = r2
            goto L42
        L29:
            java.util.LinkedHashSet r0 = Di.y.f2968c
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L36
            Di.t$a r2 = Di.t.a.DEPRECATED_LIST_METHODS
            r1.f62969a = r2
            goto L42
        L36:
            java.util.LinkedHashSet r0 = Di.y.f2966a
            boolean r2 = r0.contains(r2)
            if (r2 == 0) goto L42
            Di.t$a r2 = Di.t.a.DROP
            r1.f62969a = r2
        L42:
            T r1 = r1.f62969a
            if (r1 != 0) goto L48
            r1 = 1
            return r1
        L48:
            r1 = 0
            return r1
    }
}
