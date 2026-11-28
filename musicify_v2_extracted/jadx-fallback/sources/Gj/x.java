package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5573b;

    public /* synthetic */ x(com.apple.android.music.library3.H r1, int r2) {
            r0 = this;
            r2 = 1
            r0.f5572a = r2
            r0.<init>()
            r0.f5573b = r1
            return
    }

    public /* synthetic */ x(char[] r2) {
            r1 = this;
            r0 = 0
            r1.f5572a = r0
            r1.<init>()
            r1.f5573b = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f5572a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f5573b
            com.apple.android.music.library3.H r1 = (com.apple.android.music.library3.H) r1
            com.apple.android.music.library3.C3716v0.g(r1, r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1b:
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.String r0 = "$this$DelimitedRangesSequence"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f5573b
            char[] r1 = (char[]) r1
            r0 = 0
            int r1 = Gj.A.P(r2, r1, r3, r0)
            if (r1 >= 0) goto L35
            r1 = 0
            goto L44
        L35:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r2)
            r1 = r3
        L44:
            return r1
    }
}
