package p283ne;

/* JADX INFO: renamed from: ne.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5531f extends p304oe.a {
    public static final android.os.Parcelable.Creator<p283ne.C5531f> CREATOR = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope[] f65993L = null;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final p206je.C5157d[] f65994M = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final java.lang.String f65995H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f65999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.os.IBinder f66000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.gms.common.api.Scope[] f66001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.os.Bundle f66002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.accounts.Account f66003h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p206je.C5157d[] f66004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p206je.C5157d[] f66005k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f66006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66007y;

    static {
            ne.b0 r0 = new ne.b0
            r0.<init>()
            p283ne.C5531f.CREATOR = r0
            r0 = 0
            com.google.android.gms.common.api.Scope[] r1 = new com.google.android.gms.common.api.Scope[r0]
            p283ne.C5531f.f65993L = r1
            je.d[] r0 = new p206je.C5157d[r0]
            p283ne.C5531f.f65994M = r0
            return
    }

    public C5531f(int r2, int r3, int r4, java.lang.String r5, android.os.IBinder r6, com.google.android.gms.common.api.Scope[] r7, android.os.Bundle r8, android.accounts.Account r9, p206je.C5157d[] r10, p206je.C5157d[] r11, boolean r12, int r13, boolean r14, java.lang.String r15) {
            r1 = this;
            r1.<init>()
            if (r7 != 0) goto L7
            com.google.android.gms.common.api.Scope[] r7 = p283ne.C5531f.f65993L
        L7:
            if (r8 != 0) goto Le
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
        Le:
            je.d[] r0 = p283ne.C5531f.f65994M
            if (r10 != 0) goto L13
            r10 = r0
        L13:
            if (r11 != 0) goto L16
            r11 = r0
        L16:
            r1.f65996a = r2
            r1.f65997b = r3
            r1.f65998c = r4
            java.lang.String r3 = "com.google.android.gms"
            boolean r4 = r3.equals(r5)
            if (r4 == 0) goto L27
            r1.f65999d = r3
            goto L29
        L27:
            r1.f65999d = r5
        L29:
            r3 = 2
            if (r2 >= r3) goto L5b
            r2 = 0
            if (r6 == 0) goto L58
            int r3 = p283ne.InterfaceC5534i.a.f66022f
            java.lang.String r3 = "com.google.android.gms.common.internal.IAccountAccessor"
            android.os.IInterface r4 = r6.queryLocalInterface(r3)
            boolean r5 = r4 instanceof p283ne.InterfaceC5534i
            if (r5 == 0) goto L3e
            ne.i r4 = (p283ne.InterfaceC5534i) r4
            goto L43
        L3e:
            ne.i0 r4 = new ne.i0
            r4.<init>(r6, r3)
        L43:
            int r3 = p283ne.BinderC5526a.f65935g
            if (r4 == 0) goto L58
            long r5 = android.os.Binder.clearCallingIdentity()
            android.accounts.Account r2 = r4.b()     // Catch: java.lang.Throwable -> L50 android.os.RemoteException -> L55
            goto L55
        L50:
            r1 = move-exception
            android.os.Binder.restoreCallingIdentity(r5)
            throw r1
        L55:
            android.os.Binder.restoreCallingIdentity(r5)
        L58:
            r1.f66003h = r2
            goto L5f
        L5b:
            r1.f66000e = r6
            r1.f66003h = r9
        L5f:
            r1.f66001f = r7
            r1.f66002g = r8
            r1.f66004j = r10
            r1.f66005k = r11
            r1.l = r12
            r1.f66006x = r13
            r1.f66007y = r14
            r1.f65995H = r15
            return
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            p283ne.b0.a(r0, r1, r2)
            return
    }
}
