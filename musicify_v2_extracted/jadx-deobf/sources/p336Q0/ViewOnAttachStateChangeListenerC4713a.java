package p336Q0;

import ai.C8537n;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p108F.AbstractC1216k;
import p108F.C1175B;
import p108F.C1184K;
import p108F.C1217l;
import p195J3.C2470N;
import p195J3.C2497f;
import p196J4.RunnableC2680c;
import p295O1.C4302p;
import p295O1.InterfaceC4289c;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p337Q1.C4719a;
import p419U0.C6544d;
import p679hi.InterfaceC18961a;
import p786o1.AbstractC20995d0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21423X0;
import p808p1.C21425Y0;
import p863s1.C23012b;
import p921w1.C24242A;
import p921w1.C24244C;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24271l;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.C24277r;
import p921w1.C24284y;
import p985z1.C25658P;
import p985z1.C25659Q;
import p985z1.C25672c;

/* JADX INFO: renamed from: Q0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC4713a implements InterfaceC9170h, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: H */
    public boolean f15778H;

    /* JADX INFO: renamed from: L */
    public final RunnableC2680c f15779L;

    /* JADX INFO: renamed from: a */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a f15780a;

    /* JADX INFO: renamed from: b */
    public final ViewTreeObserverOnGlobalLayoutListenerC8824a.d f15781b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4718f f15782c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f15783d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public final long f15784e = 100;

    /* JADX INFO: renamed from: f */
    public a f15785f = a.SHOW_ORIGINAL;

    /* JADX INFO: renamed from: g */
    public boolean f15786g = true;

    /* JADX INFO: renamed from: h */
    public final C4677c f15787h = C4685k.m6971a(1, 6, null);

    /* JADX INFO: renamed from: j */
    public final Handler f15788j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    public C1175B f15789k;

    /* JADX INFO: renamed from: l */
    public long f15790l;

    /* JADX INFO: renamed from: x */
    public final C1175B<C21423X0> f15791x;

    /* JADX INFO: renamed from: y */
    public C21423X0 f15792y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Q0.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a SHOW_ORIGINAL;
        public static final a SHOW_TRANSLATED;

        static {
            a aVar = new a("SHOW_ORIGINAL", 0);
            SHOW_ORIGINAL = aVar;
            a aVar2 = new a("SHOW_TRANSLATED", 1);
            SHOW_TRANSLATED = aVar2;
            a[] aVarArr = {aVar, aVar2};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: Q0.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m6998a(ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            C24242A c24242aM2118b;
            C24284y c24284y;
            InterfaceC21233l interfaceC21233l;
            int size = longSparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                long jKeyAt = longSparseArray.keyAt(i10);
                ViewTranslationResponse viewTranslationResponseM3930c = C2470N.m3930c(longSparseArray.get(jKeyAt));
                if (viewTranslationResponseM3930c != null && (value = viewTranslationResponseM3930c.getValue("android:text")) != null && (text = value.getText()) != null && (c24242aM2118b = viewOnAttachStateChangeListenerC4713a.m6991d().m2118b((int) jKeyAt)) != null && (c24284y = c24242aM2118b.f81866a) != null) {
                    C24260a c24260a = (C24260a) C24277r.m30491a(c24284y.f82016d, C24275p.f81989l);
                    if (c24260a != null && (interfaceC21233l = (InterfaceC21233l) c24260a.f81953b) != null) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: Q0.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15793a;

        static {
            int[] iArr = new int[EnumC4717e.values().length];
            try {
                iArr[EnumC4717e.VIEW_APPEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4717e.VIEW_DISAPPEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15793a = iArr;
        }
    }

    /* JADX INFO: renamed from: Q0.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21233l<C24284y, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final d f15794a = new d(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(C24284y c24284y) {
            C24276q c24276qM30504k = c24284y.m30504k();
            return Boolean.valueOf(c24276qM30504k.f82005a.m2070b(C24245D.f81873A));
        }
    }

    /* JADX INFO: renamed from: Q0.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21237p<Integer, C24284y, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21423X0 f15795a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewOnAttachStateChangeListenerC4713a f15796b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C21423X0 c21423x0, ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a) {
            super(2);
            this.f15795a = c21423x0;
            this.f15796b = viewOnAttachStateChangeListenerC4713a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Integer num, C24284y c24284y) {
            int iIntValue = num.intValue();
            C24284y c24284y2 = c24284y;
            if (!this.f15795a.f69556b.m2120a(c24284y2.f82019g)) {
                ViewOnAttachStateChangeListenerC4713a viewOnAttachStateChangeListenerC4713a = this.f15796b;
                viewOnAttachStateChangeListenerC4713a.m6995h(iIntValue, c24284y2);
                viewOnAttachStateChangeListenerC4713a.f15787h.mo6950e(Unit.f64582a);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Q0.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21237p<Integer, C24284y, Unit> {
        public f() {
            super(2);
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Integer num, C24284y c24284y) {
            ViewOnAttachStateChangeListenerC4713a.this.m6995h(num.intValue(), c24284y);
            return Unit.f64582a;
        }
    }

    public ViewOnAttachStateChangeListenerC4713a(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, ViewTreeObserverOnGlobalLayoutListenerC8824a.d dVar) {
        this.f15780a = viewTreeObserverOnGlobalLayoutListenerC8824a;
        this.f15781b = dVar;
        C1175B c1175b = C1217l.f3654a;
        C19981l.m26523e(c1175b, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f15789k = c1175b;
        this.f15791x = new C1175B<>();
        C24284y c24284yM30456a = viewTreeObserverOnGlobalLayoutListenerC8824a.getSemanticsOwner().m30456a();
        C19981l.m26523e(c1175b, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f15792y = new C21423X0(c24284yM30456a, c1175b);
        this.f15779L = new RunnableC2680c(this, 2);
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
    /* JADX INFO: renamed from: a */
    public final java.lang.Object m6988a(gi.AbstractC18775c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof p336Q0.C4715c
            if (r0 == 0) goto L13
            r0 = r8
            Q0.c r0 = (p336Q0.C4715c) r0
            int r1 = r0.f15801d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15801d = r1
            goto L18
        L13:
            Q0.c r0 = new Q0.c
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f15799b
            fi.a r1 = fi.EnumC18475a.COROUTINE_SUSPENDED
            int r2 = r0.f15801d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Pj.j r2 = r0.f15798a
            ai.C8541r.m11034b(r8)
            goto L47
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            Pj.j r2 = r0.f15798a
            ai.C8541r.m11034b(r8)
            goto L52
        L3a:
            ai.C8541r.m11034b(r8)
            Pj.c r8 = r7.f15787h
            r8.getClass()
            Pj.c$a r2 = new Pj.c$a
            r2.<init>()
        L47:
            r0.f15798a = r2
            r0.f15801d = r4
            java.lang.Object r8 = r2.mo6969a(r0)
            if (r8 != r1) goto L52
            goto L7f
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            r2.next()
            boolean r8 = r7.m6992e()
            if (r8 == 0) goto L66
            r7.m6993f()
        L66:
            boolean r8 = r7.f15778H
            if (r8 != 0) goto L73
            r7.f15778H = r4
            android.os.Handler r8 = r7.f15788j
            J4.c r5 = r7.f15779L
            r8.post(r5)
        L73:
            r0.f15798a = r2
            r0.f15801d = r3
            long r5 = r7.f15784e
            java.lang.Object r8 = p292Nj.C4075S.m6178b(r5, r0)
            if (r8 != r1) goto L47
        L7f:
            return r1
        L80:
            kotlin.Unit r7 = kotlin.Unit.f64582a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p336Q0.ViewOnAttachStateChangeListenerC4713a.m6988a(gi.c):java.lang.Object");
    }

    /* JADX INFO: renamed from: b */
    public final void m6989b(AbstractC1216k<C24242A> abstractC1216k) {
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
        C21423X0 c21423x0;
        int i12;
        String str;
        long j12;
        String str2;
        AbstractC1216k<C24242A> abstractC1216k2 = abstractC1216k;
        int[] iArr3 = abstractC1216k2.f3650b;
        long[] jArr4 = abstractC1216k2.f3649a;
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
                        C21423X0 c21423x0M2118b = this.f15791x.m2118b(i17);
                        C24242A c24242aM2118b = abstractC1216k2.m2118b(i17);
                        C24284y c24284y = c24242aM2118b != null ? c24242aM2118b.f81866a : null;
                        if (c24284y == null) {
                            throw C2497f.m3983a("no value for specified key");
                        }
                        j11 = j14;
                        C24276q c24276q = c24284y.f82016d;
                        String str3 = "Invalid content capture ID";
                        int i18 = c24284y.f82019g;
                        C1184K<C24252K<?>, Object> c1184k = c24276q.f82005a;
                        if (c21423x0M2118b != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j10 = j13;
                            i10 = i16;
                            Object[] objArr = c1184k.f3558b;
                            long[] jArr5 = c1184k.f3557a;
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
                                                C24252K c24252k = (C24252K) objArr2[(i19 << 3) + i21];
                                                i12 = i21;
                                                C24252K<List<C25672c>> c24252k2 = C24245D.f81874B;
                                                if (C19981l.m26521c(c24252k, c24252k2)) {
                                                    List list = (List) C24277r.m30491a(c21423x0M2118b.f69555a, c24252k2);
                                                    C25672c c25672c = list != null ? (C25672c) C10083v.m14448d0(list) : null;
                                                    List list2 = (List) C24277r.m30491a(c24276q, c24252k2);
                                                    C25672c c25672c2 = list2 != null ? (C25672c) C10083v.m14448d0(list2) : null;
                                                    if (!C19981l.m26521c(c25672c, c25672c2)) {
                                                        String strValueOf = String.valueOf(c25672c2);
                                                        InterfaceC4718f interfaceC4718f = this.f15782c;
                                                        if (interfaceC4718f != null) {
                                                            AutofillId autofillIdMo7006e = interfaceC4718f.mo7006e(i18);
                                                            if (autofillIdMo7006e == null) {
                                                                throw C2497f.m3983a("Invalid content capture ID");
                                                            }
                                                            interfaceC4718f.mo7004c(autofillIdMo7006e, strValueOf);
                                                        }
                                                    }
                                                }
                                                j15 >>= 8;
                                                i21 = i12 + 1;
                                                c21423x0M2118b = c21423x0M2118b;
                                                jArr6 = jArr6;
                                            } else {
                                                i12 = i21;
                                            }
                                            j15 >>= 8;
                                            i21 = i12 + 1;
                                            c21423x0M2118b = c21423x0M2118b;
                                            jArr6 = jArr6;
                                        }
                                        jArr3 = jArr6;
                                        c21423x0 = c21423x0M2118b;
                                        if (i20 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        c21423x0 = c21423x0M2118b;
                                    }
                                    if (i19 == length2) {
                                        break;
                                    }
                                    i19++;
                                    objArr = objArr2;
                                    c21423x0M2118b = c21423x0;
                                    jArr5 = jArr3;
                                }
                            }
                        } else {
                            Object[] objArr3 = c1184k.f3558b;
                            long[] jArr7 = c1184k.f3557a;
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
                                                C24252K c24252k3 = (C24252K) objArr3[(i23 << 3) + i25];
                                                C24252K<List<C25672c>> c24252k4 = C24245D.f81874B;
                                                if (C19981l.m26521c(c24252k3, c24252k4)) {
                                                    List list3 = (List) C24277r.m30491a(c24276q, c24252k4);
                                                    String strValueOf2 = String.valueOf(list3 != null ? (C25672c) C10083v.m14448d0(list3) : null);
                                                    InterfaceC4718f interfaceC4718f2 = this.f15782c;
                                                    if (interfaceC4718f2 != null) {
                                                        str2 = str3;
                                                        AutofillId autofillIdMo7006e2 = interfaceC4718f2.mo7006e(i18);
                                                        if (autofillIdMo7006e2 == null) {
                                                            throw C2497f.m3983a(str2);
                                                        }
                                                        interfaceC4718f2.mo7004c(autofillIdMo7006e2, strValueOf2);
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
                    abstractC1216k2 = abstractC1216k;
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
            abstractC1216k2 = abstractC1216k;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6990c(C24284y c24284y, InterfaceC21237p<? super Integer, ? super C24284y, Unit> interfaceC21237p) {
        c24284y.getClass();
        List listM30494j = C24284y.m30494j(4, c24284y);
        int size = listM30494j.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = listM30494j.get(i11);
            if (m6991d().m2117a(((C24284y) obj).f82019g)) {
                interfaceC21237p.invoke(Integer.valueOf(i10), obj);
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC1216k<C24242A> m6991d() {
        if (this.f15786g) {
            this.f15786g = false;
            this.f15789k = C24244C.m30457a(this.f15780a.getSemanticsOwner(), d.f15794a);
            this.f15790l = System.currentTimeMillis();
        }
        return this.f15789k;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6992e() {
        return this.f15782c != null;
    }

    /* JADX INFO: renamed from: f */
    public final void m6993f() {
        InterfaceC4718f interfaceC4718f = this.f15782c;
        if (interfaceC4718f == null) {
            return;
        }
        ArrayList arrayList = this.f15783d;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C4716d c4716d = (C4716d) arrayList.get(i10);
            int i11 = c.f15793a[c4716d.f15804c.ordinal()];
            if (i11 == 1) {
                C23012b c23012b = c4716d.f15805d;
                if (c23012b != null) {
                    interfaceC4718f.mo7005d(c23012b.f76900a);
                }
            } else {
                if (i11 != 2) {
                    throw new C8537n();
                }
                AutofillId autofillIdMo7006e = interfaceC4718f.mo7006e(c4716d.f15802a);
                if (autofillIdMo7006e != null) {
                    interfaceC4718f.mo7003b(autofillIdMo7006e);
                }
            }
        }
        interfaceC4718f.flush();
        arrayList.clear();
    }

    /* JADX INFO: renamed from: g */
    public final void m6994g(C24284y c24284y, C21423X0 c21423x0) {
        m6990c(c24284y, new e(c21423x0, this));
        List listM30494j = C24284y.m30494j(4, c24284y);
        int size = listM30494j.size();
        for (int i10 = 0; i10 < size; i10++) {
            C24284y c24284y2 = (C24284y) listM30494j.get(i10);
            if (m6991d().m2117a(c24284y2.f82019g)) {
                C1175B<C21423X0> c1175b = this.f15791x;
                int i11 = c24284y2.f82019g;
                if (c1175b.m2117a(i11)) {
                    C21423X0 c21423x0M2118b = c1175b.m2118b(i11);
                    if (c21423x0M2118b == null) {
                        throw C2497f.m3983a("node not present in pruned tree before this change");
                    }
                    m6994g(c24284y2, c21423x0M2118b);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX INFO: renamed from: h */
    public final void m6995h(int i10, C24284y c24284y) {
        C24260a c24260a;
        InterfaceC21233l interfaceC21233l;
        C6544d c6544dM30495a;
        C23012b c23012b;
        String strM28167d;
        InterfaceC21233l interfaceC21233l2;
        if (m6992e()) {
            C24276q c24276q = c24284y.f82016d;
            Boolean bool = (Boolean) C24277r.m30491a(c24276q, C24245D.f81876D);
            if (this.f15785f == a.SHOW_ORIGINAL && C19981l.m26521c(bool, Boolean.TRUE)) {
                C24260a c24260a2 = (C24260a) C24277r.m30491a(c24276q, C24275p.f81990m);
                if (c24260a2 != null && (interfaceC21233l2 = (InterfaceC21233l) c24260a2.f81953b) != null) {
                }
            } else if (this.f15785f == a.SHOW_TRANSLATED && C19981l.m26521c(bool, Boolean.FALSE) && (c24260a = (C24260a) C24277r.m30491a(c24276q, C24275p.f81990m)) != null && (interfaceC21233l = (InterfaceC21233l) c24260a.f81953b) != null) {
            }
            InterfaceC4718f interfaceC4718f = this.f15782c;
            if (interfaceC4718f == null) {
                c23012b = null;
            } else {
                AutofillId autofillId = this.f15780a.getAutofillId();
                C24284y c24284yM30505l = c24284y.m30505l();
                if (c24284yM30505l == null || (autofillId = interfaceC4718f.mo7006e(c24284yM30505l.f82019g)) != null) {
                    int i11 = c24284y.f82019g;
                    C23012b c23012bMo7002a = interfaceC4718f.mo7002a(autofillId, i11);
                    C24252K<Unit> c24252k = C24245D.f81883K;
                    C24276q c24276q2 = c24284y.f82016d;
                    if (c24276q2.f82005a.m2070b(c24252k)) {
                        c23012b = null;
                    } else {
                        ViewStructure viewStructure = c23012bMo7002a.f76900a;
                        Bundle extras = viewStructure.getExtras();
                        if (extras != null) {
                            extras.putLong("android.view.contentcapture.EventTimestamp", this.f15790l);
                            extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i10);
                        }
                        String str = (String) C24277r.m30491a(c24276q2, C24245D.f81914z);
                        if (str != null) {
                            viewStructure.setId(i11, null, null, str);
                        }
                        if (((Boolean) C24277r.m30491a(c24276q2, C24245D.f81901m)) != null) {
                            viewStructure.setClassName("android.widget.ViewGroup");
                        }
                        List list = (List) C24277r.m30491a(c24276q2, C24245D.f81874B);
                        if (list != null) {
                            viewStructure.setClassName("android.widget.TextView");
                            viewStructure.setText(C4719a.m7008b(list, "\n", null, 62));
                        }
                        C25672c c25672c = (C25672c) C24277r.m30491a(c24276q2, C24245D.f81878F);
                        if (c25672c != null) {
                            viewStructure.setClassName("android.widget.EditText");
                            viewStructure.setText(c25672c);
                        }
                        List list2 = (List) C24277r.m30491a(c24276q2, C24245D.f81889a);
                        if (list2 != null) {
                            viewStructure.setContentDescription(C4719a.m7008b(list2, "\n", null, 62));
                        }
                        C24271l c24271l = (C24271l) C24277r.m30491a(c24276q2, C24245D.f81913y);
                        if (c24271l != null && (strM28167d = C21425Y0.m28167d(c24271l.f81970a)) != null) {
                            viewStructure.setClassName(strM28167d);
                        }
                        C25659Q c25659qM28165b = C21425Y0.m28165b(c24276q2);
                        if (c25659qM28165b != null) {
                            C25658P c25658p = c25659qM28165b.f88231a;
                            float fM6500c = C4302p.m6500c(c25658p.f88222b.f88249a.f88199b);
                            InterfaceC4289c interfaceC4289c = c25658p.f88227g;
                            viewStructure.setTextStyle(interfaceC4289c.mo6325y1() * interfaceC4289c.getDensity() * fM6500c, 0, 0, 0);
                        }
                        AbstractC20995d0 abstractC20995d0M30498d = c24284y.m30498d();
                        if (abstractC20995d0M30498d == null) {
                            c6544dM30495a = C6544d.f22020e;
                        } else {
                            AbstractC20995d0 abstractC20995d0 = abstractC20995d0M30498d.mo27548n1().f14548H ? abstractC20995d0M30498d : null;
                            if (abstractC20995d0 != null) {
                                c6544dM30495a = c24284y.m30495a(abstractC20995d0);
                            } else {
                                c6544dM30495a = C6544d.f22020e;
                            }
                        }
                        float f10 = c6544dM30495a.f22021a;
                        float f11 = c6544dM30495a.f22022b;
                        viewStructure.setDimens((int) f10, (int) f11, 0, 0, (int) (c6544dM30495a.f22023c - f10), (int) (c6544dM30495a.f22024d - f11));
                        c23012b = c23012bMo7002a;
                    }
                } else {
                    c23012b = null;
                }
            }
            if (c23012b != null) {
                this.f15783d.add(new C4716d(c24284y.f82019g, this.f15790l, EnumC4717e.VIEW_APPEAR, c23012b));
            }
            m6990c(c24284y, new f());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6996j(C24284y c24284y) {
        if (m6992e()) {
            this.f15783d.add(new C4716d(c24284y.f82019g, this.f15790l, EnumC4717e.VIEW_DISAPPEAR, null));
            List listM30494j = C24284y.m30494j(4, c24284y);
            int size = listM30494j.size();
            for (int i10 = 0; i10 < size; i10++) {
                m6996j((C24284y) listM30494j.get(i10));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final void m6997k() {
        C1175B<C21423X0> c1175b = this.f15791x;
        c1175b.m1996c();
        AbstractC1216k<C24242A> abstractC1216kM6991d = m6991d();
        int[] iArr = abstractC1216kM6991d.f3650b;
        Object[] objArr = abstractC1216kM6991d.f3651c;
        long[] jArr = abstractC1216kM6991d.f3649a;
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
                            c1175b.m2002i(iArr[i13], new C21423X0(((C24242A) objArr[i13]).f81866a, m6991d()));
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
        this.f15792y = new C21423X0(this.f15780a.getSemanticsOwner().m30456a(), m6991d());
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onStart(InterfaceC9131C interfaceC9131C) {
        this.f15782c = (InterfaceC4718f) this.f15781b.invoke();
        m6995h(-1, this.f15780a.getSemanticsOwner().m30456a());
        m6993f();
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onStop(InterfaceC9131C interfaceC9131C) {
        m6996j(this.f15780a.getSemanticsOwner().m30456a());
        m6993f();
        this.f15782c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f15788j.removeCallbacks(this.f15779L);
        this.f15782c = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
