package p263mc;

import Gj.A;
import Gj.p;
import Nj.C1699g;
import Nj.D;
import Nj.H;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.L0;
import Nj.Y;
import Sb.C2307w1;
import U5.C2441o;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import Z2.AbstractC2753f0;
import Z2.C2758i;
import Z2.C2761j0;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import p020ai.r;
import p108ei.e;
import p474x9.a2;

/* JADX INFO: renamed from: mc.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5489h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2505d f65369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f65370b;

    public AbstractC5489h() {
        L0 l0C = p.c();
        c cVar = Y.f13596a;
        this.f65369a = H.a(e.a.C0675a.c(l0C, b.f26480b).plus(new a(D.a.f13561a)));
        this.f65370b = new ConcurrentHashMap();
    }

    public static void g(AbstractC5489h abstractC5489h, int[] iArr) {
        abstractC5489h.getClass();
        if (iArr.length == 0) {
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger(iArr.length);
        for (int i10 : iArr) {
            C2307w1 c2307w1 = new C2307w1(atomicInteger, 11);
            ConcurrentHashMap concurrentHashMap = abstractC5489h.f65370b;
            InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) concurrentHashMap.get(Integer.valueOf(i10));
            if (interfaceC1721r0 != null) {
                interfaceC1721r0.a(null);
            }
            J0 j0C = C1699g.c(abstractC5489h.f65369a, null, null, new C5485d(i10, abstractC5489h, c2307w1, null), 3);
            concurrentHashMap.put(Integer.valueOf(i10), j0C);
            j0C.G(new C2441o(i10, 1, abstractC5489h));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(int i10, p150gi.c cVar) throws Exception {
        C5483b c5483b;
        if (cVar instanceof C5483b) {
            c5483b = (C5483b) cVar;
            int i11 = c5483b.f65344d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5483b.f65344d = i11 - Integer.MIN_VALUE;
            } else {
                c5483b = new C5483b(this, cVar);
            }
        } else {
            c5483b = new C5483b(this, cVar);
        }
        Object objG = c5483b.f65342b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c5483b.f65344d;
        try {
            if (i12 == 0) {
                r.b(objG);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                C2758i c2758iC = new C2761j0(contextA).c(i10);
                c5483b.f65341a = this;
                c5483b.f65344d = 1;
                objG = p287ni.a.g(contextA, c2758iC, c5483b);
                if (objG == aVar) {
                    return aVar;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c5483b.f65341a;
                r.b(objG);
            }
            return a2.a((String) ((O2.e) objG).c(this.c()));
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            getClass();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(int i10, p150gi.c cVar) throws Exception {
        C5484c c5484c;
        if (cVar instanceof C5484c) {
            c5484c = (C5484c) cVar;
            int i11 = c5484c.f65348d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5484c.f65348d = i11 - Integer.MIN_VALUE;
            } else {
                c5484c = new C5484c(this, cVar);
            }
        } else {
            c5484c = new C5484c(this, cVar);
        }
        Object objG = c5484c.f65346b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c5484c.f65348d;
        try {
            if (i12 == 0) {
                r.b(objG);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                C2758i c2758iC = new C2761j0(contextA).c(i10);
                c5484c.f65345a = this;
                c5484c.f65348d = 1;
                objG = p287ni.a.g(contextA, c2758iC, c5484c);
                if (objG == aVar) {
                    return aVar;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c5484c.f65345a;
                r.b(objG);
            }
            String str = (String) ((O2.e) objG).c(this.d());
            if (str == null || A.Q(str)) {
                return null;
            }
            return str;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            getClass();
            return null;
        }
    }

    public abstract O2.e.a<String> c();

    public abstract O2.e.a<String> d();

    public abstract AbstractC2753f0 e();

    public abstract Object f(String str, C5485d c5485d);

    public abstract String h(int i10);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0086, code lost:
    
        if (Nj.C1699g.f(r10, r11, r0) == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(int r8, java.lang.String r9, com.apple.android.music.mediaapi.models.MediaEntity r10, p150gi.c r11) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r11 instanceof p263mc.C5486e
            if (r0 == 0) goto L13
            r0 = r11
            mc.e r0 = (p263mc.C5486e) r0
            int r1 = r0.f65360g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f65360g = r1
            goto L18
        L13:
            mc.e r0 = new mc.e
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.f65358e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f65360g
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L48
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            mc.h r7 = r0.f65354a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L2d
            goto L90
        L2d:
            r8 = move-exception
            goto L89
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            int r8 = r0.f65357d
            Z2.i r7 = r0.f65356c
            android.content.Context r9 = r0.f65355b
            mc.h r10 = r0.f65354a
            p020ai.r.b(r11)     // Catch: java.lang.Exception -> L45
            r2 = r7
            r7 = r10
            goto L71
        L45:
            r8 = move-exception
            r7 = r10
            goto L89
        L48:
            p020ai.r.b(r11)
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L2d
            android.content.Context r11 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L2d
            Z2.j0 r2 = new Z2.j0     // Catch: java.lang.Exception -> L2d
            r2.<init>(r11)     // Catch: java.lang.Exception -> L2d
            Z2.i r2 = r2.c(r8)     // Catch: java.lang.Exception -> L2d
            mc.f r6 = new mc.f     // Catch: java.lang.Exception -> L2d
            r6.<init>(r9, r10, r7, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65354a = r7     // Catch: java.lang.Exception -> L2d
            r0.f65355b = r11     // Catch: java.lang.Exception -> L2d
            r0.f65356c = r2     // Catch: java.lang.Exception -> L2d
            r0.f65357d = r8     // Catch: java.lang.Exception -> L2d
            r0.f65360g = r4     // Catch: java.lang.Exception -> L2d
            java.lang.Object r9 = p287ni.a.l(r11, r2, r6, r0)     // Catch: java.lang.Exception -> L2d
            if (r9 != r1) goto L70
            goto L88
        L70:
            r9 = r11
        L71:
            Xj.c r10 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L2d
            mc.g r11 = new mc.g     // Catch: java.lang.Exception -> L2d
            r11.<init>(r7, r9, r2, r5)     // Catch: java.lang.Exception -> L2d
            r0.f65354a = r7     // Catch: java.lang.Exception -> L2d
            r0.f65355b = r5     // Catch: java.lang.Exception -> L2d
            r0.f65356c = r5     // Catch: java.lang.Exception -> L2d
            r0.f65357d = r8     // Catch: java.lang.Exception -> L2d
            r0.f65360g = r3     // Catch: java.lang.Exception -> L2d
            java.lang.Object r7 = Nj.C1699g.f(r10, r11, r0)     // Catch: java.lang.Exception -> L2d
            if (r7 != r1) goto L90
        L88:
            return r1
        L89:
            boolean r9 = r8 instanceof java.util.concurrent.CancellationException
            if (r9 != 0) goto L93
            r7.getClass()
        L90:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L93:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p263mc.AbstractC5489h.i(int, java.lang.String, com.apple.android.music.mediaapi.models.MediaEntity, gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: mc.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
        }
    }
}
