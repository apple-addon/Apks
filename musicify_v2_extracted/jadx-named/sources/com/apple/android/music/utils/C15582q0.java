package com.apple.android.music.utils;

import android.net.Uri;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p829q8.C22245W2;

/* JADX INFO: renamed from: com.apple.android.music.utils.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15582q0 {

    /* JADX INFO: renamed from: com.apple.android.music.utils.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: a */
    public static final Integer m19466a(Relationship relationship) {
        C19981l.m26525g(relationship, "<this>");
        return m19467b(relationship.getNext());
    }

    /* JADX INFO: renamed from: b */
    public static final Integer m19467b(String str) {
        String queryParameter;
        if (str == null) {
            return null;
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter("offset");
        } catch (Exception unused) {
            Method enclosingMethod = a.class.getEnclosingMethod();
            if (enclosingMethod != null) {
                enclosingMethod.getName();
            }
            queryParameter = null;
        }
        if (queryParameter == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(queryParameter));
        } catch (NumberFormatException unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m19468c(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "<this>");
        int iMo16509b = new C22245W2().mo16509b(mediaEntity);
        if (iMo16509b > 0) {
            return iMo16509b;
        }
        return -1;
    }
}
