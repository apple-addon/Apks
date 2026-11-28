package p984z0;

import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p108F.C1185L;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: z0.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", m24904f = "Recomposer.kt", m24905l = {598, 609}, m24906m = "invokeSuspend", m24907v = 1)
public final class C25562Y0 extends AbstractC18781i implements InterfaceC21238q<InterfaceC4052G, InterfaceC25596k0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public List f87886a;

    /* JADX INFO: renamed from: b */
    public List f87887b;

    /* JADX INFO: renamed from: c */
    public List f87888c;

    /* JADX INFO: renamed from: d */
    public C1185L f87889d;

    /* JADX INFO: renamed from: e */
    public C1185L f87890e;

    /* JADX INFO: renamed from: f */
    public C1185L f87891f;

    /* JADX INFO: renamed from: g */
    public Set f87892g;

    /* JADX INFO: renamed from: h */
    public C1185L f87893h;

    /* JADX INFO: renamed from: j */
    public int f87894j;

    /* JADX INFO: renamed from: k */
    public /* synthetic */ InterfaceC25596k0 f87895k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C25554U0 f87896l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25562Y0(C25554U0 c25554u0, Continuation<? super C25562Y0> continuation) {
        super(3, continuation);
        this.f87896l = c25554u0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0078 A[Catch: all -> 0x002c, LOOP:1: B:12:0x0042->B:22:0x0078, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001d, B:9:0x002f, B:12:0x0042, B:14:0x0053, B:16:0x005d, B:18:0x0063, B:19:0x0070, B:24:0x0083, B:27:0x0090, B:29:0x009b, B:31:0x00a5, B:33:0x00ab, B:34:0x00b5, B:37:0x00bd, B:38:0x00c0, B:41:0x00d0, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:48:0x00f8, B:51:0x0100, B:52:0x0103, B:22:0x0078), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd A[Catch: all -> 0x002c, LOOP:3: B:27:0x0090->B:37:0x00bd, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001d, B:9:0x002f, B:12:0x0042, B:14:0x0053, B:16:0x005d, B:18:0x0063, B:19:0x0070, B:24:0x0083, B:27:0x0090, B:29:0x009b, B:31:0x00a5, B:33:0x00ab, B:34:0x00b5, B:37:0x00bd, B:38:0x00c0, B:41:0x00d0, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:48:0x00f8, B:51:0x0100, B:52:0x0103, B:22:0x0078), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0100 A[Catch: all -> 0x002c, LOOP:5: B:41:0x00d0->B:51:0x0100, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:4:0x000d, B:6:0x001d, B:9:0x002f, B:12:0x0042, B:14:0x0053, B:16:0x005d, B:18:0x0063, B:19:0x0070, B:24:0x0083, B:27:0x0090, B:29:0x009b, B:31:0x00a5, B:33:0x00ab, B:34:0x00b5, B:37:0x00bd, B:38:0x00c0, B:41:0x00d0, B:43:0x00db, B:45:0x00e5, B:47:0x00eb, B:48:0x00f8, B:51:0x0100, B:52:0x0103, B:22:0x0078), top: B:57:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0083 A[EDGE_INSN: B:61:0x0083->B:24:0x0083 BREAK  A[LOOP:1: B:12:0x0042->B:22:0x0078], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[EDGE_INSN: B:66:0x00c0->B:38:0x00c0 BREAK  A[LOOP:3: B:27:0x0090->B:37:0x00bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0103 A[EDGE_INSN: B:71:0x0103->B:52:0x0103 BREAK  A[LOOP:5: B:41:0x00d0->B:51:0x0100], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m31757c(C25554U0 c25554u0, List<InterfaceC25536L> list, List<C25611p0> list2, List<InterfaceC25536L> list3, C1185L<InterfaceC25536L> c1185l, C1185L<InterfaceC25536L> c1185l2, C1185L<Object> c1185l3, C1185L<InterfaceC25536L> c1185l4) {
        char c10;
        long j10;
        long j11;
        synchronized (c25554u0.f87838d) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i10 = 0; i10 < size; i10++) {
                    InterfaceC25536L interfaceC25536L = list3.get(i10);
                    interfaceC25536L.mo31675y();
                    c25554u0.m31726O(interfaceC25536L);
                }
                list3.clear();
                Object[] objArr = c1185l.f3565b;
                long[] jArr = c1185l.f3564a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    j10 = 255;
                    while (true) {
                        long j12 = jArr[i11];
                        c10 = 7;
                        j11 = -9187201950435737472L;
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i11 != length) {
                                break;
                                break;
                            }
                            i11++;
                        } else {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j12 & 255) < 128) {
                                    InterfaceC25536L interfaceC25536L2 = (InterfaceC25536L) objArr[(i11 << 3) + i13];
                                    interfaceC25536L2.mo31675y();
                                    c25554u0.m31726O(interfaceC25536L2);
                                }
                                j12 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            } else if (i11 != length) {
                                break;
                            } else {
                                i11++;
                            }
                        }
                    }
                } else {
                    c10 = 7;
                    j10 = 255;
                    j11 = -9187201950435737472L;
                }
                c1185l.m2048e();
                Object[] objArr2 = c1185l2.f3565b;
                long[] jArr2 = c1185l2.f3564a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j13 = jArr2[i14];
                        if ((((~j13) << c10) & j13 & j11) == j11) {
                            if (i14 != length2) {
                                break;
                                break;
                            }
                            i14++;
                        } else {
                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                            for (int i16 = 0; i16 < i15; i16++) {
                                if ((j13 & j10) < 128) {
                                    ((InterfaceC25536L) objArr2[(i14 << 3) + i16]).mo31676z();
                                }
                                j13 >>= 8;
                            }
                            if (i15 != 8) {
                                break;
                            } else if (i14 != length2) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                    }
                }
                c1185l2.m2048e();
                c1185l3.m2048e();
                Object[] objArr3 = c1185l4.f3565b;
                long[] jArr3 = c1185l4.f3564a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i17 = 0;
                    while (true) {
                        long j14 = jArr3[i17];
                        if ((((~j14) << c10) & j14 & j11) == j11) {
                            if (i17 != length3) {
                                break;
                                break;
                            }
                            i17++;
                        } else {
                            int i18 = 8 - ((~(i17 - length3)) >>> 31);
                            for (int i19 = 0; i19 < i18; i19++) {
                                if ((j14 & j10) < 128) {
                                    InterfaceC25536L interfaceC25536L3 = (InterfaceC25536L) objArr3[(i17 << 3) + i19];
                                    interfaceC25536L3.mo31675y();
                                    c25554u0.m31726O(interfaceC25536L3);
                                }
                                j14 >>= 8;
                            }
                            if (i18 != 8) {
                                break;
                            } else if (i17 != length3) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                    }
                }
                c1185l4.m2048e();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m31758i(List<C25611p0> list, C25554U0 c25554u0) {
        list.clear();
        synchronized (c25554u0.f87838d) {
            try {
                ArrayList arrayList = c25554u0.f87846l;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    list.add((C25611p0) arrayList.get(i10));
                }
                c25554u0.f87846l.clear();
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4052G interfaceC4052G, InterfaceC25596k0 interfaceC25596k0, Continuation<? super Unit> continuation) {
        C25562Y0 c25562y0 = new C25562Y0(this.f87896l, continuation);
        c25562y0.f87895k = interfaceC25596k0;
        return c25562y0.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00a1 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:17:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:21:0x00df  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e1 A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #1 {, blocks: (B:19:0x00d9, B:22:0x00e1), top: B:69:0x00d9 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x0111  */
    /* JADX WARN: Code duplicated, block: B:43:0x013f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0200  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x013f -> B:44:0x0147). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x0200 -> B:12:0x009c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // gi.AbstractC18773a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p984z0.C25562Y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
