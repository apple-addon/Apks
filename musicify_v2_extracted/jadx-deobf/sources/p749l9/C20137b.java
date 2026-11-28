package p749l9;

import ai.C8541r;
import android.content.Context;
import bi.C10056H;
import bi.C10075n;
import bi.C10086y;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import io.jsonwebtoken.JwtBuilder;
import java.security.KeyFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p306Oc.C4446c;
import p732k9.C19860a;
import p802oh.EnumC21221h;
import p871s9.InterfaceC23132c;
import p917vh.C23808a;
import p929w9.InterfaceC24474a;

/* JADX INFO: renamed from: l9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20137b {
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00d4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final Object m26668a(AbstractC18775c abstractC18775c) {
        C20136a c20136a;
        Error[] errorArr;
        InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release;
        InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release2;
        Error[] errorArr2;
        Error error;
        if (abstractC18775c instanceof C20136a) {
            c20136a = (C20136a) abstractC18775c;
            int i10 = c20136a.f65080c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c20136a.f65080c = i10 - Integer.MIN_VALUE;
            } else {
                c20136a = new C20136a(this, abstractC18775c);
            }
        } else {
            c20136a = new C20136a(this, abstractC18775c);
        }
        Object objMo30626o = c20136a.f65078a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c20136a.f65080c;
        if (i11 == 0) {
            C8541r.m11034b(objMo30626o);
            MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release3 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            String strMo27155i = mediaApiSharedPreferences$SV_MediaApi_release3 != null ? mediaApiSharedPreferences$SV_MediaApi_release3.mo27155i("JWT_MAP_ACCESS_TOKEN") : null;
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release4 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            Long l = mediaApiSharedPreferences$SV_MediaApi_release4 != null ? new Long(mediaApiSharedPreferences$SV_MediaApi_release4.mo27152f("JWT_MAP_ACCESS_TOKEN_TIME_STAMP")) : null;
            TimeUnit timeUnit = TimeUnit.MINUTES;
            long seconds = timeUnit.toSeconds(30L);
            if (strMo27155i != null && !C1708A.m2860Q(strMo27155i) && l != null) {
                if (Instant.now().toEpochMilli() - l.longValue() < TimeUnit.SECONDS.toMillis(seconds)) {
                    return strMo27155i;
                }
            }
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release5 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            String strMo27155i2 = mediaApiSharedPreferences$SV_MediaApi_release5 != null ? mediaApiSharedPreferences$SV_MediaApi_release5.mo27155i("JWT_MAP_AUTH_TOKEN") : null;
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release6 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            Long lValueOf = mediaApiSharedPreferences$SV_MediaApi_release6 != null ? Long.valueOf(mediaApiSharedPreferences$SV_MediaApi_release6.mo27152f("JWT_MAP_AUTH_TOKEN_TIME_STAMP")) : null;
            long seconds2 = timeUnit.toSeconds(30L);
            if (strMo27155i2 == null || C1708A.m2860Q(strMo27155i2) || lValueOf == null) {
                String string = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.map_api_team_id);
                C19981l.m26524f(string, "getString(...)");
                String string2 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.map_api_key_id);
                C19981l.m26524f(string2, "getString(...)");
                String string3 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.note1);
                C19981l.m26524f(string3, "getString(...)");
                errorArr = null;
                String string4 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.note3);
                C19981l.m26524f(string4, "getString(...)");
                String string5 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.note4);
                C19981l.m26524f(string5, "getString(...)");
                strMo27155i2 = ((JwtBuilder) C23808a.m30172b(C23808a.m30171a("io.jsonwebtoken.impl.DefaultJwtBuilder"))).setHeader(C10056H.m14324s(new Pair("kid", string2), new Pair("typ", "JWT"))).setIssuer(string).setIssuedAt(new Date()).setExpiration(Date.from(Instant.now().plusSeconds(seconds2))).signWith(KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(string3 + "BAQQg2Lf9bOAiGyvsy0j+OGCPHFZp8ojjzzkK7UIvdoW/" + string4 + string5))), EnumC21221h.ES256).compact();
                if (strMo27155i2 != null && !C1708A.m2860Q(strMo27155i2)) {
                    mediaApiSharedPreferences$SV_MediaApi_release = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release.mo27148b("JWT_MAP_AUTH_TOKEN", strMo27155i2);
                    }
                    mediaApiSharedPreferences$SV_MediaApi_release2 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release2 != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release2.mo27156j(Instant.now().toEpochMilli(), "JWT_MAP_AUTH_TOKEN_TIME_STAMP");
                    }
                }
            } else if (Instant.now().toEpochMilli() - lValueOf.longValue() >= TimeUnit.SECONDS.toMillis(seconds2)) {
                String string6 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.map_api_team_id);
                C19981l.m26524f(string6, "getString(...)");
                String string7 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.map_api_key_id);
                C19981l.m26524f(string7, "getString(...)");
                String string8 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.note1);
                C19981l.m26524f(string8, "getString(...)");
                errorArr = null;
                String string9 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.note3);
                C19981l.m26524f(string9, "getString(...)");
                String string10 = ((Context) C4446c.m6770h().m26776a().f2300a).getString(R.string.note4);
                C19981l.m26524f(string10, "getString(...)");
                strMo27155i2 = ((JwtBuilder) C23808a.m30172b(C23808a.m30171a("io.jsonwebtoken.impl.DefaultJwtBuilder"))).setHeader(C10056H.m14324s(new Pair("kid", string7), new Pair("typ", "JWT"))).setIssuer(string6).setIssuedAt(new Date()).setExpiration(Date.from(Instant.now().plusSeconds(seconds2))).signWith(KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(string8 + "BAQQg2Lf9bOAiGyvsy0j+OGCPHFZp8ojjzzkK7UIvdoW/" + string9 + string10))), EnumC21221h.ES256).compact();
                if (strMo27155i2 != null) {
                    mediaApiSharedPreferences$SV_MediaApi_release = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release.mo27148b("JWT_MAP_AUTH_TOKEN", strMo27155i2);
                    }
                    mediaApiSharedPreferences$SV_MediaApi_release2 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release2 != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release2.mo27156j(Instant.now().toEpochMilli(), "JWT_MAP_AUTH_TOKEN_TIME_STAMP");
                    }
                }
            } else {
                errorArr = null;
            }
            if (strMo27155i2 == null) {
                return errorArr;
            }
            InterfaceC24474a mediaApiWithHTTPCache = companion.getMediaApiWithHTTPCache();
            c20136a.f65080c = 1;
            objMo30626o = mediaApiWithHTTPCache.mo30626o(c20136a, strMo27155i2, C10086y.f36820a);
            if (objMo30626o == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30626o);
            errorArr = null;
        }
        C19860a c19860a = (C19860a) objMo30626o;
        Error[] errorArr3 = c19860a != null ? c19860a.f64201d : errorArr;
        if (errorArr3 != null && errorArr3.length != 0 && (errorArr2 = c19860a.f64201d) != null && (error = (Error) C10075n.m14359S(errorArr2)) != null) {
            error.getTitle();
        }
        String str = c19860a != null ? c19860a.f64198a : errorArr;
        if (str != 0) {
            MediaApiRepositoryHolder.Companion companion2 = MediaApiRepositoryHolder.INSTANCE;
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release7 = companion2.getMediaApiSharedPreferences$SV_MediaApi_release();
            if (mediaApiSharedPreferences$SV_MediaApi_release7 != null) {
                mediaApiSharedPreferences$SV_MediaApi_release7.mo27148b("JWT_MAP_ACCESS_TOKEN", str);
            }
            InterfaceC23132c mediaApiSharedPreferences$SV_MediaApi_release8 = companion2.getMediaApiSharedPreferences$SV_MediaApi_release();
            if (mediaApiSharedPreferences$SV_MediaApi_release8 != null) {
                mediaApiSharedPreferences$SV_MediaApi_release8.mo27156j(Instant.now().toEpochMilli(), "JWT_MAP_ACCESS_TOKEN_TIME_STAMP");
            }
        }
        return str;
    }
}
