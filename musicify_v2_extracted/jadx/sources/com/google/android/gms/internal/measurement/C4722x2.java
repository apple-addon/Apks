package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.os.UserManager;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4722x2 implements InterfaceC4715w2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C4722x2 f53925d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f53926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4729y2 f53927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53928c;

    public C4722x2() {
        this.f53928c = false;
        this.f53926a = null;
        this.f53927b = null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0047 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:9:0x000d, B:11:0x0011, B:18:0x001b, B:20:0x001f, B:21:0x0029, B:24:0x002e, B:26:0x0034, B:32:0x0047, B:34:0x004b, B:35:0x004d, B:29:0x003f), top: B:55:0x000d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x004b A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:9:0x000d, B:11:0x0011, B:18:0x001b, B:20:0x001f, B:21:0x0029, B:24:0x002e, B:26:0x0034, B:32:0x0047, B:34:0x004b, B:35:0x004d, B:29:0x003f), top: B:55:0x000d, inners: #2 }] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4715w2
    public final Object n(String str) {
        Object objB;
        Context context = this.f53926a;
        if (context == null) {
            return null;
        }
        boolean z10 = true;
        if (!C4660o2.f53831b) {
            synchronized (C4660o2.class) {
                try {
                    if (!C4660o2.f53831b) {
                        int i10 = 1;
                        while (true) {
                            if (i10 <= 2) {
                                if (C4660o2.f53830a == null) {
                                    C4660o2.f53830a = (UserManager) context.getSystemService(UserManager.class);
                                }
                                UserManager userManager = C4660o2.f53830a;
                                if (userManager != null) {
                                    try {
                                        if (!userManager.isUserUnlocked() && userManager.isUserRunning(Process.myUserHandle())) {
                                        }
                                        if (z10) {
                                            C4660o2.f53830a = null;
                                        }
                                    } catch (NullPointerException unused) {
                                        C4660o2.f53830a = null;
                                        i10++;
                                    }
                                }
                                if (z10) {
                                    C4660o2.f53831b = z10;
                                }
                            }
                            z10 = false;
                            if (z10) {
                                C4660o2.f53830a = null;
                            }
                            if (z10) {
                                C4660o2.f53831b = z10;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (!z10) {
            return null;
        }
        try {
            V.P p8 = new V.P();
            p8.f23050a = this;
            p8.f23051b = str;
            try {
                objB = p8.b();
            } catch (SecurityException unused2) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    Object objB2 = p8.b();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    objB = objB2;
                } catch (Throwable th3) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th3;
                }
            }
            return (String) objB;
        } catch (IllegalStateException | NullPointerException | SecurityException unused3) {
            return null;
        }
    }

    public C4722x2(Context context) {
        this.f53928c = false;
        this.f53926a = context;
        this.f53927b = new C4729y2(null);
    }
}
