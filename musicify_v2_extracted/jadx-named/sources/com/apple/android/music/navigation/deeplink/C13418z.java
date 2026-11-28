package com.apple.android.music.navigation.deeplink;

import android.content.Context;
import android.net.Uri;
import bi.C10077p;
import bi.C10083v;
import com.google.android.exoplayer2.C16311C;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p712ja.C19418a1;
import p712ja.C19422c;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13418z {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f46890b = 0;

    /* JADX INFO: renamed from: a */
    public final WeakReference<Context> f46891a;

    static {
        C19965G.f64588a.mo26494b(C13418z.class).mo26515i();
    }

    public C13418z(Context context) {
        this.f46891a = new WeakReference<>(context);
    }

    /* JADX INFO: renamed from: a */
    public static final Uri m16996a(C13418z c13418z, String str) {
        Object next;
        if (str == null || str.length() == 0) {
            return null;
        }
        C19422c.f62311a.getClass();
        C19422c.m25780f().m25683h(C19422c.f62331m, Boolean.TRUE);
        List<String> listM2870a0 = C1708A.m2870a0(str, new String[]{"&"}, 6);
        ArrayList<String> arrayList = new ArrayList(C10077p.m14397A(listM2870a0, 10));
        for (String strDecode : listM2870a0) {
            try {
                strDecode = URLDecoder.decode(strDecode, C16311C.UTF8_NAME);
            } catch (UnsupportedEncodingException unused) {
            }
            arrayList.add(strDecode);
        }
        String strM14454j0 = C10083v.m14454j0(arrayList, "&", null, null, null, 62);
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C1732w.m2973E((String) next, "apple_link_success=", false));
        String str2 = (String) next;
        Boolean boolValueOf = str2 == null ? null : Boolean.valueOf(C1708A.m2865V(str2, "apple_link_success=").equalsIgnoreCase("true"));
        if (boolValueOf != null) {
            C19418a1.f62237a.getClass();
            C19418a1.m25769j().m25683h(C19418a1.f62246j, boolValueOf);
        }
        if (C1708A.m2849F(strM14454j0, "utm_source", false)) {
            StringBuilder sb2 = new StringBuilder();
            for (String strConcat : arrayList) {
                if (C1708A.m2849F(strConcat, "utm_source", false)) {
                    sb2.append(C1732w.m2970B(strConcat, "utm_source=", ""));
                } else if (!C1708A.m2849F(strConcat, "utm", false)) {
                    if (C1708A.m2849F(strConcat, "=", false)) {
                        strConcat = "&".concat(strConcat);
                    }
                    sb2.append(strConcat);
                }
            }
            strM14454j0 = sb2.toString();
        }
        if (strM14454j0.length() == 0) {
            return null;
        }
        Uri uri = Uri.parse(strM14454j0);
        if (uri.getScheme() != null) {
            return uri;
        }
        return null;
    }
}
