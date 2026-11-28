package com.google.android.gms.internal.cast;

import be.C10007q;
import be.C9996j;
import de.C18127h;
import ge.C18732b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p582ce.AbstractC10316i;
import p582ce.AbstractC10320m;
import p582ce.InterfaceC10318k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16708b0 implements InterfaceC10318k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16726d0 f54524a;

    public /* synthetic */ C16708b0(C16726d0 c16726d0) {
        Objects.requireNonNull(c16726d0);
        this.f54524a = c16726d0;
    }

    @Override // p582ce.InterfaceC10318k
    public final /* synthetic */ void onSessionEnded(AbstractC10316i abstractC10316i, int i10) {
        C18732b c18732b = C16726d0.f54539j;
        Object[] objArr = {Integer.valueOf(i10)};
        C18732b c18732b2 = C16726d0.f54539j;
        c18732b2.m24856a("onSessionEnded with error = %d", objArr);
        C16726d0 c16726d0 = this.f54524a;
        int i11 = c16726d0.f54544e;
        if (i11 == 0) {
            c18732b2.m24856a("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else {
            C10007q c10007q = c16726d0.f54548i;
            if (c10007q == null) {
                c18732b2.m24856a("No need to notify with null sessionState", new Object[0]);
            } else {
                c18732b2.m24856a("notify transferred with type = %d, sessionState = %s", Integer.valueOf(i11), c16726d0.f54548i);
                Iterator it = new HashSet(c16726d0.f54541b).iterator();
                while (it.hasNext()) {
                    ((AbstractC10320m) it.next()).onTransferred(c16726d0.f54544e, c10007q);
                }
            }
        }
        if (c16726d0.f54544e == 2) {
            return;
        }
        c16726d0.m20516b();
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionEnding(AbstractC10316i abstractC10316i) {
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionResumeFailed(AbstractC10316i abstractC10316i, int i10) {
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionResumed(AbstractC10316i abstractC10316i, boolean z10) {
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionResuming(AbstractC10316i abstractC10316i, String str) {
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionStartFailed(AbstractC10316i abstractC10316i, int i10) {
    }

    @Override // p582ce.InterfaceC10318k
    public final void onSessionStarted(AbstractC10316i abstractC10316i, String str) {
        C9996j c9996j;
        C16726d0 c16726d0 = this.f54524a;
        Object[] objArr = {Integer.valueOf(c16726d0.f54544e)};
        C18732b c18732b = C16726d0.f54539j;
        c18732b.m24856a("onSessionStarted with transferType = %d", objArr);
        if ((c16726d0.f54545f && c16726d0.f54540a.f37822Q) && c16726d0.f54544e == 2) {
            if (c16726d0.f54548i == null) {
                c18732b.m24856a("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                C18127h c18127hM20518d = c16726d0.m20518d();
                if (c18127hM20518d == null) {
                    c18732b.m24856a("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    c18732b.m24856a("resume SessionState to current session", new Object[0]);
                    C10007q c10007q = c16726d0.f54548i;
                    if (c10007q != null && (c9996j = c10007q.f36637a) != null) {
                        C18127h.f58339x.m24856a("resume SessionState", new Object[0]);
                        c18127hM20518d.m24142q(c9996j);
                    }
                }
            }
        }
        c16726d0.m20516b();
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionStarting(AbstractC10316i abstractC10316i) {
    }

    @Override // p582ce.InterfaceC10318k
    public final /* bridge */ /* synthetic */ void onSessionSuspended(AbstractC10316i abstractC10316i, int i10) {
    }
}
