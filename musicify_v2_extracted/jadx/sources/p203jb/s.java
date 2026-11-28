package p203jb;

import D1.v;
import Gj.A;
import Pb.e;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import wk.C6719i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61090a = s.class.getSimpleName();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r7 == r1) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(p150gi.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof p203jb.o
            if (r0 == 0) goto L13
            r0 = r7
            jb.o r0 = (p203jb.o) r0
            int r1 = r0.f61077c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61077c = r1
            goto L18
        L13:
            jb.o r0 = new jb.o
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f61075a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61077c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            p020ai.r.b(r7)
            goto L59
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r7)
            goto L43
        L37:
            p020ai.r.b(r7)
            r0.f61077c = r5
            java.lang.Object r7 = r6.c(r0)
            if (r7 != r1) goto L43
            goto L58
        L43:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 != 0) goto L48
            goto L62
        L48:
            D1.v.e()
            r0.f61077c = r4
            zb.r r6 = new zb.r
            r6.<init>(r7, r3)
            java.lang.Object r7 = Pb.e.b(r6, r0)
            if (r7 != r1) goto L59
        L58:
            return r1
        L59:
            com.apple.android.music.storeapi.model.responses.UserToken r7 = (com.apple.android.music.storeapi.model.responses.UserToken) r7
            if (r7 == 0) goto L62
            java.lang.String r6 = r7.getMusic_token()
            return r6
        L62:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p203jb.s.a(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (p516zb.b.a(r6, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(p150gi.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p203jb.p
            if (r0 == 0) goto L13
            r0 = r6
            jb.p r0 = (p203jb.p) r0
            int r1 = r0.f61081d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f61081d = r1
            goto L18
        L13:
            jb.p r0 = new jb.p
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f61079b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f61081d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            jb.s r5 = r0.f61078a
            p020ai.r.b(r6)
            goto L5c
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            jb.s r5 = r0.f61078a
            p020ai.r.b(r6)
            goto L48
        L3a:
            p020ai.r.b(r6)
            r0.f61078a = r5
            r0.f61081d = r4
            java.lang.Object r6 = r5.c(r0)
            if (r6 != r1) goto L48
            goto L5b
        L48:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 != 0) goto L4e
            r5 = 0
            return r5
        L4e:
            D1.v.e()
            r0.f61078a = r5
            r0.f61081d = r3
            java.io.Serializable r6 = p516zb.b.a(r6, r0)
            if (r6 != r1) goto L5c
        L5b:
            return r1
        L5c:
            java.lang.String r5 = r5.e()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p203jb.s.b(gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(c cVar) {
        q qVar;
        C6719i c6719iA;
        Object obj;
        s sVar;
        String str;
        String str2;
        String token;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f61086e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f61086e = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object objB = qVar.f61084c;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = qVar.f61086e;
        String str3 = null;
        if (i11 == 0) {
            r.b(objB);
            String key = v.e().g().getKey("jwt");
            if (key == null || (str2 = (String) p042bi.v.e0(1, A.a0(key, new String[]{"."}, 6))) == null) {
                c6719iA = null;
            } else {
                C6719i c6719i = C6719i.f82416d;
                c6719iA = C6719i.a.a(str2);
            }
            if (c6719iA != null) {
                Object objFromJson = new Gson().fromJson(c6719iA.A(), (Type) Map.class);
                l.f(objFromJson, "fromJson(...)");
                obj = ((Map) objFromJson).get("exp");
            } else {
                obj = null;
            }
            Double d10 = obj instanceof Double ? (Double) obj : null;
            boolean z10 = (d10 != null ? (long) d10.doubleValue() : Long.MAX_VALUE) < (System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + ((long) 10);
            Objects.toString(c6719iA);
            Objects.toString(obj);
            if (z10) {
                v.e().g().removeKey("jwt");
            }
            String key2 = v.e().g().getKey("jwt");
            if (key2 != null) {
                return key2;
            }
            v.e();
            qVar.f61082a = this;
            qVar.f61083b = "jwt";
            qVar.f61086e = 1;
            objB = e.b(new p516zb.e(1, null), qVar);
            if (objB == aVar) {
                return aVar;
            }
            sVar = this;
            str = "jwt";
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = qVar.f61083b;
            sVar = qVar.f61082a;
            r.b(objB);
        }
        DeveloperToken developerToken = (DeveloperToken) objB;
        if (developerToken != null && (token = developerToken.getToken()) != null) {
            v.e().g().setKey(str, token);
            str3 = token;
        }
        String str4 = sVar.f61090a;
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r7 == r2) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Music"
            boolean r1 = r7 instanceof p203jb.r
            if (r1 == 0) goto L15
            r1 = r7
            jb.r r1 = (p203jb.r) r1
            int r2 = r1.f61089c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f61089c = r2
            goto L1a
        L15:
            jb.r r1 = new jb.r
            r1.<init>(r6, r7)
        L1a:
            java.lang.Object r7 = r1.f61087a
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f61089c
            r4 = 1
            r5 = 2
            if (r3 == 0) goto L38
            if (r3 == r4) goto L34
            if (r3 != r5) goto L2c
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L77
            goto L74
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L77
            goto L59
        L38:
            p020ai.r.b(r7)
            java.lang.String r7 = r6.e()     // Catch: java.lang.Exception -> L77
            if (r7 != 0) goto L76
            lb.a r7 = Oc.c.h()     // Catch: java.lang.Exception -> L77
            r7.b()     // Catch: java.lang.Exception -> L77
            java.lang.String r7 = "music"
            boolean r7 = Gj.A.F(r0, r7, r4)     // Catch: java.lang.Exception -> L77
            if (r7 == 0) goto L5c
            r1.f61089c = r4     // Catch: java.lang.Exception -> L77
            java.lang.Object r7 = r6.a(r1)     // Catch: java.lang.Exception -> L77
            if (r7 != r2) goto L59
            goto L73
        L59:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L77
            return r7
        L5c:
            lb.a r7 = Oc.c.h()     // Catch: java.lang.Exception -> L77
            r7.b()     // Catch: java.lang.Exception -> L77
            java.lang.String r7 = "tv"
            boolean r7 = Gj.A.F(r0, r7, r4)     // Catch: java.lang.Exception -> L77
            if (r7 == 0) goto L77
            r1.f61089c = r5     // Catch: java.lang.Exception -> L77
            java.lang.Object r7 = r6.b(r1)     // Catch: java.lang.Exception -> L77
            if (r7 != r2) goto L74
        L73:
            return r2
        L74:
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L77
        L76:
            return r7
        L77:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p203jb.s.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String e() {
        Cookie cookieFindCookieByName = v.e().e().findCookieByName("media-user-token", v.e().a().dsid());
        if (cookieFindCookieByName != null && cookieFindCookieByName.expired()) {
            cookieFindCookieByName.getExpiration();
            return null;
        }
        if (cookieFindCookieByName != null) {
            return cookieFindCookieByName.getValue();
        }
        return null;
    }
}
