package androidx.paging;

import ai.C8537n;
import ai.C8541r;
import android.os.Build;
import android.util.Log;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.C4128t0;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p355Qj.C4877m0;
import p355Qj.C4900y;
import p355Qj.InterfaceC4864g;
import p402T4.C6293L;
import p402T4.C6294M;
import p402T4.C6295N;
import p402T4.C6297P;
import p402T4.C6298Q;
import p402T4.C6310b0;
import p402T4.C6329l;
import p402T4.C6336o0;
import p402T4.C6339q;
import p402T4.C6347u;
import p402T4.C6351w;
import p402T4.EnumC6285D;
import p537Zj.C8348c;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: androidx.paging.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9286H<Key, Value> {

    /* JADX INFO: renamed from: a */
    public final Key f33009a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9309b0<Key, Value> f33010b;

    /* JADX INFO: renamed from: c */
    public final C6310b0 f33011c;

    /* JADX INFO: renamed from: d */
    public final C6339q f33012d;

    /* JADX INFO: renamed from: e */
    public final C9330m f33013e;

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f33014f;

    /* JADX INFO: renamed from: g */
    public final C4677c f33015g;

    /* JADX INFO: renamed from: h */
    public final C9294N.a<Key, Value> f33016h;

    /* JADX INFO: renamed from: i */
    public final C4128t0 f33017i;

    /* JADX INFO: renamed from: j */
    public final C4900y f33018j;

    /* JADX INFO: renamed from: androidx.paging.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33019a;

        static {
            int[] iArr = new int[EnumC6285D.values().length];
            try {
                iArr[EnumC6285D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6285D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6285D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f33019a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9286H(Object obj, AbstractC9309b0 pagingSource, C6310b0 c6310b0, C6339q retryFlow, C9313d0 c9313d0, C9285G.b.a aVar) {
        C19981l.m26525g(pagingSource, "pagingSource");
        C19981l.m26525g(retryFlow, "retryFlow");
        this.f33009a = obj;
        this.f33010b = pagingSource;
        this.f33011c = c6310b0;
        this.f33012d = retryFlow;
        this.f33013e = new C9330m();
        this.f33014f = new AtomicBoolean(false);
        this.f33015g = C4685k.m6971a(-2, 6, null);
        this.f33016h = new C9294N.a<>(c6310b0);
        C4128t0 c4128t0M6259c = C4130u0.m6259c();
        this.f33017i = c4128t0M6259c;
        this.f33018j = new C4900y(C6336o0.m8641a(new C6329l(c4128t0M6259c, new C9287I(this, null), null)), new C9289K(this, null));
    }

    /* JADX INFO: renamed from: a */
    public static final Object m13128a(C9286H c9286h, C4900y c4900y, EnumC6285D enumC6285D, AbstractC18781i abstractC18781i) {
        c9286h.getClass();
        InterfaceC4864g interfaceC4864gM8641a = C6336o0.m8641a(new C6351w(c4900y, new C6293L(null, c9286h, enumC6285D), null));
        C6294M c6294m = new C6294M(enumC6285D, null);
        C19981l.m26525g(interfaceC4864gM8641a, "<this>");
        Object objCollect = C12947Q0.m16677g(new C4877m0(new C6347u(interfaceC4864gM8641a, c6294m, null)), -1).collect(new C6295N(c9286h, enumC6285D), abstractC18781i);
        return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0321  */
    /* JADX WARN: Code duplicated, block: B:105:0x0329  */
    /* JADX WARN: Code duplicated, block: B:108:0x0332  */
    /* JADX WARN: Code duplicated, block: B:111:0x0337  */
    /* JADX WARN: Code duplicated, block: B:115:0x0378  */
    /* JADX WARN: Code duplicated, block: B:168:0x0480  */
    /* JADX WARN: Code duplicated, block: B:170:0x0486  */
    /* JADX WARN: Code duplicated, block: B:172:0x048a  */
    /* JADX WARN: Code duplicated, block: B:185:0x04d2 A[PHI: r3 r4 r6 r7 r9 r11 r12 r13 r14 r15
      0x04d2: PHI (r3v53 androidx.paging.b0$b) = (r3v55 androidx.paging.b0$b), (r3v58 androidx.paging.b0$b) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r4v9 T4.S) = (r4v16 T4.S), (r4v17 T4.S) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r6v32 androidx.paging.b0$a) = (r6v34 androidx.paging.b0$a), (r6v35 androidx.paging.b0$a) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r7v34 kotlin.jvm.internal.B) = (r7v36 kotlin.jvm.internal.B), (r7v37 kotlin.jvm.internal.B) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r9v13 java.lang.String) = (r9v14 java.lang.String), (r9v15 java.lang.String) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r11v46 kotlin.jvm.internal.F) = (r11v48 kotlin.jvm.internal.F), (r11v49 kotlin.jvm.internal.F) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r12v36 kotlin.jvm.internal.D) = (r12v38 kotlin.jvm.internal.D), (r12v39 kotlin.jvm.internal.D) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r13v37 T4.y) = (r13v39 T4.y), (r13v41 T4.y) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r14v25 T4.D) = (r14v27 T4.D), (r14v28 T4.D) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]
      0x04d2: PHI (r15v17 ??) = (r15v26 ??), (r15v27 ??) binds: [B:158:0x0442, B:169:0x0484] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:187:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:188:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:192:0x050a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0520 A[Catch: all -> 0x0558, TRY_LEAVE, TryCatch #5 {all -> 0x0558, blocks: (B:193:0x0514, B:195:0x0520, B:204:0x0560, B:206:0x0574, B:208:0x0578, B:210:0x0580, B:212:0x0584, B:214:0x0589, B:213:0x0587, B:215:0x058c), top: B:248:0x0514 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x054a  */
    /* JADX WARN: Code duplicated, block: B:208:0x0578 A[Catch: all -> 0x0558, TryCatch #5 {all -> 0x0558, blocks: (B:193:0x0514, B:195:0x0520, B:204:0x0560, B:206:0x0574, B:208:0x0578, B:210:0x0580, B:212:0x0584, B:214:0x0589, B:213:0x0587, B:215:0x058c), top: B:248:0x0514 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x0584 A[Catch: all -> 0x0558, TryCatch #5 {all -> 0x0558, blocks: (B:193:0x0514, B:195:0x0520, B:204:0x0560, B:206:0x0574, B:208:0x0578, B:210:0x0580, B:212:0x0584, B:214:0x0589, B:213:0x0587, B:215:0x058c), top: B:248:0x0514 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x0587 A[Catch: all -> 0x0558, TryCatch #5 {all -> 0x0558, blocks: (B:193:0x0514, B:195:0x0520, B:204:0x0560, B:206:0x0574, B:208:0x0578, B:210:0x0580, B:212:0x0584, B:214:0x0589, B:213:0x0587, B:215:0x058c), top: B:248:0x0514 }] */
    /* JADX WARN: Code duplicated, block: B:218:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:222:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:225:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:226:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v40, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r12v42, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r15v11, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r15v17, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v19, types: [androidx.paging.H, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14, types: [T] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r7v21, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public static final java.lang.Object m13129b(androidx.paging.C9286H r20, p402T4.EnumC6285D r21, p402T4.C6355y r22, kotlin.coroutines.Continuation r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.C9286H.m13129b(androidx.paging.H, T4.D, T4.y, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public static final Object m13130c(C9286H c9286h, EnumC6285D enumC6285D, AbstractC9335o0 abstractC9335o0, C9288J c9288j) throws Throwable {
        c9286h.getClass();
        if (a.f33019a[enumC6285D.ordinal()] == 1) {
            Object objM13134f = c9286h.m13134f(c9288j);
            return objM13134f == EnumC18475a.COROUTINE_SUSPENDED ? objM13134f : Unit.f64582a;
        }
        if (abstractC9335o0 == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        C9330m c9330m = c9286h.f33013e;
        c9330m.getClass();
        if (enumC6285D == EnumC6285D.PREPEND || enumC6285D == EnumC6285D.APPEND) {
            c9330m.f33312a.m13216a(null, new C9332n(enumC6285D, abstractC9335o0));
            return Unit.f64582a;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + enumC6285D).toString());
    }

    /* JADX INFO: renamed from: d */
    public static final void m13131d(C9286H c9286h, InterfaceC4052G interfaceC4052G) {
        C6310b0 c6310b0 = c9286h.f33011c;
        C4101g.m6221c(interfaceC4052G, null, null, new C9290L(c9286h, null), 3);
        C4101g.m6221c(interfaceC4052G, null, null, new C9293M(c9286h, null), 3);
    }

    /* JADX INFO: renamed from: h */
    public static String m13132h(EnumC6285D enumC6285D, Object obj, AbstractC9309b0.b bVar) {
        if (bVar == null) {
            return "End " + enumC6285D + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + enumC6285D + " with loadKey " + obj + ". Returned " + bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m13133e(AbstractC18775c abstractC18775c) {
        C6297P c6297p;
        C8348c c8348c;
        C9294N.a<Key, Value> aVar;
        if (abstractC18775c instanceof C6297P) {
            c6297p = (C6297P) abstractC18775c;
            int i10 = c6297p.f21150f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6297p.f21150f = i10 - Integer.MIN_VALUE;
            } else {
                c6297p = new C6297P(this, abstractC18775c);
            }
        } else {
            c6297p = new C6297P(this, abstractC18775c);
        }
        Object obj = c6297p.f21148d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c6297p.f21150f;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C9294N.a<Key, Value> aVar2 = this.f33016h;
            c8348c = aVar2.f33088a;
            c6297p.f21145a = this;
            c6297p.f21146b = aVar2;
            c6297p.f21147c = c8348c;
            c6297p.f21150f = 1;
            if (c8348c.mo10873a(c6297p) == enumC18475a) {
                return enumC18475a;
            }
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8348c c8348c2 = c6297p.f21147c;
            aVar = c6297p.f21146b;
            C9286H<Key, Value> c9286h = c6297p.f21145a;
            C8541r.m11034b(obj);
            c8348c = c8348c2;
            this = c9286h;
        }
        try {
            return aVar.f33089b.m13141a(this.f33013e.f33312a.f33317c);
        } finally {
            c8348c.mo10874b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0206  */
    /* JADX WARN: Code duplicated, block: B:104:0x0217  */
    /* JADX WARN: Code duplicated, block: B:106:0x021b  */
    /* JADX WARN: Code duplicated, block: B:108:0x021f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0247  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0121  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0157  */
    /* JADX WARN: Code duplicated, block: B:65:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b A[Catch: all -> 0x0191, TRY_ENTER, TryCatch #0 {all -> 0x0191, blocks: (B:66:0x0170, B:68:0x017d, B:71:0x018b, B:74:0x0194, B:76:0x019b), top: B:126:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x019b A[Catch: all -> 0x0191, TRY_LEAVE, TryCatch #0 {all -> 0x0191, blocks: (B:66:0x0170, B:68:0x017d, B:71:0x018b, B:74:0x0194, B:76:0x019b), top: B:126:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:96:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0200  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x0126, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r14v0, types: [Zj.a, androidx.paging.H, androidx.paging.H<Key, Value>] */
    /* JADX WARN: Type inference failed for: r14v1, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r14v2, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r14v34, types: [Zj.a] */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [androidx.paging.H] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX INFO: renamed from: f */
    public final Object m13134f(AbstractC18775c abstractC18775c) throws Throwable {
        C6298Q c6298q;
        C9294N.a<Key, Value> aVar;
        InterfaceC8346a interfaceC8346a;
        ?? r14;
        Throwable th2;
        InterfaceC8346a interfaceC8346a2;
        C9294N<Key, Value> c9294n;
        EnumC6285D enumC6285D;
        ?? r10;
        boolean z10;
        AbstractC9309b0<Key, Value> abstractC9309b0;
        ?? r11;
        AbstractC9309b0.b bVar;
        C9294N.a<Key, Value> aVar2;
        C8348c c8348c;
        AbstractC9309b0.b bVar2;
        C9294N.a<Key, Value> aVar3;
        C9294N.a<Key, Value> aVar4;
        C8348c c8348c2;
        AbstractC9309b0.b bVar3;
        C8348c c8348c3;
        ?? r12;
        EnumC6285D enumC6285D2;
        boolean zM13145e;
        C9280B c9280b;
        Key key;
        AbstractC9345x.c cVar;
        C9294N.a<Key, Value> aVar5;
        C8348c c8348c4;
        AbstractC9309b0.b bVar4;
        ?? r13;
        C8348c c8348c5;
        C4677c c4677c;
        AbstractC9281C.b bVarM13146f;
        ?? r15;
        ?? r16;
        if (abstractC18775c instanceof C6298Q) {
            c6298q = (C6298Q) abstractC18775c;
            int i10 = c6298q.f21157g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c6298q.f21157g = i10 - Integer.MIN_VALUE;
            } else {
                c6298q = new C6298Q(this, abstractC18775c);
            }
        } else {
            c6298q = new C6298Q(this, abstractC18775c);
        }
        Object objMo1458d = c6298q.f21155e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        try {
            try {
                switch (c6298q.f21157g) {
                    case 0:
                        C8541r.m11034b(objMo1458d);
                        aVar = this.f33016h;
                        interfaceC8346a = aVar.f33088a;
                        c6298q.f21151a = this;
                        c6298q.f21152b = aVar;
                        c6298q.f21153c = interfaceC8346a;
                        c6298q.f21157g = 1;
                        this = this;
                        if (interfaceC8346a.mo10873a(c6298q) != enumC18475a) {
                            try {
                                c9294n = aVar.f33089b;
                                enumC6285D = EnumC6285D.REFRESH;
                                c6298q.f21151a = r14;
                                c6298q.f21152b = interfaceC8346a;
                                c6298q.f21153c = null;
                                c6298q.f21157g = 2;
                                if (r14.m13137j(c9294n, enumC6285D, c6298q) != enumC18475a) {
                                    r10 = r14;
                                    interfaceC8346a2 = interfaceC8346a;
                                    Unit unit = Unit.f64582a;
                                    interfaceC8346a2.mo10874b(null);
                                    AbstractC9309b0.a aVarM13135g = r10.m13135g(EnumC6285D.REFRESH, r10.f33009a);
                                    z10 = Build.ID == null && Log.isLoggable("Paging", 3);
                                    abstractC9309b0 = r10.f33010b;
                                    if (z10) {
                                        String message = "Start REFRESH with loadKey " + r10.f33009a + " on " + abstractC9309b0;
                                        C19981l.m26525g(message, "message");
                                    }
                                    c6298q.f21151a = r10;
                                    c6298q.f21152b = null;
                                    c6298q.f21157g = 3;
                                    objMo1458d = abstractC9309b0.mo1458d(aVarM13135g, c6298q);
                                    if (objMo1458d != enumC18475a) {
                                        r11 = r10;
                                        bVar = (AbstractC9309b0.b) objMo1458d;
                                        if (bVar instanceof AbstractC9309b0.b.C26106b) {
                                            if (bVar instanceof AbstractC9309b0.b.a) {
                                                if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                                                    String message2 = m13132h(EnumC6285D.REFRESH, r11.f33009a, bVar);
                                                    C19981l.m26525g(message2, "message");
                                                }
                                                aVar2 = r11.f33016h;
                                                c8348c = aVar2.f33088a;
                                                c6298q.f21151a = r11;
                                                c6298q.f21152b = bVar;
                                                c6298q.f21153c = aVar2;
                                                c6298q.f21154d = c8348c;
                                                c6298q.f21157g = 8;
                                                if (c8348c.mo10873a(c6298q) != enumC18475a) {
                                                    bVar2 = bVar;
                                                    aVar3 = aVar2;
                                                    C9294N<Key, Value> c9294n2 = aVar3.f33089b;
                                                    ((AbstractC9309b0.b.a) bVar2).getClass();
                                                    C19981l.m26525g(null, "error");
                                                    throw null;
                                                }
                                            }
                                            return Unit.f64582a;
                                        }
                                        aVar4 = r11.f33016h;
                                        c8348c2 = aVar4.f33088a;
                                        c6298q.f21151a = r11;
                                        c6298q.f21152b = bVar;
                                        c6298q.f21153c = aVar4;
                                        c6298q.f21154d = c8348c2;
                                        c6298q.f21157g = 4;
                                        if (c8348c2.mo10873a(c6298q) != enumC18475a) {
                                            bVar3 = bVar;
                                            c8348c3 = c8348c2;
                                            r12 = r11;
                                            try {
                                                C9294N<Key, Value> c9294n3 = aVar4.f33089b;
                                                enumC6285D2 = EnumC6285D.REFRESH;
                                                zM13145e = c9294n3.m13145e(0, enumC6285D2, (AbstractC9309b0.b.C26106b) bVar3);
                                                c9280b = c9294n3.f33087l;
                                                c9280b.m13121b(enumC6285D2, AbstractC9345x.c.f33377c);
                                                key = ((AbstractC9309b0.b.C26106b) bVar3).f33195b;
                                                cVar = AbstractC9345x.c.f33376b;
                                                if (key == null) {
                                                    c9280b.m13121b(EnumC6285D.PREPEND, cVar);
                                                }
                                                if (((AbstractC9309b0.b.C26106b) bVar3).f33196c == null) {
                                                    c9280b.m13121b(EnumC6285D.APPEND, cVar);
                                                    break;
                                                }
                                                c8348c3.mo10874b(null);
                                                if (zM13145e) {
                                                    if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                                                        String message3 = m13132h(enumC6285D2, r12.f33009a, bVar3);
                                                        C19981l.m26525g(message3, "message");
                                                    }
                                                    aVar5 = r12.f33016h;
                                                    c8348c4 = aVar5.f33088a;
                                                    c6298q.f21151a = r12;
                                                    c6298q.f21152b = bVar3;
                                                    c6298q.f21153c = aVar5;
                                                    c6298q.f21154d = c8348c4;
                                                    c6298q.f21157g = 5;
                                                    if (c8348c4.mo10873a(c6298q) != enumC18475a) {
                                                        bVar4 = bVar3;
                                                        r13 = r12;
                                                        c8348c5 = c8348c4;
                                                        C9294N<Key, Value> c9294n4 = aVar5.f33089b;
                                                        c4677c = r13.f33015g;
                                                        bVarM13146f = c9294n4.m13146f(EnumC6285D.REFRESH, (AbstractC9309b0.b.C26106b) bVar4);
                                                        c6298q.f21151a = r13;
                                                        c6298q.f21152b = bVar4;
                                                        c6298q.f21153c = c8348c5;
                                                        c6298q.f21154d = null;
                                                        c6298q.f21157g = 6;
                                                        if (c4677c.mo6942I(bVarM13146f, c6298q) != enumC18475a) {
                                                            r15 = r13;
                                                            this = c8348c5;
                                                            Unit unit2 = Unit.f64582a;
                                                            ((InterfaceC8346a) this).mo10874b(null);
                                                            r16 = r15;
                                                        }
                                                    }
                                                } else {
                                                    r16 = r12;
                                                    if (Build.ID != null) {
                                                        r16 = r12;
                                                        if (Log.isLoggable("Paging", 2)) {
                                                            String message4 = m13132h(enumC6285D2, r12.f33009a, null);
                                                            C19981l.m26525g(message4, "message");
                                                            r16 = r12;
                                                        }
                                                    }
                                                }
                                                r16.getClass();
                                                return Unit.f64582a;
                                            } catch (Throwable th3) {
                                                c8348c3.mo10874b(null);
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                InterfaceC8346a interfaceC8346a3 = interfaceC8346a;
                                th2 = th4;
                                interfaceC8346a2 = interfaceC8346a3;
                                interfaceC8346a2.mo10874b(null);
                                throw th2;
                            }
                        }
                        return enumC18475a;
                    case 1:
                        InterfaceC8346a interfaceC8346a4 = (InterfaceC8346a) c6298q.f21153c;
                        aVar = (C9294N.a) c6298q.f21152b;
                        C9286H c9286h = c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        interfaceC8346a = interfaceC8346a4;
                        r14 = (C9286H<Key, Value>) c9286h;
                        c9294n = aVar.f33089b;
                        enumC6285D = EnumC6285D.REFRESH;
                        c6298q.f21151a = r14;
                        c6298q.f21152b = interfaceC8346a;
                        c6298q.f21153c = null;
                        c6298q.f21157g = 2;
                        if (r14.m13137j(c9294n, enumC6285D, c6298q) != enumC18475a) {
                            r10 = r14;
                            interfaceC8346a2 = interfaceC8346a;
                            Unit unit3 = Unit.f64582a;
                            interfaceC8346a2.mo10874b(null);
                            AbstractC9309b0.a aVarM13135g2 = r10.m13135g(EnumC6285D.REFRESH, r10.f33009a);
                            if (Build.ID == null) {
                            }
                            abstractC9309b0 = r10.f33010b;
                            if (z10) {
                                String message5 = "Start REFRESH with loadKey " + r10.f33009a + " on " + abstractC9309b0;
                                C19981l.m26525g(message5, "message");
                            }
                            c6298q.f21151a = r10;
                            c6298q.f21152b = null;
                            c6298q.f21157g = 3;
                            objMo1458d = abstractC9309b0.mo1458d(aVarM13135g2, c6298q);
                            if (objMo1458d != enumC18475a) {
                                r11 = r10;
                                bVar = (AbstractC9309b0.b) objMo1458d;
                                if (bVar instanceof AbstractC9309b0.b.C26106b) {
                                    if (bVar instanceof AbstractC9309b0.b.a) {
                                        if (Build.ID != null) {
                                            String message6 = m13132h(EnumC6285D.REFRESH, r11.f33009a, bVar);
                                            C19981l.m26525g(message6, "message");
                                        }
                                        aVar2 = r11.f33016h;
                                        c8348c = aVar2.f33088a;
                                        c6298q.f21151a = r11;
                                        c6298q.f21152b = bVar;
                                        c6298q.f21153c = aVar2;
                                        c6298q.f21154d = c8348c;
                                        c6298q.f21157g = 8;
                                        if (c8348c.mo10873a(c6298q) != enumC18475a) {
                                            bVar2 = bVar;
                                            aVar3 = aVar2;
                                            C9294N<Key, Value> c9294n5 = aVar3.f33089b;
                                            ((AbstractC9309b0.b.a) bVar2).getClass();
                                            C19981l.m26525g(null, "error");
                                            throw null;
                                        }
                                    }
                                    return Unit.f64582a;
                                }
                                aVar4 = r11.f33016h;
                                c8348c2 = aVar4.f33088a;
                                c6298q.f21151a = r11;
                                c6298q.f21152b = bVar;
                                c6298q.f21153c = aVar4;
                                c6298q.f21154d = c8348c2;
                                c6298q.f21157g = 4;
                                if (c8348c2.mo10873a(c6298q) != enumC18475a) {
                                    bVar3 = bVar;
                                    c8348c3 = c8348c2;
                                    r12 = r11;
                                    C9294N<Key, Value> c9294n6 = aVar4.f33089b;
                                    enumC6285D2 = EnumC6285D.REFRESH;
                                    zM13145e = c9294n6.m13145e(0, enumC6285D2, (AbstractC9309b0.b.C26106b) bVar3);
                                    c9280b = c9294n6.f33087l;
                                    c9280b.m13121b(enumC6285D2, AbstractC9345x.c.f33377c);
                                    key = ((AbstractC9309b0.b.C26106b) bVar3).f33195b;
                                    cVar = AbstractC9345x.c.f33376b;
                                    if (key == null) {
                                        c9280b.m13121b(EnumC6285D.PREPEND, cVar);
                                    }
                                    if (((AbstractC9309b0.b.C26106b) bVar3).f33196c == null) {
                                        c9280b.m13121b(EnumC6285D.APPEND, cVar);
                                        break;
                                    }
                                    c8348c3.mo10874b(null);
                                    if (zM13145e) {
                                        if (Build.ID != null) {
                                            String message7 = m13132h(enumC6285D2, r12.f33009a, bVar3);
                                            C19981l.m26525g(message7, "message");
                                        }
                                        aVar5 = r12.f33016h;
                                        c8348c4 = aVar5.f33088a;
                                        c6298q.f21151a = r12;
                                        c6298q.f21152b = bVar3;
                                        c6298q.f21153c = aVar5;
                                        c6298q.f21154d = c8348c4;
                                        c6298q.f21157g = 5;
                                        if (c8348c4.mo10873a(c6298q) != enumC18475a) {
                                            bVar4 = bVar3;
                                            r13 = r12;
                                            c8348c5 = c8348c4;
                                            C9294N<Key, Value> c9294n7 = aVar5.f33089b;
                                            c4677c = r13.f33015g;
                                            bVarM13146f = c9294n7.m13146f(EnumC6285D.REFRESH, (AbstractC9309b0.b.C26106b) bVar4);
                                            c6298q.f21151a = r13;
                                            c6298q.f21152b = bVar4;
                                            c6298q.f21153c = c8348c5;
                                            c6298q.f21154d = null;
                                            c6298q.f21157g = 6;
                                            if (c4677c.mo6942I(bVarM13146f, c6298q) != enumC18475a) {
                                                r15 = r13;
                                                this = c8348c5;
                                                Unit unit4 = Unit.f64582a;
                                                ((InterfaceC8346a) this).mo10874b(null);
                                                r16 = r15;
                                            }
                                        }
                                    } else {
                                        r16 = r12;
                                        if (Build.ID != null) {
                                            r16 = r12;
                                            if (Log.isLoggable("Paging", 2)) {
                                                String message8 = m13132h(enumC6285D2, r12.f33009a, null);
                                                C19981l.m26525g(message8, "message");
                                                r16 = r12;
                                            }
                                        }
                                    }
                                    r16.getClass();
                                    return Unit.f64582a;
                                }
                            }
                        }
                        return enumC18475a;
                    case 2:
                        interfaceC8346a2 = (InterfaceC8346a) c6298q.f21152b;
                        C9286H c9286h2 = c6298q.f21151a;
                        try {
                            C8541r.m11034b(objMo1458d);
                            r10 = c9286h2;
                            Unit unit5 = Unit.f64582a;
                            interfaceC8346a2.mo10874b(null);
                            AbstractC9309b0.a aVarM13135g3 = r10.m13135g(EnumC6285D.REFRESH, r10.f33009a);
                            if (Build.ID == null) {
                            }
                            abstractC9309b0 = r10.f33010b;
                            if (z10) {
                                String message9 = "Start REFRESH with loadKey " + r10.f33009a + " on " + abstractC9309b0;
                                C19981l.m26525g(message9, "message");
                            }
                            c6298q.f21151a = r10;
                            c6298q.f21152b = null;
                            c6298q.f21157g = 3;
                            objMo1458d = abstractC9309b0.mo1458d(aVarM13135g3, c6298q);
                            if (objMo1458d != enumC18475a) {
                                r11 = r10;
                                bVar = (AbstractC9309b0.b) objMo1458d;
                                if (bVar instanceof AbstractC9309b0.b.C26106b) {
                                    if (bVar instanceof AbstractC9309b0.b.a) {
                                        if (Build.ID != null) {
                                            String message10 = m13132h(EnumC6285D.REFRESH, r11.f33009a, bVar);
                                            C19981l.m26525g(message10, "message");
                                        }
                                        aVar2 = r11.f33016h;
                                        c8348c = aVar2.f33088a;
                                        c6298q.f21151a = r11;
                                        c6298q.f21152b = bVar;
                                        c6298q.f21153c = aVar2;
                                        c6298q.f21154d = c8348c;
                                        c6298q.f21157g = 8;
                                        if (c8348c.mo10873a(c6298q) != enumC18475a) {
                                            bVar2 = bVar;
                                            aVar3 = aVar2;
                                            C9294N<Key, Value> c9294n8 = aVar3.f33089b;
                                            ((AbstractC9309b0.b.a) bVar2).getClass();
                                            C19981l.m26525g(null, "error");
                                            throw null;
                                        }
                                    }
                                    return Unit.f64582a;
                                }
                                aVar4 = r11.f33016h;
                                c8348c2 = aVar4.f33088a;
                                c6298q.f21151a = r11;
                                c6298q.f21152b = bVar;
                                c6298q.f21153c = aVar4;
                                c6298q.f21154d = c8348c2;
                                c6298q.f21157g = 4;
                                if (c8348c2.mo10873a(c6298q) != enumC18475a) {
                                    bVar3 = bVar;
                                    c8348c3 = c8348c2;
                                    r12 = r11;
                                    C9294N<Key, Value> c9294n9 = aVar4.f33089b;
                                    enumC6285D2 = EnumC6285D.REFRESH;
                                    zM13145e = c9294n9.m13145e(0, enumC6285D2, (AbstractC9309b0.b.C26106b) bVar3);
                                    c9280b = c9294n9.f33087l;
                                    c9280b.m13121b(enumC6285D2, AbstractC9345x.c.f33377c);
                                    key = ((AbstractC9309b0.b.C26106b) bVar3).f33195b;
                                    cVar = AbstractC9345x.c.f33376b;
                                    if (key == null) {
                                        c9280b.m13121b(EnumC6285D.PREPEND, cVar);
                                    }
                                    if (((AbstractC9309b0.b.C26106b) bVar3).f33196c == null) {
                                        c9280b.m13121b(EnumC6285D.APPEND, cVar);
                                        break;
                                    }
                                    c8348c3.mo10874b(null);
                                    if (zM13145e) {
                                        if (Build.ID != null) {
                                            String message11 = m13132h(enumC6285D2, r12.f33009a, bVar3);
                                            C19981l.m26525g(message11, "message");
                                        }
                                        aVar5 = r12.f33016h;
                                        c8348c4 = aVar5.f33088a;
                                        c6298q.f21151a = r12;
                                        c6298q.f21152b = bVar3;
                                        c6298q.f21153c = aVar5;
                                        c6298q.f21154d = c8348c4;
                                        c6298q.f21157g = 5;
                                        if (c8348c4.mo10873a(c6298q) != enumC18475a) {
                                            bVar4 = bVar3;
                                            r13 = r12;
                                            c8348c5 = c8348c4;
                                            C9294N<Key, Value> c9294n10 = aVar5.f33089b;
                                            c4677c = r13.f33015g;
                                            bVarM13146f = c9294n10.m13146f(EnumC6285D.REFRESH, (AbstractC9309b0.b.C26106b) bVar4);
                                            c6298q.f21151a = r13;
                                            c6298q.f21152b = bVar4;
                                            c6298q.f21153c = c8348c5;
                                            c6298q.f21154d = null;
                                            c6298q.f21157g = 6;
                                            if (c4677c.mo6942I(bVarM13146f, c6298q) != enumC18475a) {
                                                r15 = r13;
                                                this = c8348c5;
                                                Unit unit6 = Unit.f64582a;
                                                ((InterfaceC8346a) this).mo10874b(null);
                                                r16 = r15;
                                            }
                                        }
                                    } else {
                                        r16 = r12;
                                        if (Build.ID != null) {
                                            r16 = r12;
                                            if (Log.isLoggable("Paging", 2)) {
                                                String message12 = m13132h(enumC6285D2, r12.f33009a, null);
                                                C19981l.m26525g(message12, "message");
                                                r16 = r12;
                                            }
                                        }
                                    }
                                    r16.getClass();
                                    return Unit.f64582a;
                                }
                            }
                            return enumC18475a;
                        } catch (Throwable th5) {
                            th2 = th5;
                            interfaceC8346a2.mo10874b(null);
                            throw th2;
                        }
                    case 3:
                        C9286H c9286h3 = c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        r11 = c9286h3;
                        bVar = (AbstractC9309b0.b) objMo1458d;
                        if (bVar instanceof AbstractC9309b0.b.C26106b) {
                            if (bVar instanceof AbstractC9309b0.b.a) {
                                if (Build.ID != null) {
                                    String message13 = m13132h(EnumC6285D.REFRESH, r11.f33009a, bVar);
                                    C19981l.m26525g(message13, "message");
                                }
                                aVar2 = r11.f33016h;
                                c8348c = aVar2.f33088a;
                                c6298q.f21151a = r11;
                                c6298q.f21152b = bVar;
                                c6298q.f21153c = aVar2;
                                c6298q.f21154d = c8348c;
                                c6298q.f21157g = 8;
                                if (c8348c.mo10873a(c6298q) != enumC18475a) {
                                    bVar2 = bVar;
                                    aVar3 = aVar2;
                                    C9294N<Key, Value> c9294n11 = aVar3.f33089b;
                                    ((AbstractC9309b0.b.a) bVar2).getClass();
                                    C19981l.m26525g(null, "error");
                                    throw null;
                                }
                            }
                            return Unit.f64582a;
                        }
                        aVar4 = r11.f33016h;
                        c8348c2 = aVar4.f33088a;
                        c6298q.f21151a = r11;
                        c6298q.f21152b = bVar;
                        c6298q.f21153c = aVar4;
                        c6298q.f21154d = c8348c2;
                        c6298q.f21157g = 4;
                        if (c8348c2.mo10873a(c6298q) != enumC18475a) {
                            bVar3 = bVar;
                            c8348c3 = c8348c2;
                            r12 = r11;
                            C9294N<Key, Value> c9294n12 = aVar4.f33089b;
                            enumC6285D2 = EnumC6285D.REFRESH;
                            zM13145e = c9294n12.m13145e(0, enumC6285D2, (AbstractC9309b0.b.C26106b) bVar3);
                            c9280b = c9294n12.f33087l;
                            c9280b.m13121b(enumC6285D2, AbstractC9345x.c.f33377c);
                            key = ((AbstractC9309b0.b.C26106b) bVar3).f33195b;
                            cVar = AbstractC9345x.c.f33376b;
                            if (key == null) {
                                c9280b.m13121b(EnumC6285D.PREPEND, cVar);
                            }
                            if (((AbstractC9309b0.b.C26106b) bVar3).f33196c == null) {
                                c9280b.m13121b(EnumC6285D.APPEND, cVar);
                                break;
                            }
                            c8348c3.mo10874b(null);
                            if (zM13145e) {
                                if (Build.ID != null) {
                                    String message14 = m13132h(enumC6285D2, r12.f33009a, bVar3);
                                    C19981l.m26525g(message14, "message");
                                }
                                aVar5 = r12.f33016h;
                                c8348c4 = aVar5.f33088a;
                                c6298q.f21151a = r12;
                                c6298q.f21152b = bVar3;
                                c6298q.f21153c = aVar5;
                                c6298q.f21154d = c8348c4;
                                c6298q.f21157g = 5;
                                if (c8348c4.mo10873a(c6298q) != enumC18475a) {
                                    bVar4 = bVar3;
                                    r13 = r12;
                                    c8348c5 = c8348c4;
                                    C9294N<Key, Value> c9294n13 = aVar5.f33089b;
                                    c4677c = r13.f33015g;
                                    bVarM13146f = c9294n13.m13146f(EnumC6285D.REFRESH, (AbstractC9309b0.b.C26106b) bVar4);
                                    c6298q.f21151a = r13;
                                    c6298q.f21152b = bVar4;
                                    c6298q.f21153c = c8348c5;
                                    c6298q.f21154d = null;
                                    c6298q.f21157g = 6;
                                    if (c4677c.mo6942I(bVarM13146f, c6298q) != enumC18475a) {
                                        r15 = r13;
                                        this = c8348c5;
                                        Unit unit7 = Unit.f64582a;
                                        ((InterfaceC8346a) this).mo10874b(null);
                                        r16 = r15;
                                    }
                                }
                            } else {
                                r16 = r12;
                                if (Build.ID != null) {
                                    r16 = r12;
                                    if (Log.isLoggable("Paging", 2)) {
                                        String message15 = m13132h(enumC6285D2, r12.f33009a, null);
                                        C19981l.m26525g(message15, "message");
                                        r16 = r12;
                                    }
                                }
                            }
                            r16.getClass();
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    case 4:
                        c8348c3 = c6298q.f21154d;
                        aVar4 = (C9294N.a) c6298q.f21153c;
                        bVar3 = (AbstractC9309b0.b) c6298q.f21152b;
                        C9286H c9286h4 = c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        r12 = c9286h4;
                        C9294N<Key, Value> c9294n14 = aVar4.f33089b;
                        enumC6285D2 = EnumC6285D.REFRESH;
                        zM13145e = c9294n14.m13145e(0, enumC6285D2, (AbstractC9309b0.b.C26106b) bVar3);
                        c9280b = c9294n14.f33087l;
                        c9280b.m13121b(enumC6285D2, AbstractC9345x.c.f33377c);
                        key = ((AbstractC9309b0.b.C26106b) bVar3).f33195b;
                        cVar = AbstractC9345x.c.f33376b;
                        if (key == null) {
                            c9280b.m13121b(EnumC6285D.PREPEND, cVar);
                        }
                        if (((AbstractC9309b0.b.C26106b) bVar3).f33196c == null) {
                            c9280b.m13121b(EnumC6285D.APPEND, cVar);
                            break;
                        }
                        c8348c3.mo10874b(null);
                        if (zM13145e) {
                            if (Build.ID != null) {
                                String message16 = m13132h(enumC6285D2, r12.f33009a, bVar3);
                                C19981l.m26525g(message16, "message");
                            }
                            aVar5 = r12.f33016h;
                            c8348c4 = aVar5.f33088a;
                            c6298q.f21151a = r12;
                            c6298q.f21152b = bVar3;
                            c6298q.f21153c = aVar5;
                            c6298q.f21154d = c8348c4;
                            c6298q.f21157g = 5;
                            if (c8348c4.mo10873a(c6298q) != enumC18475a) {
                                bVar4 = bVar3;
                                r13 = r12;
                                c8348c5 = c8348c4;
                                C9294N<Key, Value> c9294n15 = aVar5.f33089b;
                                c4677c = r13.f33015g;
                                bVarM13146f = c9294n15.m13146f(EnumC6285D.REFRESH, (AbstractC9309b0.b.C26106b) bVar4);
                                c6298q.f21151a = r13;
                                c6298q.f21152b = bVar4;
                                c6298q.f21153c = c8348c5;
                                c6298q.f21154d = null;
                                c6298q.f21157g = 6;
                                if (c4677c.mo6942I(bVarM13146f, c6298q) != enumC18475a) {
                                    r15 = r13;
                                    this = c8348c5;
                                    Unit unit8 = Unit.f64582a;
                                    ((InterfaceC8346a) this).mo10874b(null);
                                    r16 = r15;
                                }
                            }
                            return enumC18475a;
                        }
                        r16 = r12;
                        if (Build.ID != null) {
                            r16 = r12;
                            if (Log.isLoggable("Paging", 2)) {
                                String message17 = m13132h(enumC6285D2, r12.f33009a, null);
                                C19981l.m26525g(message17, "message");
                                r16 = r12;
                            }
                        }
                        r16.getClass();
                        return Unit.f64582a;
                    case 5:
                        C8348c c8348c6 = c6298q.f21154d;
                        aVar5 = (C9294N.a) c6298q.f21153c;
                        bVar4 = (AbstractC9309b0.b) c6298q.f21152b;
                        C9286H c9286h5 = c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        r13 = c9286h5;
                        c8348c5 = c8348c6;
                        C9294N<Key, Value> c9294n16 = aVar5.f33089b;
                        c4677c = r13.f33015g;
                        bVarM13146f = c9294n16.m13146f(EnumC6285D.REFRESH, (AbstractC9309b0.b.C26106b) bVar4);
                        c6298q.f21151a = r13;
                        c6298q.f21152b = bVar4;
                        c6298q.f21153c = c8348c5;
                        c6298q.f21154d = null;
                        c6298q.f21157g = 6;
                        if (c4677c.mo6942I(bVarM13146f, c6298q) != enumC18475a) {
                            return enumC18475a;
                        }
                        r15 = r13;
                        this = c8348c5;
                        Unit unit9 = Unit.f64582a;
                        ((InterfaceC8346a) this).mo10874b(null);
                        r16 = r15;
                        r16.getClass();
                        return Unit.f64582a;
                    case 6:
                        boolean z11 = (C9286H<Key, Value>) ((InterfaceC8346a) c6298q.f21153c);
                        C9286H c9286h6 = c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        r15 = c9286h6;
                        this = z11;
                        Unit unit10 = Unit.f64582a;
                        ((InterfaceC8346a) this).mo10874b(null);
                        r16 = r15;
                        r16.getClass();
                        return Unit.f64582a;
                    case 7:
                        C8348c c8348c7 = c6298q.f21154d;
                        C9294N.a aVar6 = (C9294N.a) c6298q.f21153c;
                        AbstractC9309b0.b bVar5 = (AbstractC9309b0.b) c6298q.f21152b;
                        C9286H c9286h7 = c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        try {
                            aVar6.f33089b.m13141a(c9286h7.f33013e.f33312a.f33317c);
                            c8348c7.mo10874b(null);
                            AbstractC9309b0.b.C26106b c26106b = (AbstractC9309b0.b.C26106b) bVar5;
                            c26106b.f33195b.getClass();
                            c26106b.f33196c.getClass();
                            return Unit.f64582a;
                        } catch (Throwable th6) {
                            c8348c7.mo10874b(null);
                            throw th6;
                        }
                    case 8:
                        C8348c c8348c8 = c6298q.f21154d;
                        aVar3 = (C9294N.a) c6298q.f21153c;
                        bVar2 = (AbstractC9309b0.b) c6298q.f21152b;
                        C8541r.m11034b(objMo1458d);
                        C9294N<Key, Value> c9294n17 = aVar3.f33089b;
                        ((AbstractC9309b0.b.a) bVar2).getClass();
                        C19981l.m26525g(null, "error");
                        throw null;
                    case 9:
                        InterfaceC8346a interfaceC8346a5 = (InterfaceC8346a) c6298q.f21151a;
                        C8541r.m11034b(objMo1458d);
                        Unit unit11 = Unit.f64582a;
                        interfaceC8346a5.mo10874b(null);
                        return Unit.f64582a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th7) {
                mo10874b(null);
                throw th7;
            }
        } catch (Throwable th8) {
            this.mo10874b(null);
            throw th8;
        }
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC9309b0.a<Key> m13135g(EnumC6285D loadType, Key key) {
        EnumC6285D enumC6285D = EnumC6285D.REFRESH;
        C6310b0 c6310b0 = this.f33011c;
        int i10 = loadType == enumC6285D ? c6310b0.f21199d : c6310b0.f21196a;
        C19981l.m26525g(loadType, "loadType");
        int i11 = C9311c0.f33201a[loadType.ordinal()];
        boolean z10 = c6310b0.f21198c;
        if (i11 == 1) {
            return new AbstractC9309b0.a.c(i10, key, z10);
        }
        if (i11 == 2) {
            if (key != null) {
                return new AbstractC9309b0.a.b(i10, key, z10);
            }
            throw new IllegalArgumentException("key cannot be null for prepend");
        }
        if (i11 != 3) {
            throw new C8537n();
        }
        if (key != null) {
            return new AbstractC9309b0.a.C26105a(i10, key, z10);
        }
        throw new IllegalArgumentException("key cannot be null for append");
    }

    /* JADX INFO: renamed from: i */
    public final Key m13136i(C9294N<Key, Value> c9294n, EnumC6285D enumC6285D, int i10, int i11) {
        int i12;
        c9294n.getClass();
        int i13 = C9294N.b.f33090a[enumC6285D.ordinal()];
        if (i13 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i13 == 2) {
            i12 = c9294n.f33082g;
        } else {
            if (i13 != 3) {
                throw new C8537n();
            }
            i12 = c9294n.f33083h;
        }
        if (i10 != i12 || (c9294n.f33087l.m13120a(enumC6285D) instanceof AbstractC9345x.a) || i11 >= this.f33011c.f21197b) {
            return null;
        }
        EnumC6285D enumC6285D2 = EnumC6285D.PREPEND;
        ArrayList arrayList = c9294n.f33078c;
        return enumC6285D == enumC6285D2 ? ((AbstractC9309b0.b.C26106b) C10083v.m14446b0(arrayList)).f33195b : ((AbstractC9309b0.b.C26106b) C10083v.m14456l0(arrayList)).f33196c;
    }

    /* JADX INFO: renamed from: j */
    public final Object m13137j(C9294N c9294n, EnumC6285D enumC6285D, AbstractC18775c abstractC18775c) {
        AbstractC9345x abstractC9345xM13120a = c9294n.f33087l.m13120a(enumC6285D);
        AbstractC9345x.b bVar = AbstractC9345x.b.f33375b;
        if (C19981l.m26521c(abstractC9345xM13120a, bVar)) {
            return Unit.f64582a;
        }
        C9280B c9280b = c9294n.f33087l;
        c9280b.m13121b(enumC6285D, bVar);
        Object objMo6942I = this.f33015g.mo6942I(new AbstractC9281C.c(c9280b.m13123d(), null), abstractC18775c);
        return objMo6942I == EnumC18475a.COROUTINE_SUSPENDED ? objMo6942I : Unit.f64582a;
    }
}
