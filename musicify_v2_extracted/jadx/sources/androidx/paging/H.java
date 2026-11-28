package androidx.paging;

import Nj.C1699g;
import Nj.C1725t0;
import Nj.C1727u0;
import Qj.C1849y;
import Qj.InterfaceC1832g;
import T4.C2362l;
import T4.C2367q;
import T4.C2370u;
import T4.C2372w;
import android.os.Build;
import android.util.Log;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Key f32515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0<Key, Value> f32516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T4.b0 f32517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2367q f32518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2940m f32519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f32520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Pj.c f32521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N.a<Key, Value> f32522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1725t0 f32523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1849y f32524j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32525a;

        static {
            int[] iArr = new int[T4.D.values().length];
            try {
                iArr[T4.D.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[T4.D.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[T4.D.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32525a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public H(Object obj, b0 pagingSource, T4.b0 b0Var, C2367q retryFlow, d0 d0Var, G.b.a aVar) {
        kotlin.jvm.internal.l.g(pagingSource, "pagingSource");
        kotlin.jvm.internal.l.g(retryFlow, "retryFlow");
        this.f32515a = obj;
        this.f32516b = pagingSource;
        this.f32517c = b0Var;
        this.f32518d = retryFlow;
        this.f32519e = new C2940m();
        this.f32520f = new AtomicBoolean(false);
        this.f32521g = Pj.k.a(-2, 6, null);
        this.f32522h = new N.a<>(b0Var);
        C1725t0 c1725t0C = C1727u0.c();
        this.f32523i = c1725t0C;
        this.f32524j = new C1849y(T4.o0.a(new C2362l(c1725t0C, new I(this, null), null)), new K(this, null));
    }

    public static final Object a(H h3, C1849y c1849y, T4.D d10, p150gi.i iVar) {
        h3.getClass();
        InterfaceC1832g interfaceC1832gA = T4.o0.a(new C2372w(c1849y, new T4.L(null, h3, d10), null));
        T4.M m10 = new T4.M(d10, null);
        kotlin.jvm.internal.l.g(interfaceC1832gA, "<this>");
        Object objCollect = Q0.g(new Qj.m0(new C2370u(interfaceC1832gA, m10, null)), -1).collect(new T4.N(h3, d10), iVar);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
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
    public static final java.lang.Object b(androidx.paging.H r20, T4.D r21, T4.C2374y r22, kotlin.coroutines.Continuation r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.H.b(androidx.paging.H, T4.D, T4.y, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object c(H h3, T4.D d10, o0 o0Var, J j10) throws Throwable {
        h3.getClass();
        if (a.f32525a[d10.ordinal()] == 1) {
            Object objF = h3.f(j10);
            return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
        }
        if (o0Var == null) {
            throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint");
        }
        C2940m c2940m = h3.f32519e;
        c2940m.getClass();
        if (d10 == T4.D.PREPEND || d10 == T4.D.APPEND) {
            c2940m.f32813a.a(null, new C2941n(d10, o0Var));
            return Unit.f62964a;
        }
        throw new IllegalArgumentException(("invalid load type for reset: " + d10).toString());
    }

    public static final void d(H h3, Nj.G g10) {
        T4.b0 b0Var = h3.f32517c;
        C1699g.c(g10, null, null, new L(h3, null), 3);
        C1699g.c(g10, null, null, new M(h3, null), 3);
    }

    public static String h(T4.D d10, Object obj, b0.b bVar) {
        if (bVar == null) {
            return "End " + d10 + " with loadkey " + obj + ". Load CANCELLED.";
        }
        return "End " + d10 + " with loadKey " + obj + ". Returned " + bVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(p150gi.c cVar) {
        T4.P p8;
        Zj.c cVar2;
        N.a<Key, Value> aVar;
        if (cVar instanceof T4.P) {
            p8 = (T4.P) cVar;
            int i10 = p8.f20887f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                p8.f20887f = i10 - Integer.MIN_VALUE;
            } else {
                p8 = new T4.P(this, cVar);
            }
        } else {
            p8 = new T4.P(this, cVar);
        }
        Object obj = p8.f20885d;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = p8.f20887f;
        if (i11 == 0) {
            p020ai.r.b(obj);
            N.a<Key, Value> aVar3 = this.f32522h;
            cVar2 = aVar3.f32592a;
            p8.f20882a = this;
            p8.f20883b = aVar3;
            p8.f20884c = cVar2;
            p8.f20887f = 1;
            if (cVar2.a(p8) == aVar2) {
                return aVar2;
            }
            aVar = aVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Zj.c cVar3 = p8.f20884c;
            aVar = p8.f20883b;
            H<Key, Value> h3 = p8.f20882a;
            p020ai.r.b(obj);
            cVar2 = cVar3;
            this = h3;
        }
        try {
            return aVar.f32593b.a(this.f32519e.f32813a.f32818c);
        } finally {
            cVar2.b(null);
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
    public final Object f(p150gi.c cVar) throws Throwable {
        T4.Q q2;
        N.a<Key, Value> aVar;
        Zj.a aVar2;
        ?? r14;
        Throwable th2;
        Zj.a aVar3;
        N<Key, Value> n10;
        T4.D d10;
        ?? r10;
        boolean z10;
        b0<Key, Value> b0Var;
        ?? r11;
        b0.b bVar;
        N.a<Key, Value> aVar4;
        Zj.c cVar2;
        b0.b bVar2;
        N.a<Key, Value> aVar5;
        N.a<Key, Value> aVar6;
        Zj.c cVar3;
        b0.b bVar3;
        Zj.c cVar4;
        ?? r12;
        T4.D d11;
        boolean zE;
        B b10;
        Key key;
        AbstractC2950x.c cVar5;
        N.a<Key, Value> aVar7;
        Zj.c cVar6;
        b0.b bVar4;
        ?? r13;
        Zj.c cVar7;
        Pj.c cVar8;
        C.b bVarF;
        ?? r15;
        ?? r16;
        if (cVar instanceof T4.Q) {
            q2 = (T4.Q) cVar;
            int i10 = q2.f20894g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                q2.f20894g = i10 - Integer.MIN_VALUE;
            } else {
                q2 = new T4.Q(this, cVar);
            }
        } else {
            q2 = new T4.Q(this, cVar);
        }
        Object objD = q2.f20892e;
        p129fi.a aVar8 = p129fi.a.COROUTINE_SUSPENDED;
        try {
            try {
                switch (q2.f20894g) {
                    case 0:
                        p020ai.r.b(objD);
                        aVar = this.f32522h;
                        aVar2 = aVar.f32592a;
                        q2.f20888a = this;
                        q2.f20889b = aVar;
                        q2.f20890c = aVar2;
                        q2.f20894g = 1;
                        this = this;
                        if (aVar2.a(q2) != aVar8) {
                            try {
                                n10 = aVar.f32593b;
                                d10 = T4.D.REFRESH;
                                q2.f20888a = r14;
                                q2.f20889b = aVar2;
                                q2.f20890c = null;
                                q2.f20894g = 2;
                                if (r14.j(n10, d10, q2) != aVar8) {
                                    r10 = r14;
                                    aVar3 = aVar2;
                                    Unit unit = Unit.f62964a;
                                    aVar3.b(null);
                                    b0.a aVarG = r10.g(T4.D.REFRESH, r10.f32515a);
                                    z10 = Build.ID == null && Log.isLoggable("Paging", 3);
                                    b0Var = r10.f32516b;
                                    if (z10) {
                                        String message = "Start REFRESH with loadKey " + r10.f32515a + " on " + b0Var;
                                        kotlin.jvm.internal.l.g(message, "message");
                                    }
                                    q2.f20888a = r10;
                                    q2.f20889b = null;
                                    q2.f20894g = 3;
                                    objD = b0Var.d(aVarG, q2);
                                    if (objD != aVar8) {
                                        r11 = r10;
                                        bVar = (b0.b) objD;
                                        if (bVar instanceof b0.b.C0388b) {
                                            if (bVar instanceof b0.b.a) {
                                                if (Build.ID != null && Log.isLoggable("Paging", 2)) {
                                                    String message2 = h(T4.D.REFRESH, r11.f32515a, bVar);
                                                    kotlin.jvm.internal.l.g(message2, "message");
                                                }
                                                aVar4 = r11.f32522h;
                                                cVar2 = aVar4.f32592a;
                                                q2.f20888a = r11;
                                                q2.f20889b = bVar;
                                                q2.f20890c = aVar4;
                                                q2.f20891d = cVar2;
                                                q2.f20894g = 8;
                                                if (cVar2.a(q2) != aVar8) {
                                                    bVar2 = bVar;
                                                    aVar5 = aVar4;
                                                    N<Key, Value> n11 = aVar5.f32593b;
                                                    ((b0.b.a) bVar2).getClass();
                                                    kotlin.jvm.internal.l.g(null, "error");
                                                    throw null;
                                                }
                                            }
                                            return Unit.f62964a;
                                        }
                                        aVar6 = r11.f32522h;
                                        cVar3 = aVar6.f32592a;
                                        q2.f20888a = r11;
                                        q2.f20889b = bVar;
                                        q2.f20890c = aVar6;
                                        q2.f20891d = cVar3;
                                        q2.f20894g = 4;
                                        if (cVar3.a(q2) != aVar8) {
                                            bVar3 = bVar;
                                            cVar4 = cVar3;
                                            r12 = r11;
                                            try {
                                                N<Key, Value> n12 = aVar6.f32593b;
                                                d11 = T4.D.REFRESH;
                                                zE = n12.e(0, d11, (b0.b.C0388b) bVar3);
                                                b10 = n12.l;
                                                b10.b(d11, AbstractC2950x.c.f32877c);
                                                key = ((b0.b.C0388b) bVar3).f32698b;
                                                cVar5 = AbstractC2950x.c.f32876b;
                                                if (key == null) {
                                                    b10.b(T4.D.PREPEND, cVar5);
                                                }
                                                if (((b0.b.C0388b) bVar3).f32699c == null) {
                                                    b10.b(T4.D.APPEND, cVar5);
                                                    break;
                                                }
                                                cVar4.b(null);
                                                if (zE) {
                                                    if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                                                        String message3 = h(d11, r12.f32515a, bVar3);
                                                        kotlin.jvm.internal.l.g(message3, "message");
                                                    }
                                                    aVar7 = r12.f32522h;
                                                    cVar6 = aVar7.f32592a;
                                                    q2.f20888a = r12;
                                                    q2.f20889b = bVar3;
                                                    q2.f20890c = aVar7;
                                                    q2.f20891d = cVar6;
                                                    q2.f20894g = 5;
                                                    if (cVar6.a(q2) != aVar8) {
                                                        bVar4 = bVar3;
                                                        r13 = r12;
                                                        cVar7 = cVar6;
                                                        N<Key, Value> n13 = aVar7.f32593b;
                                                        cVar8 = r13.f32521g;
                                                        bVarF = n13.f(T4.D.REFRESH, (b0.b.C0388b) bVar4);
                                                        q2.f20888a = r13;
                                                        q2.f20889b = bVar4;
                                                        q2.f20890c = cVar7;
                                                        q2.f20891d = null;
                                                        q2.f20894g = 6;
                                                        if (cVar8.I(bVarF, q2) != aVar8) {
                                                            r15 = r13;
                                                            this = cVar7;
                                                            Unit unit2 = Unit.f62964a;
                                                            ((Zj.a) this).b(null);
                                                            r16 = r15;
                                                        }
                                                    }
                                                } else {
                                                    r16 = r12;
                                                    if (Build.ID != null) {
                                                        r16 = r12;
                                                        if (Log.isLoggable("Paging", 2)) {
                                                            String message4 = h(d11, r12.f32515a, null);
                                                            kotlin.jvm.internal.l.g(message4, "message");
                                                            r16 = r12;
                                                        }
                                                    }
                                                }
                                                r16.getClass();
                                                return Unit.f62964a;
                                            } catch (Throwable th3) {
                                                cVar4.b(null);
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                Zj.a aVar9 = aVar2;
                                th2 = th4;
                                aVar3 = aVar9;
                                aVar3.b(null);
                                throw th2;
                            }
                        }
                        return aVar8;
                    case 1:
                        Zj.a aVar10 = (Zj.a) q2.f20890c;
                        aVar = (N.a) q2.f20889b;
                        H h3 = q2.f20888a;
                        p020ai.r.b(objD);
                        aVar2 = aVar10;
                        r14 = (H<Key, Value>) h3;
                        n10 = aVar.f32593b;
                        d10 = T4.D.REFRESH;
                        q2.f20888a = r14;
                        q2.f20889b = aVar2;
                        q2.f20890c = null;
                        q2.f20894g = 2;
                        if (r14.j(n10, d10, q2) != aVar8) {
                            r10 = r14;
                            aVar3 = aVar2;
                            Unit unit3 = Unit.f62964a;
                            aVar3.b(null);
                            b0.a aVarG2 = r10.g(T4.D.REFRESH, r10.f32515a);
                            if (Build.ID == null) {
                            }
                            b0Var = r10.f32516b;
                            if (z10) {
                                String message5 = "Start REFRESH with loadKey " + r10.f32515a + " on " + b0Var;
                                kotlin.jvm.internal.l.g(message5, "message");
                            }
                            q2.f20888a = r10;
                            q2.f20889b = null;
                            q2.f20894g = 3;
                            objD = b0Var.d(aVarG2, q2);
                            if (objD != aVar8) {
                                r11 = r10;
                                bVar = (b0.b) objD;
                                if (bVar instanceof b0.b.C0388b) {
                                    if (bVar instanceof b0.b.a) {
                                        if (Build.ID != null) {
                                            String message6 = h(T4.D.REFRESH, r11.f32515a, bVar);
                                            kotlin.jvm.internal.l.g(message6, "message");
                                        }
                                        aVar4 = r11.f32522h;
                                        cVar2 = aVar4.f32592a;
                                        q2.f20888a = r11;
                                        q2.f20889b = bVar;
                                        q2.f20890c = aVar4;
                                        q2.f20891d = cVar2;
                                        q2.f20894g = 8;
                                        if (cVar2.a(q2) != aVar8) {
                                            bVar2 = bVar;
                                            aVar5 = aVar4;
                                            N<Key, Value> n14 = aVar5.f32593b;
                                            ((b0.b.a) bVar2).getClass();
                                            kotlin.jvm.internal.l.g(null, "error");
                                            throw null;
                                        }
                                    }
                                    return Unit.f62964a;
                                }
                                aVar6 = r11.f32522h;
                                cVar3 = aVar6.f32592a;
                                q2.f20888a = r11;
                                q2.f20889b = bVar;
                                q2.f20890c = aVar6;
                                q2.f20891d = cVar3;
                                q2.f20894g = 4;
                                if (cVar3.a(q2) != aVar8) {
                                    bVar3 = bVar;
                                    cVar4 = cVar3;
                                    r12 = r11;
                                    N<Key, Value> n15 = aVar6.f32593b;
                                    d11 = T4.D.REFRESH;
                                    zE = n15.e(0, d11, (b0.b.C0388b) bVar3);
                                    b10 = n15.l;
                                    b10.b(d11, AbstractC2950x.c.f32877c);
                                    key = ((b0.b.C0388b) bVar3).f32698b;
                                    cVar5 = AbstractC2950x.c.f32876b;
                                    if (key == null) {
                                        b10.b(T4.D.PREPEND, cVar5);
                                    }
                                    if (((b0.b.C0388b) bVar3).f32699c == null) {
                                        b10.b(T4.D.APPEND, cVar5);
                                        break;
                                    }
                                    cVar4.b(null);
                                    if (zE) {
                                        if (Build.ID != null) {
                                            String message7 = h(d11, r12.f32515a, bVar3);
                                            kotlin.jvm.internal.l.g(message7, "message");
                                        }
                                        aVar7 = r12.f32522h;
                                        cVar6 = aVar7.f32592a;
                                        q2.f20888a = r12;
                                        q2.f20889b = bVar3;
                                        q2.f20890c = aVar7;
                                        q2.f20891d = cVar6;
                                        q2.f20894g = 5;
                                        if (cVar6.a(q2) != aVar8) {
                                            bVar4 = bVar3;
                                            r13 = r12;
                                            cVar7 = cVar6;
                                            N<Key, Value> n16 = aVar7.f32593b;
                                            cVar8 = r13.f32521g;
                                            bVarF = n16.f(T4.D.REFRESH, (b0.b.C0388b) bVar4);
                                            q2.f20888a = r13;
                                            q2.f20889b = bVar4;
                                            q2.f20890c = cVar7;
                                            q2.f20891d = null;
                                            q2.f20894g = 6;
                                            if (cVar8.I(bVarF, q2) != aVar8) {
                                                r15 = r13;
                                                this = cVar7;
                                                Unit unit4 = Unit.f62964a;
                                                ((Zj.a) this).b(null);
                                                r16 = r15;
                                            }
                                        }
                                    } else {
                                        r16 = r12;
                                        if (Build.ID != null) {
                                            r16 = r12;
                                            if (Log.isLoggable("Paging", 2)) {
                                                String message8 = h(d11, r12.f32515a, null);
                                                kotlin.jvm.internal.l.g(message8, "message");
                                                r16 = r12;
                                            }
                                        }
                                    }
                                    r16.getClass();
                                    return Unit.f62964a;
                                }
                            }
                        }
                        return aVar8;
                    case 2:
                        aVar3 = (Zj.a) q2.f20889b;
                        H h10 = q2.f20888a;
                        try {
                            p020ai.r.b(objD);
                            r10 = h10;
                            Unit unit5 = Unit.f62964a;
                            aVar3.b(null);
                            b0.a aVarG3 = r10.g(T4.D.REFRESH, r10.f32515a);
                            if (Build.ID == null) {
                            }
                            b0Var = r10.f32516b;
                            if (z10) {
                                String message9 = "Start REFRESH with loadKey " + r10.f32515a + " on " + b0Var;
                                kotlin.jvm.internal.l.g(message9, "message");
                            }
                            q2.f20888a = r10;
                            q2.f20889b = null;
                            q2.f20894g = 3;
                            objD = b0Var.d(aVarG3, q2);
                            if (objD != aVar8) {
                                r11 = r10;
                                bVar = (b0.b) objD;
                                if (bVar instanceof b0.b.C0388b) {
                                    if (bVar instanceof b0.b.a) {
                                        if (Build.ID != null) {
                                            String message10 = h(T4.D.REFRESH, r11.f32515a, bVar);
                                            kotlin.jvm.internal.l.g(message10, "message");
                                        }
                                        aVar4 = r11.f32522h;
                                        cVar2 = aVar4.f32592a;
                                        q2.f20888a = r11;
                                        q2.f20889b = bVar;
                                        q2.f20890c = aVar4;
                                        q2.f20891d = cVar2;
                                        q2.f20894g = 8;
                                        if (cVar2.a(q2) != aVar8) {
                                            bVar2 = bVar;
                                            aVar5 = aVar4;
                                            N<Key, Value> n17 = aVar5.f32593b;
                                            ((b0.b.a) bVar2).getClass();
                                            kotlin.jvm.internal.l.g(null, "error");
                                            throw null;
                                        }
                                    }
                                    return Unit.f62964a;
                                }
                                aVar6 = r11.f32522h;
                                cVar3 = aVar6.f32592a;
                                q2.f20888a = r11;
                                q2.f20889b = bVar;
                                q2.f20890c = aVar6;
                                q2.f20891d = cVar3;
                                q2.f20894g = 4;
                                if (cVar3.a(q2) != aVar8) {
                                    bVar3 = bVar;
                                    cVar4 = cVar3;
                                    r12 = r11;
                                    N<Key, Value> n18 = aVar6.f32593b;
                                    d11 = T4.D.REFRESH;
                                    zE = n18.e(0, d11, (b0.b.C0388b) bVar3);
                                    b10 = n18.l;
                                    b10.b(d11, AbstractC2950x.c.f32877c);
                                    key = ((b0.b.C0388b) bVar3).f32698b;
                                    cVar5 = AbstractC2950x.c.f32876b;
                                    if (key == null) {
                                        b10.b(T4.D.PREPEND, cVar5);
                                    }
                                    if (((b0.b.C0388b) bVar3).f32699c == null) {
                                        b10.b(T4.D.APPEND, cVar5);
                                        break;
                                    }
                                    cVar4.b(null);
                                    if (zE) {
                                        if (Build.ID != null) {
                                            String message11 = h(d11, r12.f32515a, bVar3);
                                            kotlin.jvm.internal.l.g(message11, "message");
                                        }
                                        aVar7 = r12.f32522h;
                                        cVar6 = aVar7.f32592a;
                                        q2.f20888a = r12;
                                        q2.f20889b = bVar3;
                                        q2.f20890c = aVar7;
                                        q2.f20891d = cVar6;
                                        q2.f20894g = 5;
                                        if (cVar6.a(q2) != aVar8) {
                                            bVar4 = bVar3;
                                            r13 = r12;
                                            cVar7 = cVar6;
                                            N<Key, Value> n19 = aVar7.f32593b;
                                            cVar8 = r13.f32521g;
                                            bVarF = n19.f(T4.D.REFRESH, (b0.b.C0388b) bVar4);
                                            q2.f20888a = r13;
                                            q2.f20889b = bVar4;
                                            q2.f20890c = cVar7;
                                            q2.f20891d = null;
                                            q2.f20894g = 6;
                                            if (cVar8.I(bVarF, q2) != aVar8) {
                                                r15 = r13;
                                                this = cVar7;
                                                Unit unit6 = Unit.f62964a;
                                                ((Zj.a) this).b(null);
                                                r16 = r15;
                                            }
                                        }
                                    } else {
                                        r16 = r12;
                                        if (Build.ID != null) {
                                            r16 = r12;
                                            if (Log.isLoggable("Paging", 2)) {
                                                String message12 = h(d11, r12.f32515a, null);
                                                kotlin.jvm.internal.l.g(message12, "message");
                                                r16 = r12;
                                            }
                                        }
                                    }
                                    r16.getClass();
                                    return Unit.f62964a;
                                }
                            }
                            return aVar8;
                        } catch (Throwable th5) {
                            th2 = th5;
                            aVar3.b(null);
                            throw th2;
                        }
                    case 3:
                        H h11 = q2.f20888a;
                        p020ai.r.b(objD);
                        r11 = h11;
                        bVar = (b0.b) objD;
                        if (bVar instanceof b0.b.C0388b) {
                            if (bVar instanceof b0.b.a) {
                                if (Build.ID != null) {
                                    String message13 = h(T4.D.REFRESH, r11.f32515a, bVar);
                                    kotlin.jvm.internal.l.g(message13, "message");
                                }
                                aVar4 = r11.f32522h;
                                cVar2 = aVar4.f32592a;
                                q2.f20888a = r11;
                                q2.f20889b = bVar;
                                q2.f20890c = aVar4;
                                q2.f20891d = cVar2;
                                q2.f20894g = 8;
                                if (cVar2.a(q2) != aVar8) {
                                    bVar2 = bVar;
                                    aVar5 = aVar4;
                                    N<Key, Value> n110 = aVar5.f32593b;
                                    ((b0.b.a) bVar2).getClass();
                                    kotlin.jvm.internal.l.g(null, "error");
                                    throw null;
                                }
                            }
                            return Unit.f62964a;
                        }
                        aVar6 = r11.f32522h;
                        cVar3 = aVar6.f32592a;
                        q2.f20888a = r11;
                        q2.f20889b = bVar;
                        q2.f20890c = aVar6;
                        q2.f20891d = cVar3;
                        q2.f20894g = 4;
                        if (cVar3.a(q2) != aVar8) {
                            bVar3 = bVar;
                            cVar4 = cVar3;
                            r12 = r11;
                            N<Key, Value> n111 = aVar6.f32593b;
                            d11 = T4.D.REFRESH;
                            zE = n111.e(0, d11, (b0.b.C0388b) bVar3);
                            b10 = n111.l;
                            b10.b(d11, AbstractC2950x.c.f32877c);
                            key = ((b0.b.C0388b) bVar3).f32698b;
                            cVar5 = AbstractC2950x.c.f32876b;
                            if (key == null) {
                                b10.b(T4.D.PREPEND, cVar5);
                            }
                            if (((b0.b.C0388b) bVar3).f32699c == null) {
                                b10.b(T4.D.APPEND, cVar5);
                                break;
                            }
                            cVar4.b(null);
                            if (zE) {
                                if (Build.ID != null) {
                                    String message14 = h(d11, r12.f32515a, bVar3);
                                    kotlin.jvm.internal.l.g(message14, "message");
                                }
                                aVar7 = r12.f32522h;
                                cVar6 = aVar7.f32592a;
                                q2.f20888a = r12;
                                q2.f20889b = bVar3;
                                q2.f20890c = aVar7;
                                q2.f20891d = cVar6;
                                q2.f20894g = 5;
                                if (cVar6.a(q2) != aVar8) {
                                    bVar4 = bVar3;
                                    r13 = r12;
                                    cVar7 = cVar6;
                                    N<Key, Value> n112 = aVar7.f32593b;
                                    cVar8 = r13.f32521g;
                                    bVarF = n112.f(T4.D.REFRESH, (b0.b.C0388b) bVar4);
                                    q2.f20888a = r13;
                                    q2.f20889b = bVar4;
                                    q2.f20890c = cVar7;
                                    q2.f20891d = null;
                                    q2.f20894g = 6;
                                    if (cVar8.I(bVarF, q2) != aVar8) {
                                        r15 = r13;
                                        this = cVar7;
                                        Unit unit7 = Unit.f62964a;
                                        ((Zj.a) this).b(null);
                                        r16 = r15;
                                    }
                                }
                            } else {
                                r16 = r12;
                                if (Build.ID != null) {
                                    r16 = r12;
                                    if (Log.isLoggable("Paging", 2)) {
                                        String message15 = h(d11, r12.f32515a, null);
                                        kotlin.jvm.internal.l.g(message15, "message");
                                        r16 = r12;
                                    }
                                }
                            }
                            r16.getClass();
                            return Unit.f62964a;
                        }
                        return aVar8;
                    case 4:
                        cVar4 = q2.f20891d;
                        aVar6 = (N.a) q2.f20890c;
                        bVar3 = (b0.b) q2.f20889b;
                        H h12 = q2.f20888a;
                        p020ai.r.b(objD);
                        r12 = h12;
                        N<Key, Value> n113 = aVar6.f32593b;
                        d11 = T4.D.REFRESH;
                        zE = n113.e(0, d11, (b0.b.C0388b) bVar3);
                        b10 = n113.l;
                        b10.b(d11, AbstractC2950x.c.f32877c);
                        key = ((b0.b.C0388b) bVar3).f32698b;
                        cVar5 = AbstractC2950x.c.f32876b;
                        if (key == null) {
                            b10.b(T4.D.PREPEND, cVar5);
                        }
                        if (((b0.b.C0388b) bVar3).f32699c == null) {
                            b10.b(T4.D.APPEND, cVar5);
                            break;
                        }
                        cVar4.b(null);
                        if (zE) {
                            if (Build.ID != null) {
                                String message16 = h(d11, r12.f32515a, bVar3);
                                kotlin.jvm.internal.l.g(message16, "message");
                            }
                            aVar7 = r12.f32522h;
                            cVar6 = aVar7.f32592a;
                            q2.f20888a = r12;
                            q2.f20889b = bVar3;
                            q2.f20890c = aVar7;
                            q2.f20891d = cVar6;
                            q2.f20894g = 5;
                            if (cVar6.a(q2) != aVar8) {
                                bVar4 = bVar3;
                                r13 = r12;
                                cVar7 = cVar6;
                                N<Key, Value> n114 = aVar7.f32593b;
                                cVar8 = r13.f32521g;
                                bVarF = n114.f(T4.D.REFRESH, (b0.b.C0388b) bVar4);
                                q2.f20888a = r13;
                                q2.f20889b = bVar4;
                                q2.f20890c = cVar7;
                                q2.f20891d = null;
                                q2.f20894g = 6;
                                if (cVar8.I(bVarF, q2) != aVar8) {
                                    r15 = r13;
                                    this = cVar7;
                                    Unit unit8 = Unit.f62964a;
                                    ((Zj.a) this).b(null);
                                    r16 = r15;
                                }
                            }
                            return aVar8;
                        }
                        r16 = r12;
                        if (Build.ID != null) {
                            r16 = r12;
                            if (Log.isLoggable("Paging", 2)) {
                                String message17 = h(d11, r12.f32515a, null);
                                kotlin.jvm.internal.l.g(message17, "message");
                                r16 = r12;
                            }
                        }
                        r16.getClass();
                        return Unit.f62964a;
                    case 5:
                        Zj.c cVar9 = q2.f20891d;
                        aVar7 = (N.a) q2.f20890c;
                        bVar4 = (b0.b) q2.f20889b;
                        H h13 = q2.f20888a;
                        p020ai.r.b(objD);
                        r13 = h13;
                        cVar7 = cVar9;
                        N<Key, Value> n115 = aVar7.f32593b;
                        cVar8 = r13.f32521g;
                        bVarF = n115.f(T4.D.REFRESH, (b0.b.C0388b) bVar4);
                        q2.f20888a = r13;
                        q2.f20889b = bVar4;
                        q2.f20890c = cVar7;
                        q2.f20891d = null;
                        q2.f20894g = 6;
                        if (cVar8.I(bVarF, q2) != aVar8) {
                            return aVar8;
                        }
                        r15 = r13;
                        this = cVar7;
                        Unit unit9 = Unit.f62964a;
                        ((Zj.a) this).b(null);
                        r16 = r15;
                        r16.getClass();
                        return Unit.f62964a;
                    case 6:
                        boolean z11 = (H<Key, Value>) ((Zj.a) q2.f20890c);
                        H h14 = q2.f20888a;
                        p020ai.r.b(objD);
                        r15 = h14;
                        this = z11;
                        Unit unit10 = Unit.f62964a;
                        ((Zj.a) this).b(null);
                        r16 = r15;
                        r16.getClass();
                        return Unit.f62964a;
                    case 7:
                        Zj.c cVar10 = q2.f20891d;
                        N.a aVar11 = (N.a) q2.f20890c;
                        b0.b bVar5 = (b0.b) q2.f20889b;
                        H h15 = q2.f20888a;
                        p020ai.r.b(objD);
                        try {
                            aVar11.f32593b.a(h15.f32519e.f32813a.f32818c);
                            cVar10.b(null);
                            b0.b.C0388b c0388b = (b0.b.C0388b) bVar5;
                            c0388b.f32698b.getClass();
                            c0388b.f32699c.getClass();
                            return Unit.f62964a;
                        } catch (Throwable th6) {
                            cVar10.b(null);
                            throw th6;
                        }
                    case 8:
                        Zj.c cVar11 = q2.f20891d;
                        aVar5 = (N.a) q2.f20890c;
                        bVar2 = (b0.b) q2.f20889b;
                        p020ai.r.b(objD);
                        N<Key, Value> n116 = aVar5.f32593b;
                        ((b0.b.a) bVar2).getClass();
                        kotlin.jvm.internal.l.g(null, "error");
                        throw null;
                    case 9:
                        Zj.a aVar12 = (Zj.a) q2.f20888a;
                        p020ai.r.b(objD);
                        Unit unit11 = Unit.f62964a;
                        aVar12.b(null);
                        return Unit.f62964a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th7) {
                b(null);
                throw th7;
            }
        } catch (Throwable th8) {
            this.b(null);
            throw th8;
        }
    }

    public final b0.a<Key> g(T4.D loadType, Key key) {
        T4.D d10 = T4.D.REFRESH;
        T4.b0 b0Var = this.f32517c;
        int i10 = loadType == d10 ? b0Var.f20935d : b0Var.f20932a;
        kotlin.jvm.internal.l.g(loadType, "loadType");
        int i11 = c0.f32704a[loadType.ordinal()];
        boolean z10 = b0Var.f20934c;
        if (i11 == 1) {
            return new b0.a.c(i10, key, z10);
        }
        if (i11 == 2) {
            if (key != null) {
                return new b0.a.b(i10, key, z10);
            }
            throw new IllegalArgumentException("key cannot be null for prepend");
        }
        if (i11 != 3) {
            throw new p020ai.n();
        }
        if (key != null) {
            return new b0.a.C0387a(i10, key, z10);
        }
        throw new IllegalArgumentException("key cannot be null for append");
    }

    public final Key i(N<Key, Value> n10, T4.D d10, int i10, int i11) {
        int i12;
        n10.getClass();
        int i13 = N.b.f32594a[d10.ordinal()];
        if (i13 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i13 == 2) {
            i12 = n10.f32587g;
        } else {
            if (i13 != 3) {
                throw new p020ai.n();
            }
            i12 = n10.f32588h;
        }
        if (i10 != i12 || (n10.l.a(d10) instanceof AbstractC2950x.a) || i11 >= this.f32517c.f20933b) {
            return null;
        }
        T4.D d11 = T4.D.PREPEND;
        ArrayList arrayList = n10.f32583c;
        return d10 == d11 ? ((b0.b.C0388b) p042bi.v.b0(arrayList)).f32698b : ((b0.b.C0388b) p042bi.v.l0(arrayList)).f32699c;
    }

    public final Object j(N n10, T4.D d10, p150gi.c cVar) {
        AbstractC2950x abstractC2950xA = n10.l.a(d10);
        AbstractC2950x.b bVar = AbstractC2950x.b.f32875b;
        if (kotlin.jvm.internal.l.c(abstractC2950xA, bVar)) {
            return Unit.f62964a;
        }
        B b10 = n10.l;
        b10.b(d10, bVar);
        Object objI = this.f32521g.I(new C.c(b10.d(), null), cVar);
        return objI == p129fi.a.COROUTINE_SUSPENDED ? objI : Unit.f62964a;
    }
}
