package p493y7;

/* JADX INFO: renamed from: y7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6908e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p493y7.EnumC6904a f84964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D7.h f84965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D7.n f84966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D7.u f84967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Sb.C2332z5 f84968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f84969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f84970g;

    /* JADX INFO: renamed from: y7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84971a = null;

        static {
                y7.a[] r0 = p493y7.EnumC6904a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                y7.a r1 = p493y7.EnumC6904a.Playlist     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                p493y7.C6908e.a.f84971a = r0
                return
        }
    }

    public C6908e(p493y7.EnumC6904a r1, D7.h r2, D7.n r3, D7.u r4, Sb.C2332z5 r5, boolean r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f84964a = r1
            r0.f84965b = r2
            r0.f84966c = r3
            r0.f84967d = r4
            r0.f84968e = r5
            r0.f84969f = r6
            r0.f84970g = r7
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r8 = this;
            r6 = r9
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r10 = (java.lang.Number) r10
            int r9 = r10.intValue()
            r9 = r9 & 3
            r10 = 2
            if (r9 != r10) goto L19
            boolean r9 = r6.j()
            if (r9 != 0) goto L15
            goto L19
        L15:
            r6.I()
            goto L54
        L19:
            int[] r9 = p493y7.C6908e.a.f84971a
            y7.a r10 = r8.f84964a
            int r10 = r10.ordinal()
            r9 = r9[r10]
            r10 = 1
            D7.n r1 = r8.f84966c
            if (r9 != r10) goto L3e
            r9 = -1535979106(0xffffffffa472d19e, float:-5.2652938E-17)
            r6.P(r9)
            D7.h r8 = r8.f84965b
            D7.t r8 = r8.f2694d
            boolean r8 = r8 instanceof D7.t.a
            r8 = 0
            int r9 = r1.f2715e
            p493y7.E.a(r9, r6, r8)
            r6.J()
            goto L54
        L3e:
            r9 = -1535724937(0xffffffffa476b277, float:-5.3493912E-17)
            r6.P(r9)
            boolean r4 = r8.f84969f
            boolean r5 = r8.f84970g
            r0 = 0
            D7.u r2 = r8.f84967d
            Sb.z5 r3 = r8.f84968e
            r7 = 0
            p493y7.C6911h.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r6.J()
        L54:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
