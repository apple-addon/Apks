package p713jb;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.model.Cookie;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.applemediaservices.onboardingkit.p587ui.BuildConfig;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1708A;
import p306Oc.C4446c;
import p326Pb.C4603e;
import p939wk.C24745i;
import p994zb.C25777e;
import p994zb.C25790r;

/* JADX INFO: renamed from: jb.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19494s {

    /* JADX INFO: renamed from: a */
    public final String f62679a = C19494s.class.getSimpleName();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25848a(AbstractC18775c abstractC18775c) {
        C19490o c19490o;
        if (abstractC18775c instanceof C19490o) {
            c19490o = (C19490o) abstractC18775c;
            int i10 = c19490o.f62666c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19490o.f62666c = i10 - Integer.MIN_VALUE;
            } else {
                c19490o = new C19490o(this, abstractC18775c);
            }
        } else {
            c19490o = new C19490o(this, abstractC18775c);
        }
        Object objM25850c = c19490o.f62664a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19490o.f62666c;
        if (i11 == 0) {
            C8541r.m11034b(objM25850c);
            c19490o.f62666c = 1;
            objM25850c = m25850c(c19490o);
            if (objM25850c != obj) {
            }
            return obj;
        }
        if (i11 == 1) {
            C8541r.m11034b(objM25850c);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM25850c);
        }
        UserToken userToken = (UserToken) objM25850c;
        if (userToken != null) {
            return userToken.getMusic_token();
        }
        return null;
        String str = (String) objM25850c;
        if (str != null) {
            C0767v.m1394e();
            c19490o.f62666c = 2;
            objM25850c = C4603e.m6901b(new C25790r(str, null), c19490o);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (p994zb.C25774b.m32196a(r6, r0) == r1) goto L25;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25849b(AbstractC18775c abstractC18775c) {
        C19491p c19491p;
        if (abstractC18775c instanceof C19491p) {
            c19491p = (C19491p) abstractC18775c;
            int i10 = c19491p.f62670d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19491p.f62670d = i10 - Integer.MIN_VALUE;
            } else {
                c19491p = new C19491p(this, abstractC18775c);
            }
        } else {
            c19491p = new C19491p(this, abstractC18775c);
        }
        Object objM25850c = c19491p.f62668b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19491p.f62670d;
        if (i11 == 0) {
            C8541r.m11034b(objM25850c);
            c19491p.f62667a = this;
            c19491p.f62670d = 1;
            objM25850c = m25850c(c19491p);
            if (objM25850c != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            this = c19491p.f62667a;
            C8541r.m11034b(objM25850c);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c19491p.f62667a;
            C8541r.m11034b(objM25850c);
        }
        return this.m25852e();
        String str = (String) objM25850c;
        if (str == null) {
            return null;
        }
        C0767v.m1394e();
        c19491p.f62667a = this;
        c19491p.f62670d = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m25850c(AbstractC18775c abstractC18775c) {
        C19492q c19492q;
        C24745i c24745iM30818a;
        Object obj;
        C19494s c19494s;
        String str;
        String str2;
        String token;
        if (abstractC18775c instanceof C19492q) {
            c19492q = (C19492q) abstractC18775c;
            int i10 = c19492q.f62675e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19492q.f62675e = i10 - Integer.MIN_VALUE;
            } else {
                c19492q = new C19492q(this, abstractC18775c);
            }
        } else {
            c19492q = new C19492q(this, abstractC18775c);
        }
        Object objM6901b = c19492q.f62673c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19492q.f62675e;
        String str3 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6901b);
            String key = C0767v.m1394e().m26795g().getKey("jwt");
            if (key == null || (str2 = (String) C10083v.m14449e0(1, C1708A.m2870a0(key, new String[]{"."}, 6))) == null) {
                c24745iM30818a = null;
            } else {
                C24745i c24745i = C24745i.f84261d;
                c24745iM30818a = C24745i.a.m30818a(str2);
            }
            if (c24745iM30818a != null) {
                Object objFromJson = new Gson().fromJson(c24745iM30818a.m30816A(), (Type) Map.class);
                C19981l.m26524f(objFromJson, "fromJson(...)");
                obj = ((Map) objFromJson).get("exp");
            } else {
                obj = null;
            }
            Double d10 = obj instanceof Double ? (Double) obj : null;
            boolean z10 = (d10 != null ? (long) d10.doubleValue() : Long.MAX_VALUE) < (System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + ((long) 10);
            Objects.toString(c24745iM30818a);
            Objects.toString(obj);
            if (z10) {
                C0767v.m1394e().m26795g().removeKey("jwt");
            }
            String key2 = C0767v.m1394e().m26795g().getKey("jwt");
            if (key2 != null) {
                return key2;
            }
            C0767v.m1394e();
            c19492q.f62671a = this;
            c19492q.f62672b = "jwt";
            c19492q.f62675e = 1;
            objM6901b = C4603e.m6901b(new C25777e(1, null), c19492q);
            if (objM6901b == enumC18475a) {
                return enumC18475a;
            }
            c19494s = this;
            str = "jwt";
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c19492q.f62672b;
            c19494s = c19492q.f62671a;
            C8541r.m11034b(objM6901b);
        }
        DeveloperToken developerToken = (DeveloperToken) objM6901b;
        if (developerToken != null && (token = developerToken.getToken()) != null) {
            C0767v.m1394e().m26795g().setKey(str, token);
            str3 = token;
        }
        String str4 = c19494s.f62679a;
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        if (r7 == r2) goto L32;
     */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m25851d(Continuation continuation) {
        C19493r c19493r;
        if (continuation instanceof C19493r) {
            c19493r = (C19493r) continuation;
            int i10 = c19493r.f62678c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19493r.f62678c = i10 - Integer.MIN_VALUE;
            } else {
                c19493r = new C19493r(this, continuation);
            }
        } else {
            c19493r = new C19493r(this, continuation);
        }
        Object objM25849b = c19493r.f62676a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19493r.f62678c;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    C8541r.m11034b(objM25849b);
                    return (String) objM25849b;
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM25849b);
                return (String) objM25849b;
            }
            C8541r.m11034b(objM25849b);
            String strM25852e = m25852e();
            if (strM25852e != null) {
                return strM25852e;
            }
            C4446c.m6770h().m26777b();
            if (C1708A.m2849F("Music", "music", true)) {
                c19493r.f62678c = 1;
                objM25849b = m25848a(c19493r);
                if (objM25849b == obj) {
                }
                return (String) objM25849b;
            }
            C4446c.m6770h().m26777b();
            if (!C1708A.m2849F("Music", BuildConfig.FLAVOR, true)) {
                return null;
            }
            c19493r.f62678c = 2;
            objM25849b = m25849b(c19493r);
            return obj;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m25852e() {
        Cookie cookieFindCookieByName = C0767v.m1394e().m26793e().findCookieByName("media-user-token", C0767v.m1394e().m26791a().dsid());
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
