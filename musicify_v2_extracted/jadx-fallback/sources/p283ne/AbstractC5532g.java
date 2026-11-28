package p283ne;

import android.os.IInterface;

/* JADX INFO: renamed from: ne.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5532g<T extends android.os.IInterface> extends p283ne.AbstractC5527b<T> implements ke.a.f {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p283ne.C5529d f66014c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final java.util.Set f66015d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.accounts.Account f66016e0;

    public AbstractC5532g(android.content.Context r10, android.os.Looper r11, int r12, p283ne.C5529d r13, p245le.InterfaceC5399d r14, p245le.InterfaceC5406k r15) {
            r9 = this;
            ne.f0 r3 = p283ne.AbstractC5533h.a(r10)
            je.e r4 = p206je.C5158e.f61153d
            p283ne.C5538m.h(r14)
            p283ne.C5538m.h(r15)
            ne.y r6 = new ne.y
            r6.<init>(r14)
            ne.z r7 = new ne.z
            r7.<init>(r15)
            java.lang.String r8 = r13.f65972f
            r0 = r9
            r1 = r10
            r2 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.f66014c0 = r13
            android.accounts.Account r9 = r13.f65967a
            r0.f66016e0 = r9
            java.util.Set r9 = r13.f65969c
            java.util.Iterator r10 = r9.iterator()
        L2b:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L46
            java.lang.Object r11 = r10.next()
            com.google.android.gms.common.api.Scope r11 = (com.google.android.gms.common.api.Scope) r11
            boolean r11 = r9.contains(r11)
            if (r11 == 0) goto L3e
            goto L2b
        L3e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Expanding scopes is not permitted, use implied scopes instead"
            r9.<init>(r10)
            throw r9
        L46:
            r0.f66015d0 = r9
            return
    }

    @Override // ke.a.f
    public final java.util.Set<com.google.android.gms.common.api.Scope> i() {
            r1 = this;
            boolean r0 = r1.g()
            if (r0 == 0) goto L9
            java.util.Set r1 = r1.f66015d0
            return r1
        L9:
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            return r1
    }

    @Override // p283ne.AbstractC5527b
    public final android.accounts.Account t() {
            r0 = this;
            android.accounts.Account r0 = r0.f66016e0
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.util.concurrent.Executor v() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p283ne.AbstractC5527b
    public final java.util.Set<com.google.android.gms.common.api.Scope> y() {
            r0 = this;
            java.util.Set r0 = r0.f66015d0
            return r0
    }
}
