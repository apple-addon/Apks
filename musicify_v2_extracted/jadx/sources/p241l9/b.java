package p241l9;

import Gj.A;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import io.jsonwebtoken.JwtBuilder;
import java.security.KeyFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.n;
import p042bi.y;
import p129fi.a;
import p150gi.c;
import p307oh.h;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00d4, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(c cVar) {
        a aVar;
        Error[] errorArr;
        p380s9.c mediaApiSharedPreferences$SV_MediaApi_release;
        p380s9.c mediaApiSharedPreferences$SV_MediaApi_release2;
        Error[] errorArr2;
        Error error;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f63455c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f63455c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objO = aVar.f63453a;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = aVar.f63455c;
        if (i11 == 0) {
            r.b(objO);
            MediaApiRepositoryHolder.Companion companion = MediaApiRepositoryHolder.INSTANCE;
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release3 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            String strI = mediaApiSharedPreferences$SV_MediaApi_release3 != null ? mediaApiSharedPreferences$SV_MediaApi_release3.i("JWT_MAP_ACCESS_TOKEN") : null;
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release4 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            Long l = mediaApiSharedPreferences$SV_MediaApi_release4 != null ? new Long(mediaApiSharedPreferences$SV_MediaApi_release4.f("JWT_MAP_ACCESS_TOKEN_TIME_STAMP")) : null;
            TimeUnit timeUnit = TimeUnit.MINUTES;
            long seconds = timeUnit.toSeconds(30L);
            if (strI != null && !A.Q(strI) && l != null) {
                if (Instant.now().toEpochMilli() - l.longValue() < TimeUnit.SECONDS.toMillis(seconds)) {
                    return strI;
                }
            }
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release5 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            String strI2 = mediaApiSharedPreferences$SV_MediaApi_release5 != null ? mediaApiSharedPreferences$SV_MediaApi_release5.i("JWT_MAP_AUTH_TOKEN") : null;
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release6 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
            Long lValueOf = mediaApiSharedPreferences$SV_MediaApi_release6 != null ? Long.valueOf(mediaApiSharedPreferences$SV_MediaApi_release6.f("JWT_MAP_AUTH_TOKEN_TIME_STAMP")) : null;
            long seconds2 = timeUnit.toSeconds(30L);
            if (strI2 == null || A.Q(strI2) || lValueOf == null) {
                String string = ((Context) Oc.c.h().a().f2301a).getString(R.string.map_api_team_id);
                l.f(string, "getString(...)");
                String string2 = ((Context) Oc.c.h().a().f2301a).getString(R.string.map_api_key_id);
                l.f(string2, "getString(...)");
                String string3 = ((Context) Oc.c.h().a().f2301a).getString(R.string.note1);
                l.f(string3, "getString(...)");
                errorArr = null;
                String string4 = ((Context) Oc.c.h().a().f2301a).getString(R.string.note3);
                l.f(string4, "getString(...)");
                String string5 = ((Context) Oc.c.h().a().f2301a).getString(R.string.note4);
                l.f(string5, "getString(...)");
                strI2 = ((JwtBuilder) p444vh.a.b(p444vh.a.a("io.jsonwebtoken.impl.DefaultJwtBuilder"))).setHeader(H.s(new Pair("kid", string2), new Pair("typ", "JWT"))).setIssuer(string).setIssuedAt(new Date()).setExpiration(Date.from(Instant.now().plusSeconds(seconds2))).signWith(KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(string3 + "BAQQg2Lf9bOAiGyvsy0j+OGCPHFZp8ojjzzkK7UIvdoW/" + string4 + string5))), h.ES256).compact();
                if (strI2 != null && !A.Q(strI2)) {
                    mediaApiSharedPreferences$SV_MediaApi_release = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release.b("JWT_MAP_AUTH_TOKEN", strI2);
                    }
                    mediaApiSharedPreferences$SV_MediaApi_release2 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release2 != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release2.j(Instant.now().toEpochMilli(), "JWT_MAP_AUTH_TOKEN_TIME_STAMP");
                    }
                }
            } else if (Instant.now().toEpochMilli() - lValueOf.longValue() >= TimeUnit.SECONDS.toMillis(seconds2)) {
                String string6 = ((Context) Oc.c.h().a().f2301a).getString(R.string.map_api_team_id);
                l.f(string6, "getString(...)");
                String string7 = ((Context) Oc.c.h().a().f2301a).getString(R.string.map_api_key_id);
                l.f(string7, "getString(...)");
                String string8 = ((Context) Oc.c.h().a().f2301a).getString(R.string.note1);
                l.f(string8, "getString(...)");
                errorArr = null;
                String string9 = ((Context) Oc.c.h().a().f2301a).getString(R.string.note3);
                l.f(string9, "getString(...)");
                String string10 = ((Context) Oc.c.h().a().f2301a).getString(R.string.note4);
                l.f(string10, "getString(...)");
                strI2 = ((JwtBuilder) p444vh.a.b(p444vh.a.a("io.jsonwebtoken.impl.DefaultJwtBuilder"))).setHeader(H.s(new Pair("kid", string7), new Pair("typ", "JWT"))).setIssuer(string6).setIssuedAt(new Date()).setExpiration(Date.from(Instant.now().plusSeconds(seconds2))).signWith(KeyFactory.getInstance("EC").generatePrivate(new PKCS8EncodedKeySpec(Base64.getDecoder().decode(string8 + "BAQQg2Lf9bOAiGyvsy0j+OGCPHFZp8ojjzzkK7UIvdoW/" + string9 + string10))), h.ES256).compact();
                if (strI2 != null) {
                    mediaApiSharedPreferences$SV_MediaApi_release = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release.b("JWT_MAP_AUTH_TOKEN", strI2);
                    }
                    mediaApiSharedPreferences$SV_MediaApi_release2 = companion.getMediaApiSharedPreferences$SV_MediaApi_release();
                    if (mediaApiSharedPreferences$SV_MediaApi_release2 != null) {
                        mediaApiSharedPreferences$SV_MediaApi_release2.j(Instant.now().toEpochMilli(), "JWT_MAP_AUTH_TOKEN_TIME_STAMP");
                    }
                }
            } else {
                errorArr = null;
            }
            if (strI2 == null) {
                return errorArr;
            }
            InterfaceC6589a mediaApiWithHTTPCache = companion.getMediaApiWithHTTPCache();
            aVar.f63455c = 1;
            objO = mediaApiWithHTTPCache.o(aVar, strI2, y.f36259a);
            if (objO == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objO);
            errorArr = null;
        }
        p222k9.a aVar3 = (p222k9.a) objO;
        Error[] errorArr3 = aVar3 != null ? aVar3.f62586d : errorArr;
        if (errorArr3 != null && errorArr3.length != 0 && (errorArr2 = aVar3.f62586d) != null && (error = (Error) n.S(errorArr2)) != null) {
            error.getTitle();
        }
        String str = aVar3 != null ? aVar3.f62583a : errorArr;
        if (str != 0) {
            MediaApiRepositoryHolder.Companion companion2 = MediaApiRepositoryHolder.INSTANCE;
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release7 = companion2.getMediaApiSharedPreferences$SV_MediaApi_release();
            if (mediaApiSharedPreferences$SV_MediaApi_release7 != null) {
                mediaApiSharedPreferences$SV_MediaApi_release7.b("JWT_MAP_ACCESS_TOKEN", str);
            }
            p380s9.c mediaApiSharedPreferences$SV_MediaApi_release8 = companion2.getMediaApiSharedPreferences$SV_MediaApi_release();
            if (mediaApiSharedPreferences$SV_MediaApi_release8 != null) {
                mediaApiSharedPreferences$SV_MediaApi_release8.j(Instant.now().toEpochMilli(), "JWT_MAP_ACCESS_TOKEN_TIME_STAMP");
            }
        }
        return str;
    }
}
