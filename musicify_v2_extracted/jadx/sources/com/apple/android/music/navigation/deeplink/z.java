package com.apple.android.music.navigation.deeplink;

import android.content.Context;
import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p202ja.C5107c;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f45641b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<Context> f45642a;

    static {
        kotlin.jvm.internal.G.f62970a.b(z.class).i();
    }

    public z(Context context) {
        this.f45642a = new WeakReference<>(context);
    }

    public static final Uri a(z zVar, String str) {
        Object next;
        if (str == null || str.length() == 0) {
            return null;
        }
        C5107c.f60731a.getClass();
        C5107c.f().h(C5107c.f60750m, Boolean.TRUE);
        List<String> listA0 = Gj.A.a0(str, new String[]{"&"}, 6);
        ArrayList<String> arrayList = new ArrayList(p042bi.p.A(listA0, 10));
        for (String strDecode : listA0) {
            try {
                strDecode = URLDecoder.decode(strDecode, com.google.android.exoplayer2.C.UTF8_NAME);
            } catch (UnsupportedEncodingException unused) {
            }
            arrayList.add(strDecode);
        }
        String strJ0 = p042bi.v.j0(arrayList, "&", null, null, null, 62);
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Gj.w.E((String) next, "apple_link_success=", false));
        String str2 = (String) next;
        Boolean boolValueOf = str2 == null ? null : Boolean.valueOf(Gj.A.V(str2, "apple_link_success=").equalsIgnoreCase("true"));
        if (boolValueOf != null) {
            a1.f60659a.getClass();
            a1.j().h(a1.f60668j, boolValueOf);
        }
        if (Gj.A.F(strJ0, "utm_source", false)) {
            StringBuilder sb2 = new StringBuilder();
            for (String strConcat : arrayList) {
                if (Gj.A.F(strConcat, "utm_source", false)) {
                    sb2.append(Gj.w.B(strConcat, "utm_source=", ""));
                } else if (!Gj.A.F(strConcat, "utm", false)) {
                    if (Gj.A.F(strConcat, "=", false)) {
                        strConcat = "&".concat(strConcat);
                    }
                    sb2.append(strConcat);
                }
            }
            strJ0 = sb2.toString();
        }
        if (strJ0.length() == 0) {
            return null;
        }
        Uri uri = Uri.parse(strJ0);
        if (uri.getScheme() != null) {
            return uri;
        }
        return null;
    }
}
