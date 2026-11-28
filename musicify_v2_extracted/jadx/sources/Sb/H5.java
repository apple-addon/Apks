package Sb;

import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class H5 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f19547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A5 f19548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f19549c;

    public H5(float f10, A5 a10, float f11) {
        this.f19547a = f10;
        this.f19548b = a10;
        this.f19549c = f11;
    }

    public static final p252m1.Z a(List<? extends p252m1.Z> list, L5 l10) {
        for (p252m1.Z z10 : list) {
            if (p252m1.D.a(z10) == l10) {
                return z10;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 Layout, List<? extends p252m1.Z> measurables, final long j10) {
        final int i10;
        int iH;
        int iX0;
        boolean z10;
        p252m1.y0 y0VarZ;
        final int i11;
        int iMax;
        int iG;
        final int i12;
        int i13;
        final int i14;
        kotlin.jvm.internal.l.g(Layout, "$this$Layout");
        kotlin.jvm.internal.l.g(measurables, "measurables");
        long jA = O1.a.a(j10, 0, 0, 0, 0, 10);
        final p252m1.y0 y0VarZ2 = a(measurables, L5.Leading).z(jA);
        int iH2 = O1.a.h(j10) - y0VarZ2.f65019a;
        final p252m1.y0 y0VarZ3 = a(measurables, L5.Trailing).z(O1.a.a(jA, 0, iH2 < 0 ? 0 : iH2, 0, 0, 13));
        int iH3 = (O1.a.h(j10) - y0VarZ2.f65019a) - y0VarZ3.f65019a;
        int i15 = iH3 < 0 ? 0 : iH3;
        final p252m1.y0 y0VarZ4 = a(measurables, L5.Main).z(O1.a.a(jA, i15, i15, 0, 0, 12));
        int iX1 = Layout.x0(this.f19547a);
        A5.b bVar = A5.b.f19344a;
        A5 a10 = this.f19548b;
        if (kotlin.jvm.internal.l.c(a10, bVar)) {
            int i16 = y0VarZ2.f65019a;
            if (i16 != 0) {
                i10 = i16;
            }
            if (kotlin.jvm.internal.l.c(a10, A5.c.f19345a)) {
                y0VarZ = null;
            } else {
                iH = (O1.a.h(j10) - i10) - iX1;
                if (iH < 0) {
                    iH = 0;
                }
                p252m1.Z zA = a(measurables, L5.Divider);
                iX0 = Layout.x0(this.f19549c);
                if (iX0 < 1) {
                    iX0 = 1;
                }
                if (iH >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!((iX0 >= 0) & z10)) {
                    O1.i.a("width and height must be >= 0");
                }
                y0VarZ = zA.z(O1.b.h(iH, iH, iX0, iX0));
            }
            if (y0VarZ != null) {
                i11 = y0VarZ.f65020b;
            } else {
                i11 = 0;
            }
            iMax = Math.max(Math.max(y0VarZ2.f65020b, Math.max(y0VarZ4.f65020b, y0VarZ3.f65020b)) + i11, O1.a.i(j10));
            iG = O1.a.g(j10);
            if (iMax > iG) {
                i12 = iG;
            } else {
                i12 = iMax;
            }
            i13 = ((i12 - i11) - y0VarZ4.f65020b) / 2;
            if (i13 < 0) {
                i14 = 0;
            } else {
                i14 = i13;
            }
            final p252m1.y0 y0Var = y0VarZ;
            return Layout.G0(O1.a.h(j10), i12, p042bi.y.f36259a, new p308oi.l() { // from class: Sb.G5
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    int iIntValue;
                    m1.y0.a layout = (m1.y0.a) obj;
                    kotlin.jvm.internal.l.g(layout, "$this$layout");
                    C5461o c5461o = ExtensionsKt.f51081a;
                    p252m1.y0 y0Var2 = y0VarZ4;
                    int iH4 = y0Var2.h(c5461o);
                    p252m1.y0 y0Var3 = y0VarZ2;
                    int iH5 = y0Var3.h(c5461o);
                    int i17 = i14;
                    int i18 = i12;
                    Integer numValueOf = (iH4 == Integer.MIN_VALUE || iH5 == Integer.MIN_VALUE) ? null : Integer.valueOf(p425ui.j.h((iH4 + i17) - iH5, 0, Math.max(0, i18 - y0Var3.f65020b)));
                    int i19 = i11;
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = ((i18 - i19) - y0Var3.f65020b) / 2;
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                    }
                    m1.y0.a.k(layout, y0Var3, 0, iIntValue);
                    m1.y0.a.k(layout, y0Var2, y0Var3.f65019a, i17);
                    int iH6 = O1.a.h(j10);
                    p252m1.y0 y0Var4 = y0VarZ3;
                    int i20 = iH6 - y0Var4.f65019a;
                    int i21 = i18 - i19;
                    int i22 = (i21 - y0Var4.f65020b) / 2;
                    m1.y0.a.k(layout, y0Var4, i20, i22 >= 0 ? i22 : 0);
                    p252m1.y0 y0Var5 = y0Var;
                    if (y0Var5 != null) {
                        m1.y0.a.k(layout, y0Var5, i10, i21);
                    }
                    return Unit.f62964a;
                }
            });
        }
        if (!kotlin.jvm.internal.l.c(a10, A5.a.f19343a) && !kotlin.jvm.internal.l.c(a10, A5.c.f19345a)) {
            throw new p020ai.n();
        }
        i10 = iX1;
        if (kotlin.jvm.internal.l.c(a10, A5.c.f19345a)) {
            y0VarZ = null;
        } else {
            iH = (O1.a.h(j10) - i10) - iX1;
            if (iH < 0) {
                iH = 0;
            }
            p252m1.Z zA2 = a(measurables, L5.Divider);
            iX0 = Layout.x0(this.f19549c);
            if (iX0 < 1) {
                iX0 = 1;
            }
            if (iH >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!((iX0 >= 0) & z10)) {
                O1.i.a("width and height must be >= 0");
            }
            y0VarZ = zA2.z(O1.b.h(iH, iH, iX0, iX0));
        }
        if (y0VarZ != null) {
            i11 = y0VarZ.f65020b;
        } else {
            i11 = 0;
        }
        iMax = Math.max(Math.max(y0VarZ2.f65020b, Math.max(y0VarZ4.f65020b, y0VarZ3.f65020b)) + i11, O1.a.i(j10));
        iG = O1.a.g(j10);
        if (iMax > iG) {
            i12 = iG;
        } else {
            i12 = iMax;
        }
        i13 = ((i12 - i11) - y0VarZ4.f65020b) / 2;
        if (i13 < 0) {
            i14 = 0;
        } else {
            i14 = i13;
        }
        final p252m1.y0 y0Var2 = y0VarZ;
        return Layout.G0(O1.a.h(j10), i12, p042bi.y.f36259a, new p308oi.l() { // from class: Sb.G5
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                int iIntValue;
                m1.y0.a layout = (m1.y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                C5461o c5461o = ExtensionsKt.f51081a;
                p252m1.y0 y0Var3 = y0VarZ4;
                int iH4 = y0Var3.h(c5461o);
                p252m1.y0 y0Var4 = y0VarZ2;
                int iH5 = y0Var4.h(c5461o);
                int i17 = i14;
                int i18 = i12;
                Integer numValueOf = (iH4 == Integer.MIN_VALUE || iH5 == Integer.MIN_VALUE) ? null : Integer.valueOf(p425ui.j.h((iH4 + i17) - iH5, 0, Math.max(0, i18 - y0Var4.f65020b)));
                int i19 = i11;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = ((i18 - i19) - y0Var4.f65020b) / 2;
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                }
                m1.y0.a.k(layout, y0Var4, 0, iIntValue);
                m1.y0.a.k(layout, y0Var3, y0Var4.f65019a, i17);
                int iH6 = O1.a.h(j10);
                p252m1.y0 y0Var5 = y0VarZ3;
                int i20 = iH6 - y0Var5.f65019a;
                int i21 = i18 - i19;
                int i22 = (i21 - y0Var5.f65020b) / 2;
                m1.y0.a.k(layout, y0Var5, i20, i22 >= 0 ? i22 : 0);
                p252m1.y0 y0Var6 = y0Var2;
                if (y0Var6 != null) {
                    m1.y0.a.k(layout, y0Var6, i10, i21);
                }
                return Unit.f62964a;
            }
        });
    }
}
