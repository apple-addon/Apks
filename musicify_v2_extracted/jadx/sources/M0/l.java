package M0;

import F.D;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable<Long>, p328pi.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f11892e = new l(null, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f11896d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", l = {BR.isSelectAllChecked, 256, BR.isUberHeader}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<Fj.k<? super Long>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long[] f11897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f11900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f11901e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = l.this.new a(continuation);
            aVar.f11901e = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(Fj.k<? super Long> kVar, Continuation<? super Unit> continuation) {
            return ((a) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 237
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: M0.l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public l(long[] jArr, long j10, long j11, long j12) {
        this.f11893a = j10;
        this.f11894b = j11;
        this.f11895c = j12;
        this.f11896d = jArr;
    }

    public final l d(l lVar) {
        long[] jArr;
        l lVarE = this;
        l lVar2 = f11892e;
        if (lVar == lVar2) {
            return lVarE;
        }
        if (lVarE == lVar2) {
            return lVar2;
        }
        long j10 = lVar.f11895c;
        long j11 = lVarE.f11895c;
        long[] jArr2 = lVar.f11896d;
        long j12 = lVar.f11894b;
        long j13 = lVar.f11893a;
        if (j10 == j11 && jArr2 == (jArr = lVarE.f11896d)) {
            return new l(jArr, (~j13) & lVarE.f11893a, lVarE.f11894b & (~j12), j11);
        }
        if (jArr2 != null) {
            for (long j14 : jArr2) {
                lVarE = lVarE.e(j14);
            }
        }
        long j15 = 0;
        long j16 = lVar.f11895c;
        if (j12 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j12) != 0) {
                    lVarE = lVarE.e(((long) i10) + j16);
                }
            }
        }
        if (j13 != 0) {
            int i11 = 0;
            while (i11 < 64) {
                if (((1 << i11) & j13) != j15) {
                    lVarE = lVarE.e(((long) i11) + j16 + ((long) 64));
                }
                i11++;
                j15 = 0;
            }
        }
        return lVarE;
    }

    public final l e(long j10) {
        long[] jArr;
        int iD;
        long[] jArr2;
        long j11 = j10 - this.f11895c;
        long j12 = 0;
        if (kotlin.jvm.internal.l.i(j11, j12) >= 0 && kotlin.jvm.internal.l.i(j11, 64) < 0) {
            long j13 = 1 << ((int) j11);
            long j14 = this.f11894b;
            if ((j14 & j13) != 0) {
                return new l(this.f11896d, this.f11893a, j14 & (~j13), this.f11895c);
            }
        } else if (kotlin.jvm.internal.l.i(j11, 64) >= 0 && kotlin.jvm.internal.l.i(j11, 128) < 0) {
            long j15 = 1 << (((int) j11) - 64);
            long j16 = this.f11893a;
            if ((j16 & j15) != 0) {
                return new l(this.f11896d, j16 & (~j15), this.f11894b, this.f11895c);
            }
        } else if (kotlin.jvm.internal.l.i(j11, j12) < 0 && (jArr = this.f11896d) != null && (iD = Gj.r.d(jArr, j10)) >= 0) {
            int length = jArr.length;
            int i10 = length - 1;
            if (i10 == 0) {
                jArr2 = null;
            } else {
                jArr2 = new long[i10];
                if (iD > 0) {
                    C5335f0.j(jArr, jArr2, 0, 0, iD);
                }
                if (iD < i10) {
                    C5335f0.j(jArr, jArr2, iD, iD + 1, length);
                }
            }
            return new l(jArr2, this.f11893a, this.f11894b, this.f11895c);
        }
        return this;
    }

    public final boolean f(long j10) {
        long[] jArr;
        long j11 = j10 - this.f11895c;
        long j12 = 0;
        if (kotlin.jvm.internal.l.i(j11, j12) >= 0 && kotlin.jvm.internal.l.i(j11, 64) < 0) {
            return ((1 << ((int) j11)) & this.f11894b) != 0;
        }
        if (kotlin.jvm.internal.l.i(j11, 64) < 0 || kotlin.jvm.internal.l.i(j11, 128) >= 0) {
            return kotlin.jvm.internal.l.i(j11, j12) <= 0 && (jArr = this.f11896d) != null && Gj.r.d(jArr, j10) >= 0;
        }
        return ((1 << (((int) j11) - 64)) & this.f11893a) != 0;
    }

    public final l g(l lVar) {
        long j10;
        l lVarQ = this;
        l lVarQ2 = lVar;
        l lVar2 = f11892e;
        if (lVarQ2 == lVar2) {
            return lVarQ;
        }
        if (lVarQ == lVar2) {
            return lVarQ2;
        }
        long j11 = lVarQ2.f11895c;
        long j12 = lVarQ.f11895c;
        long j13 = lVarQ.f11894b;
        long j14 = lVarQ.f11893a;
        long[] jArr = lVarQ2.f11896d;
        long j15 = lVarQ2.f11894b;
        long j16 = lVarQ2.f11893a;
        if (j11 == j12) {
            long[] jArr2 = lVarQ.f11896d;
            j10 = j13;
            if (jArr == jArr2) {
                return new l(jArr2, j14 | j16, j15 | j10, j12);
            }
        } else {
            j10 = j13;
        }
        int i10 = 0;
        long[] jArr3 = lVarQ.f11896d;
        if (jArr3 == null) {
            if (jArr3 != null) {
                for (long j17 : jArr3) {
                    lVarQ2 = lVarQ2.q(j17);
                }
            }
            long j18 = lVarQ.f11895c;
            if (j10 != 0) {
                for (int i11 = 0; i11 < 64; i11++) {
                    if (((1 << i11) & j10) != 0) {
                        lVarQ2 = lVarQ2.q(((long) i11) + j18);
                    }
                }
            }
            if (j14 != 0) {
                while (i10 < 64) {
                    if (((1 << i10) & j14) != 0) {
                        lVarQ2 = lVarQ2.q(((long) i10) + j18 + ((long) 64));
                    }
                    i10++;
                }
            }
            return lVarQ2;
        }
        if (jArr != null) {
            for (long j19 : jArr) {
                lVarQ = lVarQ.q(j19);
            }
        }
        long j20 = lVarQ2.f11895c;
        if (j15 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j15) != 0) {
                    lVarQ = lVarQ.q(((long) i12) + j20);
                }
            }
        }
        if (j16 != 0) {
            while (i10 < 64) {
                if (((1 << i10) & j16) != 0) {
                    lVarQ = lVarQ.q(((long) i10) + j20 + ((long) 64));
                }
                i10++;
            }
        }
        return lVarQ;
    }

    @Override // java.lang.Iterable
    public final Iterator<Long> iterator() {
        return com.apple.android.music.library3.librarypin.q.l(new a(null));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    public final l q(long j10) {
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13 = this.f11895c;
        long j14 = j10 - j13;
        long j15 = 0;
        int i10 = kotlin.jvm.internal.l.i(j14, j15);
        long j16 = this.f11894b;
        if (i10 < 0 || kotlin.jvm.internal.l.i(j14, 64) >= 0) {
            long j17 = 64;
            int i11 = kotlin.jvm.internal.l.i(j14, j17);
            long j18 = this.f11893a;
            if (i11 < 0 || kotlin.jvm.internal.l.i(j14, 128) >= 0) {
                long j19 = 128;
                int i12 = kotlin.jvm.internal.l.i(j14, j19);
                long[] jArr3 = this.f11896d;
                if (i12 < 0) {
                    if (jArr3 == null) {
                        return new l(new long[]{j10}, this.f11893a, this.f11894b, this.f11895c);
                    }
                    int iD = Gj.r.d(jArr3, j10);
                    if (iD < 0) {
                        int i13 = -(iD + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        C5335f0.j(jArr3, jArr4, r15, r15, i13);
                        C5335f0.j(jArr3, jArr4, 1 + i13, i13, length);
                        jArr4[i13] = j10;
                        return new l(jArr4, this.f11893a, this.f11894b, this.f11895c);
                    }
                } else if (!f(j10)) {
                    long j20 = 1;
                    long j21 = ((j10 + j20) / j17) * j17;
                    boolean z10 = true;
                    if (kotlin.jvm.internal.l.i(j21, j15) < 0) {
                        j21 = (Long.MAX_VALUE - j19) + j20;
                    }
                    long j22 = j16;
                    long j23 = j18;
                    long j24 = j13;
                    k kVar = null;
                    while (true) {
                        if (kotlin.jvm.internal.l.i(j24, j21) >= 0) {
                            j11 = j24;
                            j12 = j22;
                            break;
                        }
                        if (j22 != 0) {
                            if (kVar == null) {
                                kVar = new k(jArr3);
                            }
                            int i14 = 0;
                            while (i14 < 64) {
                                if ((j22 & (1 << i14)) != 0) {
                                    ((D) kVar.f11891a).a(((long) i14) + j24);
                                }
                                i14++;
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
                    if (kVar == null) {
                        jArr = jArr3;
                    } else {
                        D d10 = (D) kVar.f11891a;
                        int i15 = d10.f3662b;
                        if (i15 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i15];
                            long[] jArr6 = d10.f3661a;
                            for (int i16 = r15; i16 < i15; i16++) {
                                jArr5[i16] = jArr6[i16];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 == null) {
                            jArr = jArr3;
                        } else {
                            jArr = jArr2;
                        }
                    }
                    return new l(jArr, j23, j12, j11).q(j10);
                }
            } else {
                long j25 = 1 << (((int) j14) - 64);
                if ((j18 & j25) == 0) {
                    return new l(this.f11896d, j18 | j25, this.f11894b, this.f11895c);
                }
            }
        } else {
            long j26 = 1 << ((int) j14);
            if ((j16 & j26) == 0) {
                return new l(this.f11896d, this.f11893a, j16 | j26, this.f11895c);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(" [");
        ArrayList arrayList = new ArrayList(p042bi.p.A(this, 10));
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
