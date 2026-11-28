package com.google.android.gms.internal.cast;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p038be.C3121j;
import p038be.C3128q;
import p060ce.AbstractC3209i;
import p060ce.AbstractC3213m;
import p060ce.InterfaceC3211k;
import p082de.C4929h;
import p146ge.C4993b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4361b0 implements InterfaceC3211k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4377d0 f53085a;

    public /* synthetic */ C4361b0(C4377d0 c4377d0) {
        Objects.requireNonNull(c4377d0);
        this.f53085a = c4377d0;
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionEnded(AbstractC3209i abstractC3209i, int i10) {
        C4993b c4993b = C4377d0.f53100j;
        Object[] objArr = {Integer.valueOf(i10)};
        C4993b c4993b2 = C4377d0.f53100j;
        c4993b2.a("onSessionEnded with error = %d", objArr);
        C4377d0 c4377d0 = this.f53085a;
        int i11 = c4377d0.f53105e;
        if (i11 == 0) {
            c4993b2.a("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else {
            C3128q c3128q = c4377d0.f53109i;
            if (c3128q == null) {
                c4993b2.a("No need to notify with null sessionState", new Object[0]);
            } else {
                c4993b2.a("notify transferred with type = %d, sessionState = %s", Integer.valueOf(i11), c4377d0.f53109i);
                Iterator it = new HashSet(c4377d0.f53102b).iterator();
                while (it.hasNext()) {
                    ((AbstractC3213m) it.next()).onTransferred(c4377d0.f53105e, c3128q);
                }
            }
        }
        if (c4377d0.f53105e == 2) {
            return;
        }
        c4377d0.b();
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionEnding(AbstractC3209i abstractC3209i) {
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionResumeFailed(AbstractC3209i abstractC3209i, int i10) {
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionResumed(AbstractC3209i abstractC3209i, boolean z10) {
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionResuming(AbstractC3209i abstractC3209i, String str) {
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionStartFailed(AbstractC3209i abstractC3209i, int i10) {
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarted(AbstractC3209i abstractC3209i, String str) {
        C3121j c3121j;
        C4377d0 c4377d0 = this.f53085a;
        Object[] objArr = {Integer.valueOf(c4377d0.f53105e)};
        C4993b c4993b = C4377d0.f53100j;
        c4993b.a("onSessionStarted with transferType = %d", objArr);
        if ((c4377d0.f53106f && c4377d0.f53101a.f37242Q) && c4377d0.f53105e == 2) {
            if (c4377d0.f53109i == null) {
                c4993b.a("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                C4929h c4929hD = c4377d0.d();
                if (c4929hD == null) {
                    c4993b.a("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    c4993b.a("resume SessionState to current session", new Object[0]);
                    C3128q c3128q = c4377d0.f53109i;
                    if (c3128q != null && (c3121j = c3128q.f36077a) != null) {
                        C4929h.f56831x.a("resume SessionState", new Object[0]);
                        c4929hD.q(c3121j);
                    }
                }
            }
        }
        c4377d0.b();
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionStarting(AbstractC3209i abstractC3209i) {
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionSuspended(AbstractC3209i abstractC3209i, int i10) {
    }
}
