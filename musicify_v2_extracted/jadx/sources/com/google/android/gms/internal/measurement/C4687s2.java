package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4687s2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4674q2 f53874a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4687s2(C4674q2 c4674q2) {
        super(null);
        this.f53874a = c4674q2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        C4674q2 c4674q2 = this.f53874a;
        synchronized (c4674q2.f53856e) {
            c4674q2.f53857f = null;
            c4674q2.f53854c.run();
        }
        synchronized (c4674q2) {
            try {
                Iterator it = c4674q2.f53858g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC4708v2) it.next()).a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
