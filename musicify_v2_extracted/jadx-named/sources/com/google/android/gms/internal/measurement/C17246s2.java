package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17246s2 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17232q2 f55319a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17246s2(C17232q2 c17232q2) {
        super(null);
        this.f55319a = c17232q2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        C17232q2 c17232q2 = this.f55319a;
        synchronized (c17232q2.f55301e) {
            c17232q2.f55302f = null;
            c17232q2.f55299c.run();
        }
        synchronized (c17232q2) {
            try {
                Iterator it = c17232q2.f55303g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC17267v2) it.next()).m21731a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
