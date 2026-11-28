package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0003R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "viewId", "Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;", "getOrCreateRetainedValuesStoreEntry", "(I)Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;", "", "onCleared", "LF/B;", "LF/H;", "scopes", "LF/B;", "b", "a", "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LifecycleRetainedValuesStoreOwner extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private final F.B<F.H<androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b>> scopes;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        p506z0.InterfaceC6968f a(androidx.compose.ui.platform.c r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ck.q0 f29992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ck.q0 f29993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p506z0.InterfaceC6968f f29995d;

        public b() {
                r1 = this;
                r1.<init>()
                Ck.q0 r0 = new Ck.q0
                r0.<init>()
                r1.f29992a = r0
                r1.f29993b = r0
                return
        }
    }

    public LifecycleRetainedValuesStoreOwner() {
            r1 = this;
            r1.<init>()
            F.B r0 = F.C1104l.f3644a
            F.B r0 = new F.B
            r0.<init>()
            r1.scopes = r0
            return
    }

    public final androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b getOrCreateRetainedValuesStoreEntry(int r6) {
            r5 = this;
            F.B<F.H<androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b>> r5 = r5.scopes
            java.lang.Object r0 = r5.b(r6)
            r1 = 1
            if (r0 != 0) goto L11
            F.H r0 = new F.H
            r0.<init>(r1)
            r5.i(r6, r0)
        L11:
            F.H r0 = (F.H) r0
            java.lang.Object[] r5 = r0.f3526a
            int r6 = r0.f3527b
            r2 = 0
        L18:
            if (r2 >= r6) goto L27
            r3 = r5[r2]
            r4 = r3
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r4 = (androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b) r4
            boolean r4 = r4.f29994c
            if (r4 != 0) goto L24
            goto L28
        L24:
            int r2 = r2 + 1
            goto L18
        L27:
            r3 = 0
        L28:
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r3 = (androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b) r3
            if (r3 != 0) goto L34
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r3 = new androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b
            r3.<init>()
            r0.g(r3)
        L34:
            r3.f29994c = r1
            return r3
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r15 = this;
            F.B<F.H<androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b>> r15 = r15.scopes
            int[] r0 = r15.f3640b
            java.lang.Object[] r1 = r15.f3641c
            long[] r15 = r15.f3639a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L6e
            r3 = 0
            r4 = r3
        Lf:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L69
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L29:
            if (r9 >= r7) goto L67
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L63
            int r10 = r4 << 3
            int r10 = r10 + r9
            r11 = r0[r10]
            r10 = r1[r10]
            F.H r10 = (F.H) r10
            java.lang.Object[] r11 = r10.f3526a
            int r10 = r10.f3527b
            r12 = r3
        L42:
            if (r12 >= r10) goto L63
            r13 = r11[r12]
            androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b r13 = (androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner.b) r13
            z0.f r14 = r13.f29995d
            if (r14 == 0) goto L4f
            r14.cancel()
        L4f:
            r14 = 0
            r13.f29995d = r14
            Ck.q0 r13 = r13.f29992a
            java.lang.Object r13 = r13.f2390a
            J0.d r13 = (J0.d) r13
            r14 = 1
            r13.f7839b = r14
            r13.f7838a = r3
            r13.a()
            int r12 = r12 + 1
            goto L42
        L63:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L29
        L67:
            if (r7 != r8) goto L6e
        L69:
            if (r4 == r2) goto L6e
            int r4 = r4 + 1
            goto Lf
        L6e:
            return
    }
}
