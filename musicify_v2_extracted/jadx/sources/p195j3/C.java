package p195j3;

import D0.g;
import N5.Y;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Qj.y0;
import Qj.z0;
import X2.C2700b;
import Z2.a1;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.social.fragments.onboarding.v;
import kotlin.Unit;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p506z0.A;
import p506z0.InterfaceC7005w;
import p506z0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [z0.w] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [j3.j] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5, types: [z0.U0] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v5, types: [Nj.r0] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v6, types: [j3.h] */
    /* JADX WARN: Type inference failed for: r4v7 */
    public static final Object a(G g10, Context context, AbstractC5090j abstractC5090j, F f10, Y y10, c cVar) throws Throwable {
        v vVar;
        ?? r10;
        C5088h c5088h;
        U0 u9;
        AbstractC5090j abstractC5090j2;
        J0 j10;
        Context context2;
        F f11;
        G g11;
        U0 u10;
        InterfaceC1721r0 interfaceC1721r0;
        C5088h c5088h2;
        InterfaceC7005w interfaceC7005w;
        A a10;
        A a11;
        int i10;
        ?? r11 = context;
        ?? r12 = abstractC5090j;
        if (cVar instanceof v) {
            vVar = (v) cVar;
            i10 = vVar.f60124k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                int i11 = i10 - Integer.MIN_VALUE;
                vVar.f60124k = i11;
                r10 = i11;
            } else {
                vVar = new v(cVar);
                r10 = i10;
            }
        } else {
            vVar = new v(cVar);
            r10 = i10;
        }
        v vVar2 = vVar;
        Object obj = vVar2.f60123j;
        a aVar = a.COROUTINE_SUSPENDED;
        ?? r13 = vVar2.f60124k;
        try {
            if (r13 != 0) {
                try {
                    if (r13 == 1) {
                        A a12 = vVar2.f60122h;
                        U0 u11 = vVar2.f60121g;
                        J0 j11 = vVar2.f60120f;
                        C5088h c5088h3 = vVar2.f60119e;
                        F f12 = (F) vVar2.f60118d;
                        AbstractC5090j abstractC5090j3 = (AbstractC5090j) vVar2.f60117c;
                        Context context3 = (Context) vVar2.f60116b;
                        G g12 = (G) vVar2.f60115a;
                        r.b(obj);
                        c5088h = c5088h3;
                        u9 = u11;
                        abstractC5090j2 = abstractC5090j3;
                        j10 = j11;
                        context2 = context3;
                        f11 = f12;
                        g11 = g12;
                        a10 = a12;
                    } else {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC7005w interfaceC7005w2 = (InterfaceC7005w) vVar2.f60118d;
                        u10 = (U0) vVar2.f60117c;
                        interfaceC1721r0 = (InterfaceC1721r0) vVar2.f60116b;
                        c5088h2 = (C5088h) vVar2.f60115a;
                        r.b(obj);
                        interfaceC7005w = interfaceC7005w2;
                    }
                    interfaceC7005w.dispose();
                    c5088h2.d();
                    interfaceC1721r0.a(null);
                    u10.z();
                    return Unit.f62964a;
                } catch (Throwable th2) {
                    th = th2;
                    r13.dispose();
                    r10.d();
                    r11.a(null);
                    r12.z();
                    throw th;
                }
            }
            r.b(obj);
            c5088h = new C5088h(g10);
            J0 j0C = C1699g.c(g10, null, null, new B(2, null), 3);
            a1 a1VarA = r12.a();
            y0 y0VarA = z0.a(Boolean.FALSE);
            u uVar = new u(g10, r12, r11);
            InterfaceC1721r0 interfaceC1721r1 = (InterfaceC1721r0) y10.invoke();
            InterfaceC1721r0 interfaceC1721r2 = (InterfaceC1721r0) g10.getCoroutineContext().get(InterfaceC1721r0.a.f13653a);
            if (interfaceC1721r2 != null) {
                interfaceC1721r2.G(new g(interfaceC1721r1, 6));
            }
            U0 u12 = new U0(g10.getCoroutineContext().plus(interfaceC1721r1).plus(uVar));
            A a13 = new A(u12, new C2700b(a1VarA));
            try {
                try {
                    w wVar = new w(a13, r12, r11, u12, g10, null);
                    a11 = a13;
                    u12 = u12;
                    try {
                        C1699g.c(g10, c5088h, null, wVar, 2);
                        abstractC5090j2 = abstractC5090j;
                        try {
                            context2 = context;
                            g11 = g10;
                            C1699g.c(g11, null, null, new x(u12, abstractC5090j2, y0VarA, context, a1VarA, g10, f10, null), 3);
                            y yVar = new y(2, null);
                            vVar2.f60115a = g11;
                            vVar2.f60116b = context2;
                            vVar2.f60117c = abstractC5090j2;
                            f11 = f10;
                            vVar2.f60118d = f11;
                            vVar2.f60119e = c5088h;
                            j10 = j0C;
                            try {
                                vVar2.f60120f = j10;
                                vVar2.f60121g = u12;
                                vVar2.f60122h = a11;
                                vVar2.f60124k = 1;
                                if (Q0.w(y0VarA, yVar, vVar2) != aVar) {
                                    u9 = u12;
                                    a10 = a11;
                                }
                                return aVar;
                            } catch (Throwable th3) {
                                th = th3;
                                r12 = u12;
                                r11 = j10;
                                r13 = a11;
                                r10 = c5088h;
                                r13.dispose();
                                r10.d();
                                r11.a(null);
                                r12.z();
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            j10 = j0C;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        j10 = j0C;
                        r12 = u12;
                        r11 = j10;
                        r13 = a11;
                        r10 = c5088h;
                        r13.dispose();
                        r10.d();
                        r11.a(null);
                        r12.z();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    a11 = a13;
                    u12 = u12;
                }
            } catch (Throwable th7) {
                th = th7;
                a11 = a13;
            }
            v vVar3 = new v(g11, f11, abstractC5090j2, c5088h);
            vVar2.f60115a = c5088h;
            vVar2.f60116b = j10;
            vVar2.f60117c = u9;
            vVar2.f60118d = a10;
            vVar2.f60119e = null;
            vVar2.f60120f = null;
            vVar2.f60121g = null;
            vVar2.f60122h = null;
            vVar2.f60124k = 2;
            if (abstractC5090j2.g(context2, vVar3, vVar2) != aVar) {
                u10 = u9;
                interfaceC1721r0 = j10;
                c5088h2 = c5088h;
                interfaceC7005w = a10;
                interfaceC7005w.dispose();
                c5088h2.d();
                interfaceC1721r0.a(null);
                u10.z();
                return Unit.f62964a;
            }
            return aVar;
        } catch (Throwable th8) {
            th = th8;
            r12 = u9;
            r11 = j10;
            r13 = a10;
            r10 = c5088h;
            r13.dispose();
            r10.d();
            r11.a(null);
            r12.z();
            throw th;
        }
    }
}
