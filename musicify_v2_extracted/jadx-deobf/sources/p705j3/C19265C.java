package p705j3;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.social.fragments.onboarding.C15207v;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p066D0.C0737g;
import p279N5.C3869Y;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p480X2.C7599b;
import p520Z2.C8102a1;
import p984z0.C25505A;
import p984z0.C25554U0;
import p984z0.InterfaceC25631w;

/* JADX INFO: renamed from: j3.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19265C {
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
    /* JADX INFO: renamed from: a */
    public static final Object m25618a(InterfaceC19269G interfaceC19269G, Context context, AbstractC19283j abstractC19283j, C19268F c19268f, C3869Y c3869y, AbstractC18775c abstractC18775c) throws Throwable {
        C19295v c19295v;
        ?? r10;
        C19281h c19281h;
        C25554U0 c25554u0;
        AbstractC19283j abstractC19283j2;
        C4059J0 c4059j0;
        Context context2;
        C19268F c19268f2;
        InterfaceC19269G interfaceC19269G2;
        C25554U0 c25554u1;
        InterfaceC4124r0 interfaceC4124r0;
        C19281h c19281h2;
        InterfaceC25631w interfaceC25631w;
        C25505A c25505a;
        C25505A c25505a2;
        int i10;
        ?? r11 = context;
        ?? r12 = abstractC19283j;
        if (abstractC18775c instanceof C19295v) {
            c19295v = (C19295v) abstractC18775c;
            i10 = c19295v.f61694k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                int i11 = i10 - Integer.MIN_VALUE;
                c19295v.f61694k = i11;
                r10 = i11;
            } else {
                c19295v = new C19295v(abstractC18775c);
                r10 = i10;
            }
        } else {
            c19295v = new C19295v(abstractC18775c);
            r10 = i10;
        }
        C19295v c19295v2 = c19295v;
        Object obj = c19295v2.f61693j;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r13 = c19295v2.f61694k;
        try {
            if (r13 != 0) {
                try {
                    if (r13 == 1) {
                        C25505A c25505a3 = c19295v2.f61692h;
                        C25554U0 c25554u2 = c19295v2.f61691g;
                        C4059J0 c4059j1 = c19295v2.f61690f;
                        C19281h c19281h3 = c19295v2.f61689e;
                        C19268F c19268f3 = (C19268F) c19295v2.f61688d;
                        AbstractC19283j abstractC19283j3 = (AbstractC19283j) c19295v2.f61687c;
                        Context context3 = (Context) c19295v2.f61686b;
                        InterfaceC19269G interfaceC19269G3 = (InterfaceC19269G) c19295v2.f61685a;
                        C8541r.m11034b(obj);
                        c19281h = c19281h3;
                        c25554u0 = c25554u2;
                        abstractC19283j2 = abstractC19283j3;
                        c4059j0 = c4059j1;
                        context2 = context3;
                        c19268f2 = c19268f3;
                        interfaceC19269G2 = interfaceC19269G3;
                        c25505a = c25505a3;
                    } else {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        InterfaceC25631w interfaceC25631w2 = (InterfaceC25631w) c19295v2.f61688d;
                        c25554u1 = (C25554U0) c19295v2.f61687c;
                        interfaceC4124r0 = (InterfaceC4124r0) c19295v2.f61686b;
                        c19281h2 = (C19281h) c19295v2.f61685a;
                        C8541r.m11034b(obj);
                        interfaceC25631w = interfaceC25631w2;
                    }
                    interfaceC25631w.dispose();
                    c19281h2.m25627d();
                    interfaceC4124r0.mo6132a(null);
                    c25554u1.m31747z();
                    return Unit.f64582a;
                } catch (Throwable th2) {
                    th = th2;
                    r13.dispose();
                    r10.m25627d();
                    r11.mo6132a(null);
                    r12.m31747z();
                    throw th;
                }
            }
            C8541r.m11034b(obj);
            c19281h = new C19281h(interfaceC19269G);
            C4059J0 c4059j0M6221c = C4101g.m6221c(interfaceC19269G, null, null, new C19264B(2, null), 3);
            C8102a1 c8102a1Mo10660a = r12.mo10660a();
            C4901y0 c4901y0M7132a = C4903z0.m7132a(Boolean.FALSE);
            C19294u c19294u = new C19294u(interfaceC19269G, r12, r11);
            InterfaceC4124r0 interfaceC4124r1 = (InterfaceC4124r0) c3869y.invoke();
            InterfaceC4124r0 interfaceC4124r2 = (InterfaceC4124r0) interfaceC19269G.getCoroutineContext().get(InterfaceC4124r0.a.f13827a);
            if (interfaceC4124r2 != null) {
                interfaceC4124r2.mo6129G(new C0737g(interfaceC4124r1, 6));
            }
            C25554U0 c25554u3 = new C25554U0(interfaceC19269G.getCoroutineContext().plus(interfaceC4124r1).plus(c19294u));
            C25505A c25505a4 = new C25505A(c25554u3, new C7599b(c8102a1Mo10660a));
            try {
                try {
                    C19296w c19296w = new C19296w(c25505a4, r12, r11, c25554u3, interfaceC19269G, null);
                    c25505a2 = c25505a4;
                    c25554u3 = c25554u3;
                    try {
                        C4101g.m6221c(interfaceC19269G, c19281h, null, c19296w, 2);
                        abstractC19283j2 = abstractC19283j;
                        try {
                            context2 = context;
                            interfaceC19269G2 = interfaceC19269G;
                            C4101g.m6221c(interfaceC19269G2, null, null, new C19297x(c25554u3, abstractC19283j2, c4901y0M7132a, context, c8102a1Mo10660a, interfaceC19269G, c19268f, null), 3);
                            C19298y c19298y = new C19298y(2, null);
                            c19295v2.f61685a = interfaceC19269G2;
                            c19295v2.f61686b = context2;
                            c19295v2.f61687c = abstractC19283j2;
                            c19268f2 = c19268f;
                            c19295v2.f61688d = c19268f2;
                            c19295v2.f61689e = c19281h;
                            c4059j0 = c4059j0M6221c;
                            try {
                                c19295v2.f61690f = c4059j0;
                                c19295v2.f61691g = c25554u3;
                                c19295v2.f61692h = c25505a2;
                                c19295v2.f61694k = 1;
                                if (C12947Q0.m16693w(c4901y0M7132a, c19298y, c19295v2) != enumC18475a) {
                                    c25554u0 = c25554u3;
                                    c25505a = c25505a2;
                                }
                                return enumC18475a;
                            } catch (Throwable th3) {
                                th = th3;
                                r12 = c25554u3;
                                r11 = c4059j0;
                                r13 = c25505a2;
                                r10 = c19281h;
                                r13.dispose();
                                r10.m25627d();
                                r11.mo6132a(null);
                                r12.m31747z();
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c4059j0 = c4059j0M6221c;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        c4059j0 = c4059j0M6221c;
                        r12 = c25554u3;
                        r11 = c4059j0;
                        r13 = c25505a2;
                        r10 = c19281h;
                        r13.dispose();
                        r10.m25627d();
                        r11.mo6132a(null);
                        r12.m31747z();
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    c25505a2 = c25505a4;
                    c25554u3 = c25554u3;
                }
            } catch (Throwable th7) {
                th = th7;
                c25505a2 = c25505a4;
            }
            C15207v c15207v = new C15207v(interfaceC19269G2, c19268f2, abstractC19283j2, c19281h);
            c19295v2.f61685a = c19281h;
            c19295v2.f61686b = c4059j0;
            c19295v2.f61687c = c25554u0;
            c19295v2.f61688d = c25505a;
            c19295v2.f61689e = null;
            c19295v2.f61690f = null;
            c19295v2.f61691g = null;
            c19295v2.f61692h = null;
            c19295v2.f61694k = 2;
            if (abstractC19283j2.m25629g(context2, c15207v, c19295v2) != enumC18475a) {
                c25554u1 = c25554u0;
                interfaceC4124r0 = c4059j0;
                c19281h2 = c19281h;
                interfaceC25631w = c25505a;
                interfaceC25631w.dispose();
                c19281h2.m25627d();
                interfaceC4124r0.mo6132a(null);
                c25554u1.m31747z();
                return Unit.f64582a;
            }
            return enumC18475a;
        } catch (Throwable th8) {
            th = th8;
            r12 = c25554u0;
            r11 = c4059j0;
            r13 = c25505a;
            r10 = c19281h;
            r13.dispose();
            r10.m25627d();
            r11.mo6132a(null);
            r12.m31747z();
            throw th;
        }
    }
}
