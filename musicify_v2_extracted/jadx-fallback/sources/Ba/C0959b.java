package Ba;

/* JADX INFO: renamed from: Ba.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0959b implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1079c;

    public /* synthetic */ C0959b(int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            r0.f1077a = r2
            r0.f1078b = r3
            r0.f1079c = r4
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f1077a
            switch(r0) {
                case 0: goto L38;
                default: goto L5;
            }
        L5:
            androidx.databinding.ViewDataBinding r4 = (androidx.databinding.ViewDataBinding) r4
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r0 = "charBinding"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "charText"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r3.f1078b
            com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout r0 = (com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout) r0
            int r0 = r0.getFlexItemCount()
            int r0 = r0 + (-1)
            com.apple.android.music.utils.t0 r1 = new com.apple.android.music.utils.t0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.<init>(r2, r0)
            java.lang.Object r3 = r3.f1079c
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            r3.put(r4, r1)
            r5.toString()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L38:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 49
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r0 = r3.f1078b
            Ba.C r0 = (Ba.C) r0
            java.lang.Object r3 = r3.f1079c
            U.L r3 = (U.L) r3
            r0.j(r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
