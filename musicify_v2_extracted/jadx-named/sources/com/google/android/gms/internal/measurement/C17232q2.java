package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Binder;
import android.os.StrictMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import p108F.C1199a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17232q2 implements InterfaceC17274w2 {

    /* JADX INFO: renamed from: h */
    public static final C1199a f55295h = new C1199a();

    /* JADX INFO: renamed from: i */
    public static final String[] f55296i = {"key", "value"};

    /* JADX INFO: renamed from: a */
    public final ContentResolver f55297a;

    /* JADX INFO: renamed from: b */
    public final Uri f55298b;

    /* JADX INFO: renamed from: c */
    public final Runnable f55299c;

    /* JADX INFO: renamed from: d */
    public final C17246s2 f55300d;

    /* JADX INFO: renamed from: f */
    public volatile Map<String, String> f55302f;

    /* JADX INFO: renamed from: e */
    public final Object f55301e = new Object();

    /* JADX INFO: renamed from: g */
    public final ArrayList f55303g = new ArrayList();

    public C17232q2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        contentResolver.getClass();
        uri.getClass();
        this.f55297a = contentResolver;
        this.f55298b = uri;
        this.f55299c = runnable;
        this.f55300d = new C17246s2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C17232q2 m21643a(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C17232q2 c17232q2;
        synchronized (C17232q2.class) {
            C1199a c1199a = f55295h;
            c17232q2 = (C17232q2) c1199a.get(uri);
            if (c17232q2 == null) {
                try {
                    C17232q2 c17232q3 = new C17232q2(contentResolver, uri, runnable);
                    try {
                        contentResolver.registerContentObserver(uri, false, c17232q3.f55300d);
                        c1199a.put(uri, c17232q3);
                    } catch (SecurityException unused) {
                    }
                    c17232q2 = c17232q3;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c17232q2;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m21644c() {
        try {
            for (C17232q2 c17232q2 : (C1199a.e) f55295h.values()) {
                c17232q2.f55297a.unregisterContentObserver(c17232q2.f55300d);
            }
            f55295h.clear();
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
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m21645b() {
        Map<String, String> map;
        ?? r10;
        Object objM21715b;
        Map<String, String> map2 = this.f55302f;
        ?? r11 = map2;
        if (map2 == null) {
            synchronized (this.f55301e) {
                try {
                    ?? AllowThreadDiskReads = this.f55302f;
                    r10 = AllowThreadDiskReads;
                    if (AllowThreadDiskReads == 0) {
                        try {
                            AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                            try {
                                C17253t2 c17253t2 = new C17253t2();
                                c17253t2.f55328a = this;
                                try {
                                    objM21715b = c17253t2.m21715b();
                                } catch (SecurityException unused) {
                                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                                    try {
                                        objM21715b = c17253t2.m21715b();
                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                    } catch (Throwable th2) {
                                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                                        throw th2;
                                    }
                                }
                                map = (Map) objM21715b;
                                StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            } catch (SQLiteException | IllegalStateException | SecurityException unused2) {
                                map = Collections.EMPTY_MAP;
                                StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            }
                            this.f55302f = map;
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

    @Override // com.google.android.gms.internal.measurement.InterfaceC17274w2
    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object mo21012n(String str) {
        return m21645b().get(str);
    }
}
