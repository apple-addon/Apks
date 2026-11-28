package Q0;

import F.AbstractC1103k;
import F.B;
import F.C1104l;
import F.K;
import J3.C1336f;
import J3.N;
import J4.RunnableC1379c;
import Pj.k;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import androidx.lifecycle.InterfaceC2910h;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p042bi.v;
import p291o1.AbstractC5558d0;
import p308oi.l;
import p308oi.p;
import p312p1.X0;
import p312p1.Y0;
import p447w1.A;
import p447w1.C;
import p447w1.C6546a;
import p447w1.C6557l;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.D;
import p447w1.r;
import p447w1.y;
import p507z1.C7015c;
import p507z1.P;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC2910h, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f15584H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final RunnableC1379c f15585L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f15586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.platform.a.d f15587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q0.f f15588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f15589d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15590e = 100;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EnumC0163a f15591f = EnumC0163a.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15592g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pj.c f15593h = k.a(1, 6, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Handler f15594j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B f15595k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final B<X0> f15596x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public X0 f15597y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Q0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0163a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0163a[] $VALUES;
        public static final EnumC0163a SHOW_ORIGINAL;
        public static final EnumC0163a SHOW_TRANSLATED;

        static {
            EnumC0163a enumC0163a = new EnumC0163a("SHOW_ORIGINAL", 0);
            SHOW_ORIGINAL = enumC0163a;
            EnumC0163a enumC0163a2 = new EnumC0163a("SHOW_TRANSLATED", 1);
            SHOW_TRANSLATED = enumC0163a2;
            EnumC0163a[] enumC0163aArr = {enumC0163a, enumC0163a2};
            $VALUES = enumC0163aArr;
            $ENTRIES = C4609h0.e(enumC0163aArr);
        }

        public EnumC0163a() {
            throw null;
        }

        public static EnumC0163a valueOf(String str) {
            return (EnumC0163a) Enum.valueOf(EnumC0163a.class, str);
        }

        public static EnumC0163a[] values() {
            return (EnumC0163a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static void a(a aVar, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            A aB;
            y yVar;
            l lVar;
            int size = longSparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                long jKeyAt = longSparseArray.keyAt(i10);
                ViewTranslationResponse viewTranslationResponseC = N.c(longSparseArray.get(jKeyAt));
                if (viewTranslationResponseC != null && (value = viewTranslationResponseC.getValue("android:text")) != null && (text = value.getText()) != null && (aB = aVar.d().b((int) jKeyAt)) != null && (yVar = aB.f80043a) != null) {
                    C6546a c6546a = (C6546a) r.a(yVar.f80189d, C6561p.l);
                    if (c6546a != null && (lVar = (l) c6546a.f80128b) != null) {
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15598a;

        static {
            int[] iArr = new int[Q0.e.values().length];
            try {
                iArr[Q0.e.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q0.e.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15598a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements l<y, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f15599a = new d(1);

        @Override // p308oi.l
        public final Boolean invoke(y yVar) {
            C6562q c6562qK = yVar.k();
            return Boolean.valueOf(c6562qK.f80178a.b(D.f80050A));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p<Integer, y, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ X0 f15600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f15601b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(X0 x10, a aVar) {
            super(2);
            this.f15600a = x10;
            this.f15601b = aVar;
        }

        @Override // p308oi.p
        public final Unit invoke(Integer num, y yVar) {
            int iIntValue = num.intValue();
            y yVar2 = yVar;
            if (!this.f15600a.f67871b.a(yVar2.f80192g)) {
                a aVar = this.f15601b;
                aVar.h(iIntValue, yVar2);
                aVar.f15593h.e(Unit.f62964a);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p<Integer, y, Unit> {
        public f() {
            super(2);
        }

        @Override // p308oi.p
        public final Unit invoke(Integer num, y yVar) {
            a.this.h(num.intValue(), yVar);
            return Unit.f62964a;
        }
    }

    public a(androidx.compose.ui.platform.a aVar, androidx.compose.ui.platform.a.d dVar) {
        this.f15586a = aVar;
        this.f15587b = dVar;
        B b10 = C1104l.f3644a;
        kotlin.jvm.internal.l.e(b10, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f15595k = b10;
        this.f15596x = new B<>();
        y yVarA = aVar.getSemanticsOwner().a();
        kotlin.jvm.internal.l.e(b10, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f15597y = new X0(yVarA, b10);
        this.f15585L = new RunnableC1379c(this, 2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047 A[PHI: r2
      0x0047: PHI (r2v3 Pj.j) = (r2v1 Pj.j), (r2v2 Pj.j), (r2v5 Pj.j) binds: [B:16:0x003a, B:29:0x007d, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052 A[PHI: r2 r8
      0x0052: PHI (r2v2 Pj.j) = (r2v3 Pj.j), (r2v4 Pj.j) binds: [B:18:0x004f, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r8v3 java.lang.Object) = (r8v10 java.lang.Object), (r8v1 java.lang.Object) binds: [B:18:0x004f, B:15:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007d -> B:17:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(p150gi.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof Q0.c
            if (r0 == 0) goto L13
            r0 = r8
            Q0.c r0 = (Q0.c) r0
            int r1 = r0.f15606d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15606d = r1
            goto L18
        L13:
            Q0.c r0 = new Q0.c
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f15604b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15606d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Pj.j r2 = r0.f15603a
            p020ai.r.b(r8)
            goto L47
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            Pj.j r2 = r0.f15603a
            p020ai.r.b(r8)
            goto L52
        L3a:
            p020ai.r.b(r8)
            Pj.c r8 = r7.f15593h
            r8.getClass()
            Pj.c$a r2 = new Pj.c$a
            r2.<init>()
        L47:
            r0.f15603a = r2
            r0.f15606d = r4
            java.lang.Object r8 = r2.a(r0)
            if (r8 != r1) goto L52
            goto L7f
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            r2.next()
            boolean r8 = r7.e()
            if (r8 == 0) goto L66
            r7.f()
        L66:
            boolean r8 = r7.f15584H
            if (r8 != 0) goto L73
            r7.f15584H = r4
            android.os.Handler r8 = r7.f15594j
            J4.c r5 = r7.f15585L
            r8.post(r5)
        L73:
            r0.f15603a = r2
            r0.f15606d = r3
            long r5 = r7.f15590e
            java.lang.Object r8 = Nj.S.b(r5, r0)
            if (r8 != r1) goto L47
        L7f:
            return r1
        L80:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Q0.a.a(gi.c):java.lang.Object");
    }

    public final void b(AbstractC1103k<A> abstractC1103k) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        int i11;
        long[] jArr3;
        X0 x10;
        int i12;
        String str;
        long j12;
        String str2;
        AbstractC1103k<A> abstractC1103k2 = abstractC1103k;
        int[] iArr3 = abstractC1103k2.f3640b;
        long[] jArr4 = abstractC1103k2.f3639a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i13 = 0;
        while (true) {
            long j13 = jArr4[i13];
            char c11 = 7;
            long j14 = -9187201950435737472L;
            if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8;
                int i15 = 8 - ((~(i13 - length)) >>> 31);
                int i16 = 0;
                while (i16 < i15) {
                    if ((j13 & 255) < 128) {
                        int i17 = iArr3[(i13 << 3) + i16];
                        c10 = c11;
                        X0 x0B = this.f15596x.b(i17);
                        A aB = abstractC1103k2.b(i17);
                        y yVar = aB != null ? aB.f80043a : null;
                        if (yVar == null) {
                            throw C1336f.a("no value for specified key");
                        }
                        j11 = j14;
                        C6562q c6562q = yVar.f80189d;
                        String str3 = "Invalid content capture ID";
                        int i18 = yVar.f80192g;
                        K<p447w1.K<?>, Object> k10 = c6562q.f80178a;
                        if (x0B != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j10 = j13;
                            i10 = i16;
                            Object[] objArr = k10.f3548b;
                            long[] jArr5 = k10.f3547a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i19 = 0;
                                while (true) {
                                    long j15 = jArr5[i19];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j15) << c10) & j15 & j11) != j11) {
                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                        int i21 = 0;
                                        while (i21 < i20) {
                                            if ((j15 & 255) < 128) {
                                                p447w1.K k11 = (p447w1.K) objArr2[(i19 << 3) + i21];
                                                i12 = i21;
                                                p447w1.K<List<C7015c>> k12 = D.f80051B;
                                                if (kotlin.jvm.internal.l.c(k11, k12)) {
                                                    List list = (List) r.a(x0B.f67870a, k12);
                                                    C7015c c7015c = list != null ? (C7015c) v.d0(list) : null;
                                                    List list2 = (List) r.a(c6562q, k12);
                                                    C7015c c7015c2 = list2 != null ? (C7015c) v.d0(list2) : null;
                                                    if (!kotlin.jvm.internal.l.c(c7015c, c7015c2)) {
                                                        String strValueOf = String.valueOf(c7015c2);
                                                        Q0.f fVar = this.f15588c;
                                                        if (fVar != null) {
                                                            AutofillId autofillIdE = fVar.e(i18);
                                                            if (autofillIdE == null) {
                                                                throw C1336f.a("Invalid content capture ID");
                                                            }
                                                            fVar.c(autofillIdE, strValueOf);
                                                        }
                                                    }
                                                }
                                                j15 >>= 8;
                                                i21 = i12 + 1;
                                                x0B = x0B;
                                                jArr6 = jArr6;
                                            } else {
                                                i12 = i21;
                                            }
                                            j15 >>= 8;
                                            i21 = i12 + 1;
                                            x0B = x0B;
                                            jArr6 = jArr6;
                                        }
                                        jArr3 = jArr6;
                                        x10 = x0B;
                                        if (i20 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        x10 = x0B;
                                    }
                                    if (i19 == length2) {
                                        break;
                                    }
                                    i19++;
                                    objArr = objArr2;
                                    x0B = x10;
                                    jArr5 = jArr3;
                                }
                            }
                        } else {
                            Object[] objArr3 = k10.f3548b;
                            long[] jArr7 = k10.f3547a;
                            int i22 = i14;
                            int length3 = jArr7.length - 2;
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j16 = jArr7[i23];
                                    j10 = j13;
                                    if ((((~j16) << c10) & j16 & j11) != j11) {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        int i25 = 0;
                                        while (i25 < i24) {
                                            if ((j16 & 255) < 128) {
                                                j12 = j16;
                                                p447w1.K k13 = (p447w1.K) objArr3[(i23 << 3) + i25];
                                                p447w1.K<List<C7015c>> k14 = D.f80051B;
                                                if (kotlin.jvm.internal.l.c(k13, k14)) {
                                                    List list3 = (List) r.a(c6562q, k14);
                                                    String strValueOf2 = String.valueOf(list3 != null ? (C7015c) v.d0(list3) : null);
                                                    Q0.f fVar2 = this.f15588c;
                                                    if (fVar2 != null) {
                                                        str2 = str3;
                                                        AutofillId autofillIdE2 = fVar2.e(i18);
                                                        if (autofillIdE2 == null) {
                                                            throw C1336f.a(str2);
                                                        }
                                                        fVar2.c(autofillIdE2, strValueOf2);
                                                    }
                                                }
                                                j16 = j12 >> i22;
                                                i25++;
                                                i16 = i16;
                                                str3 = str2;
                                            } else {
                                                j12 = j16;
                                            }
                                            str2 = str3;
                                            j16 = j12 >> i22;
                                            i25++;
                                            i16 = i16;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        i10 = i16;
                                        if (i24 != i22) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                        i10 = i16;
                                    }
                                    if (i23 == length3) {
                                        break;
                                    }
                                    i23++;
                                    j13 = j10;
                                    i16 = i10;
                                    str3 = str;
                                    i22 = 8;
                                }
                            } else {
                                j10 = j13;
                                i10 = i16;
                            }
                        }
                        i11 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j10 = j13;
                        c10 = c11;
                        j11 = j14;
                        i10 = i16;
                        i11 = i14;
                    }
                    j13 = j10 >> i11;
                    i16 = i10 + 1;
                    abstractC1103k2 = abstractC1103k;
                    i14 = i11;
                    c11 = c10;
                    j14 = j11;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i15 != i14) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i13 == length) {
                return;
            }
            i13++;
            abstractC1103k2 = abstractC1103k;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    public final void c(y yVar, p<? super Integer, ? super y, Unit> pVar) {
        yVar.getClass();
        List listJ = y.j(4, yVar);
        int size = listJ.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = listJ.get(i11);
            if (d().a(((y) obj).f80192g)) {
                pVar.invoke(Integer.valueOf(i10), obj);
                i10++;
            }
        }
    }

    public final AbstractC1103k<A> d() {
        if (this.f15592g) {
            this.f15592g = false;
            this.f15595k = C.a(this.f15586a.getSemanticsOwner(), d.f15599a);
            this.l = System.currentTimeMillis();
        }
        return this.f15595k;
    }

    public final boolean e() {
        return this.f15588c != null;
    }

    public final void f() {
        Q0.f fVar = this.f15588c;
        if (fVar == null) {
            return;
        }
        ArrayList arrayList = this.f15589d;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q0.d dVar = (Q0.d) arrayList.get(i10);
            int i11 = c.f15598a[dVar.f15609c.ordinal()];
            if (i11 == 1) {
                p372s1.b bVar = dVar.f15610d;
                if (bVar != null) {
                    fVar.d(bVar.f75174a);
                }
            } else {
                if (i11 != 2) {
                    throw new p020ai.n();
                }
                AutofillId autofillIdE = fVar.e(dVar.f15607a);
                if (autofillIdE != null) {
                    fVar.b(autofillIdE);
                }
            }
        }
        fVar.flush();
        arrayList.clear();
    }

    public final void g(y yVar, X0 x10) {
        c(yVar, new e(x10, this));
        List listJ = y.j(4, yVar);
        int size = listJ.size();
        for (int i10 = 0; i10 < size; i10++) {
            y yVar2 = (y) listJ.get(i10);
            if (d().a(yVar2.f80192g)) {
                B<X0> b10 = this.f15596x;
                int i11 = yVar2.f80192g;
                if (b10.a(i11)) {
                    X0 x0B = b10.b(i11);
                    if (x0B == null) {
                        throw C1336f.a("node not present in pruned tree before this change");
                    }
                    g(yVar2, x0B);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    public final void h(int i10, y yVar) {
        C6546a c6546a;
        l lVar;
        U0.d dVarA;
        p372s1.b bVar;
        String strD;
        l lVar2;
        if (e()) {
            C6562q c6562q = yVar.f80189d;
            Boolean bool = (Boolean) r.a(c6562q, D.f80053D);
            if (this.f15591f == EnumC0163a.SHOW_ORIGINAL && kotlin.jvm.internal.l.c(bool, Boolean.TRUE)) {
                C6546a c6546a2 = (C6546a) r.a(c6562q, C6561p.f80164m);
                if (c6546a2 != null && (lVar2 = (l) c6546a2.f80128b) != null) {
                }
            } else if (this.f15591f == EnumC0163a.SHOW_TRANSLATED && kotlin.jvm.internal.l.c(bool, Boolean.FALSE) && (c6546a = (C6546a) r.a(c6562q, C6561p.f80164m)) != null && (lVar = (l) c6546a.f80128b) != null) {
            }
            Q0.f fVar = this.f15588c;
            if (fVar == null) {
                bVar = null;
            } else {
                AutofillId autofillId = this.f15586a.getAutofillId();
                y yVarL = yVar.l();
                if (yVarL == null || (autofillId = fVar.e(yVarL.f80192g)) != null) {
                    int i11 = yVar.f80192g;
                    p372s1.b bVarA = fVar.a(autofillId, i11);
                    p447w1.K<Unit> k10 = D.f80060K;
                    C6562q c6562q2 = yVar.f80189d;
                    if (c6562q2.f80178a.b(k10)) {
                        bVar = null;
                    } else {
                        ViewStructure viewStructure = bVarA.f75174a;
                        Bundle extras = viewStructure.getExtras();
                        if (extras != null) {
                            extras.putLong("android.view.contentcapture.EventTimestamp", this.l);
                            extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i10);
                        }
                        String str = (String) r.a(c6562q2, D.f80089z);
                        if (str != null) {
                            viewStructure.setId(i11, null, null, str);
                        }
                        if (((Boolean) r.a(c6562q2, D.f80077m)) != null) {
                            viewStructure.setClassName("android.widget.ViewGroup");
                        }
                        List list = (List) r.a(c6562q2, D.f80051B);
                        if (list != null) {
                            viewStructure.setClassName("android.widget.TextView");
                            viewStructure.setText(Q1.a.b(list, "\n", null, 62));
                        }
                        C7015c c7015c = (C7015c) r.a(c6562q2, D.f80055F);
                        if (c7015c != null) {
                            viewStructure.setClassName("android.widget.EditText");
                            viewStructure.setText(c7015c);
                        }
                        List list2 = (List) r.a(c6562q2, D.f80066a);
                        if (list2 != null) {
                            viewStructure.setContentDescription(Q1.a.b(list2, "\n", null, 62));
                        }
                        C6557l c6557l = (C6557l) r.a(c6562q2, D.f80088y);
                        if (c6557l != null && (strD = Y0.d(c6557l.f80145a)) != null) {
                            viewStructure.setClassName(strD);
                        }
                        Q qB = Y0.b(c6562q2);
                        if (qB != null) {
                            P p8 = qB.f86313a;
                            float fC = O1.p.c(p8.f86304b.f86331a.f86282b);
                            O1.c cVar = p8.f86309g;
                            viewStructure.setTextStyle(cVar.y1() * cVar.getDensity() * fC, 0, 0, 0);
                        }
                        AbstractC5558d0 abstractC5558d0D = yVar.d();
                        if (abstractC5558d0D == null) {
                            dVarA = U0.d.f21744e;
                        } else {
                            AbstractC5558d0 abstractC5558d0 = abstractC5558d0D.n1().f14366H ? abstractC5558d0D : null;
                            if (abstractC5558d0 != null) {
                                dVarA = yVar.a(abstractC5558d0);
                            } else {
                                dVarA = U0.d.f21744e;
                            }
                        }
                        float f10 = dVarA.f21745a;
                        float f11 = dVarA.f21746b;
                        viewStructure.setDimens((int) f10, (int) f11, 0, 0, (int) (dVarA.f21747c - f10), (int) (dVarA.f21748d - f11));
                        bVar = bVarA;
                    }
                } else {
                    bVar = null;
                }
            }
            if (bVar != null) {
                this.f15589d.add(new Q0.d(yVar.f80192g, this.l, Q0.e.VIEW_APPEAR, bVar));
            }
            c(yVar, new f());
        }
    }

    public final void j(y yVar) {
        if (e()) {
            this.f15589d.add(new Q0.d(yVar.f80192g, this.l, Q0.e.VIEW_DISAPPEAR, null));
            List listJ = y.j(4, yVar);
            int size = listJ.size();
            for (int i10 = 0; i10 < size; i10++) {
                j((y) listJ.get(i10));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void k() {
        B<X0> b10 = this.f15596x;
        b10.c();
        AbstractC1103k<A> abstractC1103kD = d();
        int[] iArr = abstractC1103kD.f3640b;
        Object[] objArr = abstractC1103kD.f3641c;
        long[] jArr = abstractC1103kD.f3639a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            b10.i(iArr[i13], new X0(((A) objArr[i13]).f80043a, d()));
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f15597y = new X0(this.f15586a.getSemanticsOwner().a(), d());
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onStart(androidx.lifecycle.C c10) {
        this.f15588c = (Q0.f) this.f15587b.invoke();
        h(-1, this.f15586a.getSemanticsOwner().a());
        f();
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onStop(androidx.lifecycle.C c10) {
        j(this.f15586a.getSemanticsOwner().a());
        f();
        this.f15588c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f15594j.removeCallbacks(this.f15585L);
        this.f15588c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
