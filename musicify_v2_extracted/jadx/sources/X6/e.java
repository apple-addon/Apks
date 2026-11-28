package X6;

import D1.v;
import Nj.C1727u0;
import Nj.r;
import Qj.k0;
import Qj.o0;
import Qj.q0;
import Qj.y0;
import Qj.z0;
import android.os.Bundle;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.Error;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p202ja.C5107c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f25863a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f25864b = e.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y0 f25865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y0 f25866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final y0 f25867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y0 f25868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Zj.c f25869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static r<Boolean> f25870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final y0 f25871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final o0 f25872j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k0 f25873k;

    static {
        y0 y0VarA = z0.a(null);
        f25865c = y0VarA;
        f25866d = y0VarA;
        y0 y0VarA2 = z0.a(null);
        f25867e = y0VarA2;
        f25868f = y0VarA2;
        f25869g = Zj.d.a();
        f25871i = z0.a(Boolean.FALSE);
        o0 o0VarB = q0.b(0, 1, null, 5);
        f25872j = o0VarB;
        f25873k = Q0.e(o0VarB);
    }

    public static /* synthetic */ Object c(e eVar, g7.b.a aVar, p150gi.c cVar, int i10) {
        if ((i10 & 1) != 0) {
            aVar = g7.b.a.ORGANIC;
        }
        return eVar.b(aVar, null, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(g7.b.a aVar, Bundle bundle, p150gi.c cVar) {
        a aVar2;
        boolean zBooleanValue;
        String storeFront;
        String str;
        if (cVar instanceof a) {
            aVar2 = (a) cVar;
            int i10 = aVar2.f25847e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f25847e = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(this, cVar);
            }
        } else {
            aVar2 = new a(this, cVar);
        }
        Object objF = aVar2.f25845c;
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar2.f25847e;
        y0 y0Var = f25865c;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    p020ai.r.b(objF);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    storeFront = aVar2.f25844b;
                    str = aVar2.f25843a;
                    p020ai.r.b(objF);
                }
                if (!l.c(storeFront, objF)) {
                    P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE, null));
                    C5107c.f60731a.getClass();
                    C5107c.f().h(C5107c.f60755r, str);
                }
                return Boolean.TRUE;
            }
            p020ai.r.b(objF);
            y0Var.setValue(null);
            f25867e.setValue(null);
            p496yb.a aVar4 = new p496yb.a();
            ((p139g7.b) Oc.c.h().e()).f58655b = F9.d.a("dialogContext", aVar.name());
            Map<String, ? extends Object> map = ((p139g7.b) Oc.c.h().e()).f58655b;
            if (map != null) {
                aVar4.f85198h = map;
            }
            yb.c.b kind = yb.c.b.Authentication;
            l.g(kind, "kind");
            aVar4.f85191a = kind;
            p280nb.a aVarE = Oc.c.h().e();
            aVar2.f25847e = 1;
            objF = aVarE.f(aVar4, bundle, aVar2);
            if (objF == aVar3) {
            }
            return aVar3;
            Objects.toString((p496yb.d) objF);
        } catch (Exception unused) {
            new p496yb.d().f85202c = true;
        }
        y0 y0Var2 = f25866d;
        Objects.toString(y0Var2.getValue());
        if (C1727u0.m(aVar2.getContext())) {
            if (y0Var2.getValue() == Error.Success) {
                P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE, null));
                Account accountActiveAccount = v.e().a().activeAccount();
                storeFront = accountActiveAccount != null ? accountActiveAccount.getStoreFront() : null;
                C5107c c5107c = C5107c.f60731a;
                aVar2.f25843a = storeFront;
                aVar2.f25844b = storeFront;
                aVar2.f25847e = 2;
                c5107c.getClass();
                objF = C5107c.f().f(C5107c.f60755r, aVar2);
                if (objF != aVar3) {
                    str = storeFront;
                    if (!l.c(storeFront, objF)) {
                        P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE, null));
                        C5107c.f60731a.getClass();
                        C5107c.f().h(C5107c.f60755r, str);
                    }
                    return Boolean.TRUE;
                }
                return aVar3;
            }
            if (y0Var.getValue() == Error.AuthCancelled) {
                if (A.b.g()) {
                    P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE, null));
                    zBooleanValue = ((Boolean) f25871i.getValue()).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
            Objects.toString(y0Var2.getValue());
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b5 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #3 {all -> 0x00b9, blocks: (B:31:0x00b1, B:33:0x00b5), top: B:95:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: all -> 0x0065, Exception -> 0x0133, TRY_ENTER, TryCatch #2 {all -> 0x0065, blocks: (B:16:0x0060, B:54:0x0122, B:56:0x0126, B:57:0x0131, B:21:0x0071, B:47:0x00ee, B:49:0x00f6, B:51:0x0104), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0104 A[Catch: all -> 0x0065, Exception -> 0x0133, TryCatch #2 {all -> 0x0065, blocks: (B:16:0x0060, B:54:0x0122, B:56:0x0126, B:57:0x0131, B:21:0x0071, B:47:0x00ee, B:49:0x00f6, B:51:0x0104), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0120  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122 A[Catch: all -> 0x0065, Exception -> 0x0133, PHI: r9 r10 r12
      0x0122: PHI (r9v27 ??) = (r9v39 ??), (r9v40 ??) binds: [B:52:0x011e, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r10v23 ??) = (r10v32 ??), (r10v33 ??) binds: [B:52:0x011e, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0122: PHI (r12v17 java.lang.Object) = (r12v16 java.lang.Object), (r12v1 java.lang.Object) binds: [B:52:0x011e, B:16:0x0060] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0065, blocks: (B:16:0x0060, B:54:0x0122, B:56:0x0126, B:57:0x0131, B:21:0x0071, B:47:0x00ee, B:49:0x00f6, B:51:0x0104), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0126 A[Catch: all -> 0x0065, Exception -> 0x0133, TryCatch #2 {all -> 0x0065, blocks: (B:16:0x0060, B:54:0x0122, B:56:0x0126, B:57:0x0131, B:21:0x0071, B:47:0x00ee, B:49:0x00f6, B:51:0x0104), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0131 A[Catch: all -> 0x0065, Exception -> 0x0133, PHI: r9 r10
      0x0131: PHI (r9v26 'this' ??) = (r9v41 'this' ??), (r9v42 'this' ??), (r9v43 'this' ??) binds: [B:50:0x0102, B:55:0x0124, B:56:0x0126] A[DONT_GENERATE, DONT_INLINE]
      0x0131: PHI (r10v22 ??) = (r10v34 ??), (r10v35 ??), (r10v36 ??) binds: [B:50:0x0102, B:55:0x0124, B:56:0x0126] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0065, blocks: (B:16:0x0060, B:54:0x0122, B:56:0x0126, B:57:0x0131, B:21:0x0071, B:47:0x00ee, B:49:0x00f6, B:51:0x0104), top: B:90:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0133 A[PHI: r9 r10
      0x0133: PHI (r9v7 'this' ??) = (r9v1 'this' ??), (r9v24 'this' ??), (r9v26 'this' ??) binds: [B:87:0x0133, B:48:0x00f4, B:57:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0133: PHI (r10v8 ??) = (r10v1 ??), (r10v19 ??), (r10v22 ??) binds: [B:87:0x0133, B:48:0x00f4, B:57:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:99:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014c, code lost:
    
        if (Nj.C1699g.f(r12, r2, r0) == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0183, code lost:
    
        if (Nj.C1699g.f(r12, r2, r0) == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ac, code lost:
    
        if (Nj.C1699g.f(r12, r2, r0) == r1) goto L80;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [g7.b$a, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r11v10, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r11v11, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r11v9, types: [Nj.r] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [g7.b$a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [X6.e] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v0, types: [X6.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v25, types: [int] */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37 */
    /* JADX WARN: Type inference failed for: r9v38 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(g7.b.a r10, android.os.Bundle r11, p150gi.c r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X6.e.b(g7.b$a, android.os.Bundle, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r5.signOut(r0) == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r5 == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        return r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(p150gi.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof X6.d
            if (r0 == 0) goto L13
            r0 = r6
            X6.d r0 = (X6.d) r0
            int r1 = r0.f25862c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25862c = r1
            goto L18
        L13:
            X6.d r0 = new X6.d
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.f25860a
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f25862c
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L39
            if (r1 == r3) goto L33
            if (r1 != r4) goto L2b
            p020ai.r.b(r5)
            goto L75
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p020ai.r.b(r5)     // Catch: java.lang.Exception -> L37
            goto L59
        L37:
            r5 = move-exception
            goto L4e
        L39:
            p020ai.r.b(r5)
            com.apple.android.music.utils.i r5 = com.apple.android.music.utils.C4153i.f51285a
            r5.getClass()
            com.apple.mediaservices.amsfacade.AmsApi r5 = com.apple.mediaservices.amsfacade.AmsApiKt.getAmsApi()     // Catch: java.lang.Exception -> L37
            r0.f25862c = r3     // Catch: java.lang.Exception -> L37
            java.lang.Object r5 = r5.signOut(r0)     // Catch: java.lang.Exception -> L37
            if (r5 != r6) goto L59
            goto L74
        L4e:
            java.lang.String r1 = X6.e.f25864b
            java.lang.String r3 = "AMS sign out failed"
            int r5 = android.util.Log.e(r1, r3, r5)
            Nj.K.c(r5)
        L59:
            Qj.y0 r5 = X6.e.f25865c
            r5.setValue(r2)
            Qj.y0 r5 = X6.e.f25867e
            r5.setValue(r2)
            lb.b r5 = D1.v.e()
            r0.f25862c = r4
            lb.g r1 = new lb.g
            r1.<init>(r5, r2)
            java.lang.Object r5 = Pb.e.a(r1, r0)
            if (r5 != r6) goto L75
        L74:
            return r6
        L75:
            com.apple.android.music.storeapi.model.ErrorCode r5 = (com.apple.android.music.storeapi.model.ErrorCode) r5
            com.apple.android.music.storeapi.model.Error r5 = r5.getValue()
            com.apple.android.music.storeapi.model.Error r6 = com.apple.android.music.storeapi.model.Error.Success
            if (r5 == r6) goto L82
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L82:
            P9.a r5 = new P9.a
            com.apple.android.music.viewmodel.e r6 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE
            r5.<init>(r6, r2)
            P9.f.a(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X6.e.d(gi.c):java.lang.Object");
    }
}
