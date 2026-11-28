package com.apple.android.music.utils;

import android.content.Context;
import android.graphics.Typeface;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<String, Typeface> f51234a = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b1 f51235a = new b1();
    }

    public static Typeface a(Context context, String str) {
        ConcurrentHashMap<String, Typeface> concurrentHashMap = a.f51235a.f51234a;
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
