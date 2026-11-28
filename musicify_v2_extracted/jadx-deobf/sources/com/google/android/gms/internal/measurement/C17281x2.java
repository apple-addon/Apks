package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Binder;
import android.os.Process;
import android.os.UserManager;
import p437V.C6915P;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17281x2 implements InterfaceC17274w2 {

    /* JADX INFO: renamed from: d */
    public static C17281x2 f55370d;

    /* JADX INFO: renamed from: a */
    public final Context f55371a;

    /* JADX INFO: renamed from: b */
    public final C17288y2 f55372b;

    /* JADX INFO: renamed from: c */
    public boolean f55373c;

    public C17281x2() {
        this.f55373c = false;
        this.f55371a = null;
        this.f55372b = null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0047 A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:9:0x000d, B:11:0x0011, B:18:0x001b, B:20:0x001f, B:21:0x0029, B:24:0x002e, B:26:0x0034, B:32:0x0047, B:34:0x004b, B:35:0x004d, B:29:0x003f), top: B:55:0x000d, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x004b A[Catch: all -> 0x0013, TryCatch #1 {all -> 0x0013, blocks: (B:9:0x000d, B:11:0x0011, B:18:0x001b, B:20:0x001f, B:21:0x0029, B:24:0x002e, B:26:0x0034, B:32:0x0047, B:34:0x004b, B:35:0x004d, B:29:0x003f), top: B:55:0x000d, inners: #2 }] */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17274w2
    /* JADX INFO: renamed from: n */
    public final Object mo21012n(String str) {
        Object objM9306b;
        Context context = this.f55371a;
        if (context == null) {
            return null;
        }
        boolean z10 = true;
        if (!C17218o2.f55275b) {
            synchronized (C17218o2.class) {
                try {
                    if (!C17218o2.f55275b) {
                        int i10 = 1;
                        while (true) {
                            if (i10 <= 2) {
                                if (C17218o2.f55274a == null) {
                                    C17218o2.f55274a = (UserManager) context.getSystemService(UserManager.class);
                                }
                                UserManager userManager = C17218o2.f55274a;
                                if (userManager != null) {
                                    try {
                                        if (!userManager.isUserUnlocked() && userManager.isUserRunning(Process.myUserHandle())) {
                                        }
                                        if (z10) {
                                            C17218o2.f55274a = null;
                                        }
                                    } catch (NullPointerException unused) {
                                        C17218o2.f55274a = null;
                                        i10++;
                                    }
                                }
                                if (z10) {
                                    C17218o2.f55275b = z10;
                                }
                            }
                            z10 = false;
                            if (z10) {
                                C17218o2.f55274a = null;
                            }
                            if (z10) {
                                C17218o2.f55275b = z10;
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
            C6915P c6915p = new C6915P();
            c6915p.f23345a = this;
            c6915p.f23346b = str;
            try {
                objM9306b = c6915p.m9306b();
            } catch (SecurityException unused2) {
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    Object objM9306b2 = c6915p.m9306b();
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    objM9306b = objM9306b2;
                } catch (Throwable th3) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th3;
                }
            }
            return (String) objM9306b;
        } catch (IllegalStateException | NullPointerException | SecurityException unused3) {
            return null;
        }
    }

    public C17281x2(Context context) {
        this.f55373c = false;
        this.f55371a = context;
        this.f55372b = new C17288y2(null);
    }
}
