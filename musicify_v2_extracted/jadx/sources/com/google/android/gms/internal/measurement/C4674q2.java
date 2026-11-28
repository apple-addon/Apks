package com.google.android.gms.internal.measurement;

import F.C1093a;
import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4674q2 implements InterfaceC4715w2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C1093a f53850h = new C1093a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f53851i = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ContentResolver f53852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f53853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f53854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4687s2 f53855d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Map<String, String> f53857f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f53856e = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f53858g = new ArrayList();

    public C4674q2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        contentResolver.getClass();
        uri.getClass();
        this.f53852a = contentResolver;
        this.f53853b = uri;
        this.f53854c = runnable;
        this.f53855d = new C4687s2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C4674q2 a(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C4674q2 c4674q2;
        synchronized (C4674q2.class) {
            C1093a c1093a = f53850h;
            c4674q2 = (C4674q2) c1093a.get(uri);
            if (c4674q2 == null) {
                try {
                    C4674q2 c4674q3 = new C4674q2(contentResolver, uri, runnable);
                    try {
                        contentResolver.registerContentObserver(uri, false, c4674q3.f53855d);
                        c1093a.put(uri, c4674q3);
                    } catch (SecurityException unused) {
                    }
                    c4674q2 = c4674q3;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c4674q2;
    }

    public static synchronized void c() {
        try {
            for (C4674q2 c4674q2 : (C1093a.e) f53850h.values()) {
                c4674q2.f53852a.unregisterContentObserver(c4674q2.f53855d);
            }
            f53850h.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map<String, String> b() {
        Map<String, String> map;
        ?? r10;
        Object objB;
        Map<String, String> map2 = this.f53857f;
        ?? r11 = map2;
        if (map2 == null) {
            synchronized (this.f53856e) {
                try {
                    ?? AllowThreadDiskReads = this.f53857f;
                    r10 = AllowThreadDiskReads;
                    if (AllowThreadDiskReads == 0) {
                        try {
                            AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                C4694t2 c4694t2 = new C4694t2();
                                c4694t2.f53883a = this;
                                try {
                                    objB = c4694t2.b();
                                } catch (SecurityException unused) {
                                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                                    try {
                                        objB = c4694t2.b();
                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                    } catch (Throwable th2) {
                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                        throw th2;
                                    }
                                }
                                map = (Map) objB;
                                StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                                map = Collections.EMPTY_MAP;
                                StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            }
                            this.f53857f = map;
                            r10 = map;
                        } catch (Throwable th3) {
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            r11 = r10;
        }
        return r11 != 0 ? r11 : Collections.EMPTY_MAP;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4715w2
    public final /* synthetic */ Object n(String str) {
        return b().get(str);
    }
}
