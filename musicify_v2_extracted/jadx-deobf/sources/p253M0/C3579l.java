package p253M0;

import bi.C10077p;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p108F.C1177D;
import p128Fj.AbstractC1462k;
import p149Gj.C1727r;
import p803oi.InterfaceC21237p;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: M0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3579l implements Iterable<Long>, InterfaceC21665a {

    /* JADX INFO: renamed from: e */
    public static final C3579l f12032e = new C3579l(null, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final long f12033a;

    /* JADX INFO: renamed from: b */
    public final long f12034b;

    /* JADX INFO: renamed from: c */
    public final long f12035c;

    /* JADX INFO: renamed from: d */
    public final long[] f12036d;

    /* JADX INFO: renamed from: M0.l$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", m24904f = "SnapshotIdSet.kt", m24905l = {C13449BR.isSelectAllChecked, 256, C13449BR.isUberHeader}, m24906m = "invokeSuspend", m24907v = 1)
    public static final class a extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super Long>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public long[] f12037a;

        /* JADX INFO: renamed from: b */
        public int f12038b;

        /* JADX INFO: renamed from: c */
        public int f12039c;

        /* JADX INFO: renamed from: d */
        public int f12040d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f12041e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C3579l.this.new a(continuation);
            aVar.f12041e = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super Long> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((a) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0085 -> B:19:0x0088). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:30:0x00b6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b3 -> B:30:0x00b6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00e3 -> B:42:0x00e4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e6 -> B:44:0x00e8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p253M0.C3579l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public C3579l(long[] jArr, long j10, long j11, long j12) {
        this.f12033a = j10;
        this.f12034b = j11;
        this.f12035c = j12;
        this.f12036d = jArr;
    }

    /* JADX INFO: renamed from: d */
    public final C3579l m5523d(C3579l c3579l) {
        long[] jArr;
        C3579l c3579lM5524e = this;
        C3579l c3579l2 = f12032e;
        if (c3579l == c3579l2) {
            return c3579lM5524e;
        }
        if (c3579lM5524e == c3579l2) {
            return c3579l2;
        }
        long j10 = c3579l.f12035c;
        long j11 = c3579lM5524e.f12035c;
        long[] jArr2 = c3579l.f12036d;
        long j12 = c3579l.f12034b;
        long j13 = c3579l.f12033a;
        if (j10 == j11 && jArr2 == (jArr = c3579lM5524e.f12036d)) {
            return new C3579l(jArr, (~j13) & c3579lM5524e.f12033a, c3579lM5524e.f12034b & (~j12), j11);
        }
        if (jArr2 != null) {
            for (long j14 : jArr2) {
                c3579lM5524e = c3579lM5524e.m5524e(j14);
            }
        }
        long j15 = 0;
        long j16 = c3579l.f12035c;
        if (j12 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j12) != 0) {
                    c3579lM5524e = c3579lM5524e.m5524e(((long) i10) + j16);
                }
            }
        }
        if (j13 != 0) {
            int i11 = 0;
            while (i11 < 64) {
                if (((1 << i11) & j13) != j15) {
                    c3579lM5524e = c3579lM5524e.m5524e(((long) i11) + j16 + ((long) 64));
                }
                i11++;
                j15 = 0;
            }
        }
        return c3579lM5524e;
    }

    /* JADX INFO: renamed from: e */
    public final C3579l m5524e(long j10) {
        long[] jArr;
        int iM2954d;
        long[] jArr2;
        long j11 = j10 - this.f12035c;
        long j12 = 0;
        if (C19981l.m26527i(j11, j12) >= 0 && C19981l.m26527i(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.f12034b;
            if ((j14 & j13) != 0) {
                return new C3579l(this.f12036d, this.f12033a, j14 & (~j13), this.f12035c);
            }
        } else if (C19981l.m26527i(j11, 64) >= 0 && C19981l.m26527i(j11, 128) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.f12033a;
            if ((j16 & j15) != 0) {
                return new C3579l(this.f12036d, j16 & (~j15), this.f12034b, this.f12035c);
            }
        } else if (C19981l.m26527i(j11, j12) < 0 && (jArr = this.f12036d) != null && (iM2954d = C1727r.m2954d(jArr, j10)) >= 0) {
            int length = jArr.length;
            int i10 = length - 1;
            if (i10 == 0) {
                jArr2 = null;
            } else {
                jArr2 = new long[i10];
                if (iM2954d > 0) {
                    C20236f0.m26728j(jArr, jArr2, 0, 0, iM2954d);
                }
                if (iM2954d < i10) {
                    C20236f0.m26728j(jArr, jArr2, iM2954d, iM2954d + 1, length);
                }
            }
            return new C3579l(jArr2, this.f12033a, this.f12034b, this.f12035c);
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5525f(long j10) {
        long[] jArr;
        long j11 = j10 - this.f12035c;
        long j12 = 0;
        if (C19981l.m26527i(j11, j12) >= 0 && C19981l.m26527i(j11, 64) < 0) {
            return ((1 << ((int) j11)) & this.f12034b) != 0;
        }
        if (C19981l.m26527i(j11, 64) < 0 || C19981l.m26527i(j11, 128) >= 0) {
            return C19981l.m26527i(j11, j12) <= 0 && (jArr = this.f12036d) != null && C1727r.m2954d(jArr, j10) >= 0;
        }
        return ((1 << (((int) j11) - 64)) & this.f12033a) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final C3579l m5526g(C3579l c3579l) {
        long j10;
        C3579l c3579lM5527q = this;
        C3579l c3579lM5527q2 = c3579l;
        C3579l c3579l2 = f12032e;
        if (c3579lM5527q2 == c3579l2) {
            return c3579lM5527q;
        }
        if (c3579lM5527q == c3579l2) {
            return c3579lM5527q2;
        }
        long j11 = c3579lM5527q2.f12035c;
        long j12 = c3579lM5527q.f12035c;
        long j13 = c3579lM5527q.f12034b;
        long j14 = c3579lM5527q.f12033a;
        long[] jArr = c3579lM5527q2.f12036d;
        long j15 = c3579lM5527q2.f12034b;
        long j16 = c3579lM5527q2.f12033a;
        if (j11 == j12) {
            long[] jArr2 = c3579lM5527q.f12036d;
            j10 = j13;
            if (jArr == jArr2) {
                return new C3579l(jArr2, j14 | j16, j15 | j10, j12);
            }
        } else {
            j10 = j13;
        }
        int i10 = 0;
        long[] jArr3 = c3579lM5527q.f12036d;
        if (jArr3 == null) {
            if (jArr3 != null) {
                for (long j17 : jArr3) {
                    c3579lM5527q2 = c3579lM5527q2.m5527q(j17);
                }
            }
            long j18 = c3579lM5527q.f12035c;
            if (j10 != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if (((1 << i11) & j10) != 0) {
                        c3579lM5527q2 = c3579lM5527q2.m5527q(((long) i11) + j18);
                    }
                }
            }
            if (j14 != 0) {
                while (i10 < 64) {
                    if (((1 << i10) & j14) != 0) {
                        c3579lM5527q2 = c3579lM5527q2.m5527q(((long) i10) + j18 + ((long) 64));
                    }
                    i10++;
                }
            }
            return c3579lM5527q2;
        }
        if (jArr != null) {
            for (long j19 : jArr) {
                c3579lM5527q = c3579lM5527q.m5527q(j19);
            }
        }
        long j20 = c3579lM5527q2.f12035c;
        if (j15 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j15) != 0) {
                    c3579lM5527q = c3579lM5527q.m5527q(((long) i12) + j20);
                }
            }
        }
        if (j16 != 0) {
            while (i10 < 64) {
                if (((1 << i10) & j16) != 0) {
                    c3579lM5527q = c3579lM5527q.m5527q(((long) i10) + j20 + ((long) 64));
                }
                i10++;
            }
        }
        return c3579lM5527q;
    }

    @Override // java.lang.Iterable
    public final Iterator<Long> iterator() {
        return C13019q.m16764l(new a(null));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX INFO: renamed from: q */
    public final C3579l m5527q(long j10) {
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13 = this.f12035c;
        long j14 = j10 - j13;
        long j15 = 0;
        int iM26527i = C19981l.m26527i(j14, j15);
        long j16 = this.f12034b;
        if (iM26527i < 0 || C19981l.m26527i(j14, 64) >= 0) {
            long j17 = 64;
            int iM26527i2 = C19981l.m26527i(j14, j17);
            long j18 = this.f12033a;
            if (iM26527i2 < 0 || C19981l.m26527i(j14, 128) >= 0) {
                long j19 = 128;
                int iM26527i3 = C19981l.m26527i(j14, j19);
                long[] jArr3 = this.f12036d;
                if (iM26527i3 < 0) {
                    if (jArr3 == null) {
                        return new C3579l(new long[]{j10}, this.f12033a, this.f12034b, this.f12035c);
                    }
                    int iM2954d = C1727r.m2954d(jArr3, j10);
                    if (iM2954d < 0) {
                        int i10 = -(iM2954d + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        C20236f0.m26728j(jArr3, jArr4, r15, r15, i10);
                        C20236f0.m26728j(jArr3, jArr4, 1 + i10, i10, length);
                        jArr4[i10] = j10;
                        return new C3579l(jArr4, this.f12033a, this.f12034b, this.f12035c);
                    }
                } else if (!m5525f(j10)) {
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j17) * j17;
                    boolean z10 = true;
                    if (C19981l.m26527i(j21, j15) < 0) {
                        j21 = (Long.MAX_VALUE - j19) + j20;
                    }
                    long j22 = j16;
                    long j23 = j18;
                    long j24 = j13;
                    C3578k c3578k = null;
                    while (true) {
                        if (C19981l.m26527i(j24, j21) >= 0) {
                            j11 = j24;
                            j12 = j22;
                            break;
                        }
                        if (j22 != 0) {
                            if (c3578k == null) {
                                c3578k = new C3578k(jArr3);
                            }
                            int i11 = 0;
                            while (i11 < 64) {
                                if ((j22 & (1 << i11)) != 0) {
                                    ((C1177D) c3578k.f12031a).m2008a(((long) i11) + j24);
                                }
                                i11++;
                                z10 = z10;
                            }
                        }
                        boolean z11 = z10;
                        if (j23 == 0) {
                            j11 = j21;
                            j12 = 0;
                            break;
                        }
                        j24 += j17;
                        z10 = z11;
                        j22 = j23;
                        j23 = 0;
                    }
                    if (c3578k == null) {
                        jArr = jArr3;
                    } else {
                        C1177D c1177d = (C1177D) c3578k.f12031a;
                        int i12 = c1177d.f3672b;
                        if (i12 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i12];
                            long[] jArr6 = c1177d.f3671a;
                            for (int i13 = r15; i13 < i12; i13++) {
                                jArr5[i13] = jArr6[i13];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 == null) {
                            jArr = jArr3;
                        } else {
                            jArr = jArr2;
                        }
                    }
                    return new C3579l(jArr, j23, j12, j11).m5527q(j10);
                }
            } else {
                long j25 = 1 << (((int) j14) - 64);
                if ((j18 & j25) == 0) {
                    return new C3579l(this.f12036d, j18 | j25, this.f12034b, this.f12035c);
                }
            }
        } else {
            long j26 = 1 << ((int) j14);
            if ((j16 & j26) == 0) {
                return new C3579l(this.f12036d, this.f12033a, j16 | j26, this.f12035c);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(this, 10));
        Iterator<Long> it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().longValue()));
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append((CharSequence) "");
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            i10++;
            if (i10 > 1) {
                sb3.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb3.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb3.append(((Character) obj).charValue());
            } else {
                sb3.append((CharSequence) obj.toString());
            }
        }
        sb3.append((CharSequence) "");
        sb2.append(sb3.toString());
        sb2.append(']');
        return sb2.toString();
    }
}
