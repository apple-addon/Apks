package p484X6;

import ai.C8541r;
import android.os.Bundle;
import android.util.Log;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.ErrorCode;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.EnumC15618e;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiKt;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import lb.C20312g;
import p000A.C0001b;
import p067D1.C0767v;
import p118F9.C1358d;
import p292Nj.C4045C0;
import p292Nj.C4060K;
import p292Nj.C4125s;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4123r;
import p306Oc.C4446c;
import p324P9.C4589a;
import p324P9.C4594f;
import p326Pb.C4603e;
import p355Qj.C4873k0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p537Zj.C8348c;
import p537Zj.C8349d;
import p655g7.C18684b;
import p712ja.C19422c;
import p779nb.AbstractC20779a;
import p974yb.C25369a;
import p974yb.C25371c;
import p974yb.C25372d;
import p994zb.C25789q;

/* JADX INFO: renamed from: X6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C7680e {

    /* JADX INFO: renamed from: a */
    public static final C7680e f26212a = new C7680e();

    /* JADX INFO: renamed from: b */
    public static final String f26213b = C7680e.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    public static final C4901y0 f26214c;

    /* JADX INFO: renamed from: d */
    public static final C4901y0 f26215d;

    /* JADX INFO: renamed from: e */
    public static final C4901y0 f26216e;

    /* JADX INFO: renamed from: f */
    public static final C4901y0 f26217f;

    /* JADX INFO: renamed from: g */
    public static final C8348c f26218g;

    /* JADX INFO: renamed from: h */
    public static InterfaceC4123r<Boolean> f26219h;

    /* JADX INFO: renamed from: i */
    public static final C4901y0 f26220i;

    /* JADX INFO: renamed from: j */
    public static final C4881o0 f26221j;

    /* JADX INFO: renamed from: k */
    public static final C4873k0 f26222k;

    static {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        f26214c = c4901y0M7132a;
        f26215d = c4901y0M7132a;
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        f26216e = c4901y0M7132a2;
        f26217f = c4901y0M7132a2;
        f26218g = C8349d.m10877a();
        f26220i = C4903z0.m7132a(Boolean.FALSE);
        C4881o0 c4881o0M7125b = C4885q0.m7125b(0, 1, null, 5);
        f26221j = c4881o0M7125b;
        f26222k = C12947Q0.m16675e(c4881o0M7125b);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m10212c(C7680e c7680e, C18684b.a aVar, AbstractC18775c abstractC18775c, int i10) {
        if ((i10 & 1) != 0) {
            aVar = C18684b.a.ORGANIC;
        }
        return c7680e.m10214b(aVar, null, abstractC18775c);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10213a(C18684b.a aVar, Bundle bundle, AbstractC18775c abstractC18775c) {
        C7676a c7676a;
        boolean zBooleanValue;
        String storeFront;
        String str;
        if (abstractC18775c instanceof C7676a) {
            c7676a = (C7676a) abstractC18775c;
            int i10 = c7676a.f26196e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7676a.f26196e = i10 - Integer.MIN_VALUE;
            } else {
                c7676a = new C7676a(this, abstractC18775c);
            }
        } else {
            c7676a = new C7676a(this, abstractC18775c);
        }
        Object objM25681f = c7676a.f26194c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7676a.f26196e;
        C4901y0 c4901y0 = f26214c;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C8541r.m11034b(objM25681f);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    storeFront = c7676a.f26193b;
                    str = c7676a.f26192a;
                    C8541r.m11034b(objM25681f);
                }
                if (!C19981l.m26521c(storeFront, objM25681f)) {
                    C4594f.m6896a(new C4589a(EnumC15618e.STORE_FRONT_UPDATE, null));
                    C19422c.f62311a.getClass();
                    C19422c.m25780f().m25683h(C19422c.f62336r, str);
                }
                return Boolean.TRUE;
            }
            C8541r.m11034b(objM25681f);
            c4901y0.setValue(null);
            f26216e.setValue(null);
            C25369a c25369a = new C25369a();
            ((C18684b) C4446c.m6770h().m26780e()).f60210b = C1358d.m2285a("dialogContext", aVar.name());
            Map<String, ? extends Object> map = ((C18684b) C4446c.m6770h().m26780e()).f60210b;
            if (map != null) {
                c25369a.f87091h = map;
            }
            C25371c.b kind = C25371c.b.Authentication;
            C19981l.m26525g(kind, "kind");
            c25369a.f87084a = kind;
            AbstractC20779a abstractC20779aM26780e = C4446c.m6770h().m26780e();
            c7676a.f26196e = 1;
            objM25681f = abstractC20779aM26780e.m27367f(c25369a, bundle, c7676a);
            if (objM25681f == enumC18475a) {
            }
            return enumC18475a;
            Objects.toString((C25372d) objM25681f);
        } catch (Exception unused) {
            new C25372d().f87095c = true;
        }
        C4901y0 c4901y1 = f26215d;
        Objects.toString(c4901y1.getValue());
        if (C4130u0.m6269m(c7676a.getContext())) {
            if (c4901y1.getValue() == Error.Success) {
                C4594f.m6896a(new C4589a(EnumC15618e.ACCOUNT_CHANGE, null));
                Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                storeFront = accountActiveAccount != null ? accountActiveAccount.getStoreFront() : null;
                C19422c c19422c = C19422c.f62311a;
                c7676a.f26192a = storeFront;
                c7676a.f26193b = storeFront;
                c7676a.f26196e = 2;
                c19422c.getClass();
                objM25681f = C19422c.m25780f().m25681f(C19422c.f62336r, c7676a);
                if (objM25681f != enumC18475a) {
                    str = storeFront;
                    if (!C19981l.m26521c(storeFront, objM25681f)) {
                        C4594f.m6896a(new C4589a(EnumC15618e.STORE_FRONT_UPDATE, null));
                        C19422c.f62311a.getClass();
                        C19422c.m25780f().m25683h(C19422c.f62336r, str);
                    }
                    return Boolean.TRUE;
                }
                return enumC18475a;
            }
            if (c4901y0.getValue() == Error.AuthCancelled) {
                if (C0001b.m7g()) {
                    C4594f.m6896a(new C4589a(EnumC15618e.ACCOUNT_CHANGE, null));
                    zBooleanValue = ((Boolean) f26220i.getValue()).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
            Objects.toString(c4901y1.getValue());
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
    
        if (p292Nj.C4101g.m6224f(r12, r2, r0) == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0183, code lost:
    
        if (p292Nj.C4101g.m6224f(r12, r2, r0) == r1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01ac, code lost:
    
        if (p292Nj.C4101g.m6224f(r12, r2, r0) == r1) goto L80;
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
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10214b(C18684b.a aVar, Bundle bundle, AbstractC18775c abstractC18775c) throws Throwable {
        C7677b c7677b;
        Throwable th2;
        ?? r11;
        Boolean bool;
        Boolean boolValueOf;
        ?? r12;
        ?? r10;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        ?? r17;
        C8348c c8348c;
        ?? r18;
        C4125s c4125s;
        ?? r19;
        InterfaceC4123r<Boolean> interfaceC4123r;
        InterfaceC4123r<Boolean> interfaceC4123r2;
        Object objMo6171l;
        ?? r110;
        ?? r20;
        UserProfile userProfile;
        if (abstractC18775c instanceof C7677b) {
            c7677b = (C7677b) abstractC18775c;
            int i10 = c7677b.f26206k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7677b.f26206k = i10 - Integer.MIN_VALUE;
            } else {
                c7677b = new C7677b(this, abstractC18775c);
            }
        } else {
            c7677b = new C7677b(this, abstractC18775c);
        }
        Object objM10213a = c7677b.f26204h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        char c10 = 0;
        ?? r21 = 0;
        c10 = 0;
        c10 = 0;
        c10 = 0;
        int i11 = 2;
        try {
            try {
                try {
                    switch (c7677b.f26206k) {
                        case 0:
                            C8541r.m11034b(objM10213a);
                            C4125s c4125s2 = new C4125s();
                            c7677b.f26197a = this;
                            c7677b.f26198b = aVar;
                            c7677b.f26199c = bundle;
                            c7677b.f26200d = c4125s2;
                            C8348c c8348c2 = f26218g;
                            c7677b.f26201e = c8348c2;
                            c7677b.f26206k = 1;
                            if (c8348c2.mo10873a(c7677b) != enumC18475a) {
                                r17 = this;
                                c8348c = c8348c2;
                                r18 = aVar;
                                c4125s = c4125s2;
                                r19 = bundle;
                                try {
                                    interfaceC4123r = f26219h;
                                    interfaceC4123r2 = interfaceC4123r;
                                    if (interfaceC4123r == null) {
                                        f26219h = c4125s;
                                        interfaceC4123r2 = c4125s;
                                    }
                                    c8348c.mo10874b(null);
                                    if (interfaceC4123r2 != c4125s) {
                                        try {
                                            c7677b.f26197a = c4125s;
                                            c7677b.f26198b = null;
                                            c7677b.f26199c = null;
                                            c7677b.f26200d = null;
                                            c7677b.f26201e = null;
                                            c7677b.f26202f = 0;
                                            c7677b.f26206k = 3;
                                            objM10213a = r17.m10213a(r18, r19, c7677b);
                                            if (objM10213a != enumC18475a) {
                                                aVar = c4125s;
                                                this = ((Boolean) objM10213a).booleanValue();
                                                if (this == 0) {
                                                    r11 = aVar;
                                                    boolValueOf = Boolean.valueOf((boolean) this);
                                                    C4045C0 c4045c0 = C4045C0.f13734a;
                                                    C7678c c7678c = new C7678c(2, null);
                                                    c7677b.f26197a = r11;
                                                    c7677b.f26198b = boolValueOf;
                                                    c7677b.f26203g = this;
                                                    c10 = 5;
                                                    c7677b.f26206k = 5;
                                                    r10 = this;
                                                    r12 = r11;
                                                    this = this;
                                                    bundle = r11;
                                                    break;
                                                } else {
                                                    this = this;
                                                    aVar = aVar;
                                                    if (!C0767v.m1394e().m26791a().isLoggedIn()) {
                                                        Unit unit = Unit.f64582a;
                                                        r11 = aVar;
                                                        boolValueOf = Boolean.valueOf((boolean) this);
                                                        C4045C0 c4045c1 = C4045C0.f13734a;
                                                        C7678c c7678c2 = new C7678c(2, null);
                                                        c7677b.f26197a = r11;
                                                        c7677b.f26198b = boolValueOf;
                                                        c7677b.f26203g = this;
                                                        c10 = 5;
                                                        c7677b.f26206k = 5;
                                                        r10 = this;
                                                        r12 = r11;
                                                        this = this;
                                                        bundle = r11;
                                                        break;
                                                    } else {
                                                        C0767v.m1394e();
                                                        long jDsid = C0767v.m1394e().m26791a().dsid();
                                                        c7677b.f26197a = aVar;
                                                        c7677b.f26203g = this;
                                                        c7677b.f26206k = 4;
                                                        objM10213a = C25789q.m32202a(jDsid, c7677b);
                                                        r20 = this;
                                                        r110 = aVar;
                                                        if (objM10213a != enumC18475a) {
                                                            userProfile = (UserProfile) objM10213a;
                                                            this = r20;
                                                            aVar = r110;
                                                            if (userProfile != null) {
                                                                C0767v.m1394e().m26797i().addProfile(userProfile);
                                                                this = r20;
                                                                aVar = r110;
                                                            }
                                                            Unit unit2 = Unit.f64582a;
                                                            r11 = aVar;
                                                            try {
                                                                boolValueOf = Boolean.valueOf((boolean) this);
                                                                C4045C0 c4045c2 = C4045C0.f13734a;
                                                                C7678c c7678c3 = new C7678c(2, null);
                                                                c7677b.f26197a = r11;
                                                                c7677b.f26198b = boolValueOf;
                                                                c7677b.f26203g = this;
                                                                c10 = 5;
                                                                c7677b.f26206k = 5;
                                                                r10 = this;
                                                                r12 = r11;
                                                                this = this;
                                                                bundle = r11;
                                                            } catch (IOException unused) {
                                                                f26214c.setValue(Error.HttpRequestFailed);
                                                                bool = Boolean.FALSE;
                                                                C4045C0 c4045c3 = C4045C0.f13734a;
                                                                C7678c c7678c4 = new C7678c(2, null);
                                                                c7677b.f26197a = r11;
                                                                c7677b.f26198b = bool;
                                                                c7677b.f26199c = null;
                                                                c7677b.f26200d = null;
                                                                c7677b.f26201e = null;
                                                                c7677b.f26202f = this;
                                                                i11 = 6;
                                                                c7677b.f26206k = 6;
                                                                r14 = this;
                                                                r13 = r11;
                                                                this = this;
                                                                bundle = r11;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (IOException unused2) {
                                            r11 = c4125s;
                                            this = 0;
                                            f26214c.setValue(Error.HttpRequestFailed);
                                            bool = Boolean.FALSE;
                                            C4045C0 c4045c4 = C4045C0.f13734a;
                                            C7678c c7678c5 = new C7678c(2, null);
                                            c7677b.f26197a = r11;
                                            c7677b.f26198b = bool;
                                            c7677b.f26199c = null;
                                            c7677b.f26200d = null;
                                            c7677b.f26201e = null;
                                            c7677b.f26202f = this;
                                            i11 = 6;
                                            c7677b.f26206k = 6;
                                            r14 = this;
                                            r13 = r11;
                                            this = this;
                                            bundle = r11;
                                            break;
                                        } catch (Throwable th3) {
                                            bundle = c4125s;
                                            th2 = th3;
                                            this = 0;
                                            C4045C0 c4045c5 = C4045C0.f13734a;
                                            C7678c c7678c6 = new C7678c(i11, null);
                                            c7677b.f26197a = bundle;
                                            c7677b.f26198b = th2;
                                            c7677b.f26199c = null;
                                            c7677b.f26200d = null;
                                            c7677b.f26201e = null;
                                            c7677b.f26202f = this;
                                            c7677b.f26206k = 7;
                                            r21 = c10;
                                            r16 = this;
                                            r15 = bundle;
                                            break;
                                        }
                                    } else {
                                        c7677b.f26197a = null;
                                        c7677b.f26198b = null;
                                        c7677b.f26199c = null;
                                        c7677b.f26200d = null;
                                        c7677b.f26201e = null;
                                        c7677b.f26206k = 2;
                                        objMo6171l = interfaceC4123r2.mo6171l(c7677b);
                                        if (objMo6171l == enumC18475a) {
                                            return objMo6171l;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    c8348c.mo10874b(null);
                                    throw th4;
                                }
                            }
                            return enumC18475a;
                        case 1:
                            c8348c = c7677b.f26201e;
                            C4125s c4125s3 = c7677b.f26200d;
                            Bundle bundle2 = c7677b.f26199c;
                            C18684b.a aVar2 = (C18684b.a) c7677b.f26198b;
                            C7680e c7680e = (C7680e) c7677b.f26197a;
                            C8541r.m11034b(objM10213a);
                            r18 = aVar2;
                            r17 = c7680e;
                            c4125s = c4125s3;
                            r19 = bundle2;
                            interfaceC4123r = f26219h;
                            interfaceC4123r2 = interfaceC4123r;
                            if (interfaceC4123r == null) {
                                f26219h = c4125s;
                                interfaceC4123r2 = c4125s;
                            }
                            c8348c.mo10874b(null);
                            if (interfaceC4123r2 != c4125s) {
                                c7677b.f26197a = c4125s;
                                c7677b.f26198b = null;
                                c7677b.f26199c = null;
                                c7677b.f26200d = null;
                                c7677b.f26201e = null;
                                c7677b.f26202f = 0;
                                c7677b.f26206k = 3;
                                objM10213a = r17.m10213a(r18, r19, c7677b);
                                if (objM10213a != enumC18475a) {
                                    aVar = c4125s;
                                    this = ((Boolean) objM10213a).booleanValue();
                                    if (this == 0) {
                                        r11 = aVar;
                                        boolValueOf = Boolean.valueOf((boolean) this);
                                        C4045C0 c4045c6 = C4045C0.f13734a;
                                        C7678c c7678c7 = new C7678c(2, null);
                                        c7677b.f26197a = r11;
                                        c7677b.f26198b = boolValueOf;
                                        c7677b.f26203g = this;
                                        c10 = 5;
                                        c7677b.f26206k = 5;
                                        r10 = this;
                                        r12 = r11;
                                        this = this;
                                        bundle = r11;
                                        break;
                                    } else {
                                        this = this;
                                        aVar = aVar;
                                        if (!C0767v.m1394e().m26791a().isLoggedIn()) {
                                            Unit unit3 = Unit.f64582a;
                                            r11 = aVar;
                                            boolValueOf = Boolean.valueOf((boolean) this);
                                            C4045C0 c4045c7 = C4045C0.f13734a;
                                            C7678c c7678c8 = new C7678c(2, null);
                                            c7677b.f26197a = r11;
                                            c7677b.f26198b = boolValueOf;
                                            c7677b.f26203g = this;
                                            c10 = 5;
                                            c7677b.f26206k = 5;
                                            r10 = this;
                                            r12 = r11;
                                            this = this;
                                            bundle = r11;
                                            break;
                                        } else {
                                            C0767v.m1394e();
                                            long jDsid2 = C0767v.m1394e().m26791a().dsid();
                                            c7677b.f26197a = aVar;
                                            c7677b.f26203g = this;
                                            c7677b.f26206k = 4;
                                            objM10213a = C25789q.m32202a(jDsid2, c7677b);
                                            r20 = this;
                                            r110 = aVar;
                                            if (objM10213a != enumC18475a) {
                                                userProfile = (UserProfile) objM10213a;
                                                this = r20;
                                                aVar = r110;
                                                if (userProfile != null) {
                                                    C0767v.m1394e().m26797i().addProfile(userProfile);
                                                    this = r20;
                                                    aVar = r110;
                                                }
                                                Unit unit4 = Unit.f64582a;
                                                r11 = aVar;
                                                boolValueOf = Boolean.valueOf((boolean) this);
                                                C4045C0 c4045c8 = C4045C0.f13734a;
                                                C7678c c7678c9 = new C7678c(2, null);
                                                c7677b.f26197a = r11;
                                                c7677b.f26198b = boolValueOf;
                                                c7677b.f26203g = this;
                                                c10 = 5;
                                                c7677b.f26206k = 5;
                                                r10 = this;
                                                r12 = r11;
                                                this = this;
                                                bundle = r11;
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                c7677b.f26197a = null;
                                c7677b.f26198b = null;
                                c7677b.f26199c = null;
                                c7677b.f26200d = null;
                                c7677b.f26201e = null;
                                c7677b.f26206k = 2;
                                objMo6171l = interfaceC4123r2.mo6171l(c7677b);
                                if (objMo6171l == enumC18475a) {
                                    return objMo6171l;
                                }
                            }
                            return enumC18475a;
                        case 2:
                            C8541r.m11034b(objM10213a);
                            return objM10213a;
                        case 3:
                            this = c7677b.f26202f;
                            aVar = (InterfaceC4123r) c7677b.f26197a;
                            try {
                                C8541r.m11034b(objM10213a);
                                aVar = aVar;
                                this = ((Boolean) objM10213a).booleanValue();
                                if (this == 0) {
                                    r11 = aVar;
                                    boolValueOf = Boolean.valueOf((boolean) this);
                                    C4045C0 c4045c9 = C4045C0.f13734a;
                                    C7678c c7678c10 = new C7678c(2, null);
                                    c7677b.f26197a = r11;
                                    c7677b.f26198b = boolValueOf;
                                    c7677b.f26203g = this;
                                    c10 = 5;
                                    c7677b.f26206k = 5;
                                    r10 = this;
                                    r12 = r11;
                                    this = this;
                                    bundle = r11;
                                    break;
                                } else {
                                    this = this;
                                    aVar = aVar;
                                    if (!C0767v.m1394e().m26791a().isLoggedIn()) {
                                        Unit unit5 = Unit.f64582a;
                                        r11 = aVar;
                                        boolValueOf = Boolean.valueOf((boolean) this);
                                        C4045C0 c4045c10 = C4045C0.f13734a;
                                        C7678c c7678c11 = new C7678c(2, null);
                                        c7677b.f26197a = r11;
                                        c7677b.f26198b = boolValueOf;
                                        c7677b.f26203g = this;
                                        c10 = 5;
                                        c7677b.f26206k = 5;
                                        r10 = this;
                                        r12 = r11;
                                        this = this;
                                        bundle = r11;
                                        break;
                                    } else {
                                        C0767v.m1394e();
                                        long jDsid3 = C0767v.m1394e().m26791a().dsid();
                                        c7677b.f26197a = aVar;
                                        c7677b.f26203g = this;
                                        c7677b.f26206k = 4;
                                        objM10213a = C25789q.m32202a(jDsid3, c7677b);
                                        r20 = this;
                                        r110 = aVar;
                                        if (objM10213a != enumC18475a) {
                                            userProfile = (UserProfile) objM10213a;
                                            this = r20;
                                            aVar = r110;
                                            if (userProfile != null) {
                                                C0767v.m1394e().m26797i().addProfile(userProfile);
                                                this = r20;
                                                aVar = r110;
                                            }
                                            Unit unit6 = Unit.f64582a;
                                            r11 = aVar;
                                            boolValueOf = Boolean.valueOf((boolean) this);
                                            C4045C0 c4045c11 = C4045C0.f13734a;
                                            C7678c c7678c12 = new C7678c(2, null);
                                            c7677b.f26197a = r11;
                                            c7677b.f26198b = boolValueOf;
                                            c7677b.f26203g = this;
                                            c10 = 5;
                                            c7677b.f26206k = 5;
                                            r10 = this;
                                            r12 = r11;
                                            this = this;
                                            bundle = r11;
                                            break;
                                        }
                                    }
                                }
                            } catch (IOException unused3) {
                                r11 = aVar;
                                f26214c.setValue(Error.HttpRequestFailed);
                                bool = Boolean.FALSE;
                                C4045C0 c4045c12 = C4045C0.f13734a;
                                C7678c c7678c13 = new C7678c(2, null);
                                c7677b.f26197a = r11;
                                c7677b.f26198b = bool;
                                c7677b.f26199c = null;
                                c7677b.f26200d = null;
                                c7677b.f26201e = null;
                                c7677b.f26202f = this;
                                i11 = 6;
                                c7677b.f26206k = 6;
                                r14 = this;
                                r13 = r11;
                                this = this;
                                bundle = r11;
                                break;
                            }
                            return enumC18475a;
                        case 4:
                            boolean z10 = c7677b.f26203g;
                            InterfaceC4123r interfaceC4123r3 = (InterfaceC4123r) c7677b.f26197a;
                            C8541r.m11034b(objM10213a);
                            r20 = z10;
                            r110 = interfaceC4123r3;
                            userProfile = (UserProfile) objM10213a;
                            this = r20;
                            aVar = r110;
                            if (userProfile != null) {
                                C0767v.m1394e().m26797i().addProfile(userProfile);
                                this = r20;
                                aVar = r110;
                            }
                            Unit unit7 = Unit.f64582a;
                            r11 = aVar;
                            boolValueOf = Boolean.valueOf((boolean) this);
                            C4045C0 c4045c13 = C4045C0.f13734a;
                            C7678c c7678c14 = new C7678c(2, null);
                            c7677b.f26197a = r11;
                            c7677b.f26198b = boolValueOf;
                            c7677b.f26203g = this;
                            c10 = 5;
                            c7677b.f26206k = 5;
                            r10 = this;
                            r12 = r11;
                            this = this;
                            bundle = r11;
                            break;
                        case 5:
                            boolean z11 = c7677b.f26203g;
                            boolValueOf = (Boolean) c7677b.f26198b;
                            InterfaceC4123r interfaceC4123r4 = (InterfaceC4123r) c7677b.f26197a;
                            C8541r.m11034b(objM10213a);
                            r10 = z11;
                            r12 = interfaceC4123r4;
                            r12.m6253u(Boolean.valueOf((boolean) r10));
                            return boolValueOf;
                        case 6:
                            int i12 = c7677b.f26202f;
                            bool = (Boolean) c7677b.f26198b;
                            InterfaceC4123r interfaceC4123r5 = (InterfaceC4123r) c7677b.f26197a;
                            C8541r.m11034b(objM10213a);
                            r14 = i12;
                            r13 = interfaceC4123r5;
                            r13.m6253u(Boolean.valueOf(r14 != 0));
                            return bool;
                        case 7:
                            int i13 = c7677b.f26202f;
                            th2 = (Throwable) c7677b.f26198b;
                            InterfaceC4123r interfaceC4123r6 = (InterfaceC4123r) c7677b.f26197a;
                            C8541r.m11034b(objM10213a);
                            r16 = i13;
                            r15 = interfaceC4123r6;
                            if (r16 != 0) {
                                r21 = 1;
                            }
                            r15.m6253u(Boolean.valueOf((boolean) r21));
                            throw th2;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                }
            } catch (Throwable th6) {
                bundle = aVar;
                th2 = th6;
            }
        } catch (Exception unused4) {
        }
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
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m10215d(AbstractC18775c abstractC18775c) {
        C7679d c7679d;
        if (abstractC18775c instanceof C7679d) {
            c7679d = (C7679d) abstractC18775c;
            int i10 = c7679d.f26211c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7679d.f26211c = i10 - Integer.MIN_VALUE;
            } else {
                c7679d = new C7679d(this, abstractC18775c);
            }
        } else {
            c7679d = new C7679d(this, abstractC18775c);
        }
        Object objM6900a = c7679d.f26209a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c7679d.f26211c;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C8541r.m11034b(objM6900a);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(objM6900a);
                }
                if (((ErrorCode) objM6900a).getValue() != Error.Success) {
                    return Unit.f64582a;
                }
                C4594f.m6896a(new C4589a(EnumC15618e.ACCOUNT_CHANGE, null));
                return Unit.f64582a;
            }
            C8541r.m11034b(objM6900a);
            C15564i.f52666a.getClass();
            AmsApi amsApi = AmsApiKt.getAmsApi();
            c7679d.f26211c = 1;
        } catch (Exception e10) {
            C4060K.m6151c(Log.e(f26213b, "AMS sign out failed", e10));
        }
        f26214c.setValue(null);
        f26216e.setValue(null);
        C20307b c20307bM1394e = C0767v.m1394e();
        c7679d.f26211c = 2;
        objM6900a = C4603e.m6900a(new C20312g(c20307bM1394e, null), c7679d);
    }
}
