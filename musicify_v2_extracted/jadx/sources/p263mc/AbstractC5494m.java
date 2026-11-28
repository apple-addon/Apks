package p263mc;

import Gj.p;
import Nj.C1699g;
import Nj.D;
import Nj.H;
import Nj.J0;
import Nj.L0;
import Nj.Y;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import Z2.AbstractC2753f0;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import p108ei.e;

/* JADX INFO: renamed from: mc.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5494m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2505d f65394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public J0 f65395b;

    public AbstractC5494m() {
        L0 l0C = p.c();
        c cVar = Y.f13596a;
        this.f65394a = H.a(e.a.C0675a.c(l0C, b.f26480b).plus(new a(D.a.f13561a)));
    }

    public static void g(AbstractC5494m abstractC5494m, Context context, int[] iArr, int i10) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 2) != 0) {
            iArr = null;
        }
        boolean z10 = (i10 & 4) == 0;
        abstractC5494m.getClass();
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        if (iArr == null || iArr.length == 0) {
            O o10 = O.f65263a;
            Class<?> clsB = abstractC5494m.b();
            o10.getClass();
            iArr = O.d(context, clsB);
            if (iArr == null) {
                iArr = new int[0];
            }
        }
        if (iArr.length == 0) {
            return;
        }
        if (abstractC5494m.c()) {
            O.f65263a.getClass();
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                return;
            }
        }
        J0 j10 = abstractC5494m.f65395b;
        if (j10 != null) {
            j10.a(null);
        }
        abstractC5494m.f65395b = C1699g.c(abstractC5494m.f65394a, null, null, new C5490i(abstractC5494m, z10, iArr, null), 3);
    }

    public abstract O2.e.a<String> a();

    public abstract Class<?> b();

    public boolean c() {
        return true;
    }

    public abstract String d();

    public abstract AbstractC2753f0 e();

    public abstract Object f(boolean z10, C5490i c5490i);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0087, code lost:
    
        if (Nj.C1699g.f(r10, r4, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(int r9, p150gi.c r10, java.util.List r11) throws java.lang.Exception {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p263mc.C5491j
            if (r0 == 0) goto L13
            r0 = r10
            mc.j r0 = (p263mc.C5491j) r0
            int r1 = r0.f65386g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65386g = r1
            goto L18
        L13:
            mc.j r0 = new mc.j
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f65384e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65386g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            mc.m r8 = r0.f65380a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L2d
            goto L91
        L2d:
            r9 = move-exception
            goto L8a
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            int r9 = r0.f65383d
            Z2.i r8 = r0.f65382c
            android.content.Context r11 = r0.f65381b
            mc.m r2 = r0.f65380a
            p020ai.r.b(r10)     // Catch: java.lang.Exception -> L46
            r7 = r2
            r2 = r8
            r8 = r7
            goto L72
        L46:
            r9 = move-exception
            r8 = r2
            goto L8a
        L49:
            p020ai.r.b(r10)
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L2d
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L2d
            Z2.j0 r2 = new Z2.j0     // Catch: java.lang.Exception -> L2d
            r2.<init>(r10)     // Catch: java.lang.Exception -> L2d
            Z2.i r2 = r2.c(r9)     // Catch: java.lang.Exception -> L2d
            mc.k r6 = new mc.k     // Catch: java.lang.Exception -> L2d
            r6.<init>(r8, r11, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65380a = r8     // Catch: java.lang.Exception -> L2d
            r0.f65381b = r10     // Catch: java.lang.Exception -> L2d
            r0.f65382c = r2     // Catch: java.lang.Exception -> L2d
            r0.f65383d = r9     // Catch: java.lang.Exception -> L2d
            r0.f65386g = r4     // Catch: java.lang.Exception -> L2d
            java.lang.Object r11 = p287ni.a.l(r10, r2, r6, r0)     // Catch: java.lang.Exception -> L2d
            if (r11 != r1) goto L71
            goto L89
        L71:
            r11 = r10
        L72:
            Xj.c r10 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L2d
            mc.l r4 = new mc.l     // Catch: java.lang.Exception -> L2d
            r4.<init>(r8, r11, r2, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65380a = r8     // Catch: java.lang.Exception -> L2d
            r0.f65381b = r5     // Catch: java.lang.Exception -> L2d
            r0.f65382c = r5     // Catch: java.lang.Exception -> L2d
            r0.f65383d = r9     // Catch: java.lang.Exception -> L2d
            r0.f65386g = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r8 = Nj.C1699g.f(r10, r4, r0)     // Catch: java.lang.Exception -> L2d
            if (r8 != r1) goto L91
        L89:
            return r1
        L8a:
            boolean r10 = r9 instanceof java.util.concurrent.CancellationException
            if (r10 != 0) goto L94
            r8.getClass()
        L91:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L94:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p263mc.AbstractC5494m.h(int, gi.c, java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: mc.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
        }
    }
}
