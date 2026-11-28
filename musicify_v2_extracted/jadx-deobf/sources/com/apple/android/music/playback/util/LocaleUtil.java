package com.apple.android.music.playback.util;

import android.icu.lang.UScript;
import bi.C10055G;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.mediaservices.javanative.common.StringVector;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p195J3.C2495e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0007J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/playback/util/LocaleUtil;", "", "<init>", "()V", "getChineseScript", "", "locale", "Ljava/util/Locale;", "getSystemLyricsLanguage", "getSystemLyricsScripts", "", "matchToSystemLyricsScript", "availableScriptNames", "Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LocaleUtil {
    public static final LocaleUtil INSTANCE = new LocaleUtil();

    private LocaleUtil() {
    }

    private final String getChineseScript(Locale locale) {
        Integer num;
        if (C19981l.m26521c(locale, Locale.SIMPLIFIED_CHINESE)) {
            num = 73;
        } else if (C19981l.m26521c(locale, Locale.TRADITIONAL_CHINESE)) {
            num = 74;
        } else {
            Locale locale2 = Locale.CHINESE;
            num = (C19981l.m26521c(locale, new Locale(locale2.getLanguage(), "HK")) || C19981l.m26521c(locale, new Locale(locale2.getLanguage(), "MO"))) ? 74 : null;
        }
        if (num != null) {
            return UScript.getName(num.intValue());
        }
        return null;
    }

    public static final String getSystemLyricsLanguage() {
        Locale locale = Locale.getDefault();
        String script = locale.getScript();
        if (script == null || C1708A.m2860Q(script)) {
            script = INSTANCE.getChineseScript(locale);
        }
        String language = locale.getLanguage();
        if (script == null || C1708A.m2860Q(script)) {
            script = locale.getCountry();
        }
        return C2495e.m3980a(language, "-", script);
    }

    public static final List<String> getSystemLyricsScripts() {
        Locale locale = Locale.getDefault();
        int[] code = UScript.getCode(locale);
        if (code == null) {
            return null;
        }
        ArrayList arrayListM14392v = C19981l.m26521c(locale, Locale.JAPAN) ? C10076o.m14392v(UScript.getShortName(54)) : new ArrayList();
        for (int i10 : code) {
            arrayListM14392v.add(UScript.getShortName(i10));
        }
        return arrayListM14392v;
    }

    public static final String matchToSystemLyricsScript(StringVector.StringVectorNative availableScriptNames) {
        List<String> systemLyricsScripts = getSystemLyricsScripts();
        List<String> list = systemLyricsScripts;
        if (list == null || list.isEmpty() || availableScriptNames == null) {
            return null;
        }
        long size = availableScriptNames.size();
        for (long j10 = 0; j10 < size; j10++) {
            String str = availableScriptNames.get(j10);
            C19981l.m26522d(str);
            List listM2871b0 = C1708A.m2871b0(str, new char[]{'-'});
            HashSet hashSet = new HashSet(C10055G.m14317n(C10077p.m14397A(listM2871b0, 12)));
            C10083v.m14423J0(listM2871b0, hashSet);
            Iterator<String> it = systemLyricsScripts.iterator();
            while (it.hasNext()) {
                if (hashSet.contains(it.next())) {
                    return str;
                }
            }
        }
        return null;
    }
}
