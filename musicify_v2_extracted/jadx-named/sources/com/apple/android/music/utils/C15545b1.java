package com.apple.android.music.utils;

import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.apple.android.music.utils.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15545b1 {

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap<String, Typeface> f52615a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.apple.android.music.utils.b1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C15545b1 f52616a = new C15545b1();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m19389a(Context context, String str) {
        ConcurrentHashMap<String, Typeface> concurrentHashMap = a.f52616a.f52615a;
        if (concurrentHashMap == null) {
            return null;
        }
        Typeface typeface = concurrentHashMap.get(str);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), str);
        if (typefaceCreateFromAsset != null) {
            concurrentHashMap.put(str, typefaceCreateFromAsset);
        }
        return typefaceCreateFromAsset;
    }
}
