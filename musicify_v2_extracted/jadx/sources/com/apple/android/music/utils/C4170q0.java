package com.apple.android.music.utils;

import android.net.Uri;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.lang.reflect.Method;
import p338q8.W2;

/* JADX INFO: renamed from: com.apple.android.music.utils.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4170q0 {

    /* JADX INFO: renamed from: com.apple.android.music.utils.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public static final Integer a(Relationship relationship) {
        kotlin.jvm.internal.l.g(relationship, "<this>");
        return b(relationship.getNext());
    }

    public static final Integer b(String str) {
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

    public static final int c(MediaEntity mediaEntity) {
        kotlin.jvm.internal.l.g(mediaEntity, "<this>");
        int iB = new W2().b(mediaEntity);
        if (iB > 0) {
            return iB;
        }
        return -1;
    }
}
