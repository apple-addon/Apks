package de;

import com.google.android.gms.common.api.Status;
import ge.InterfaceC18748r;
import java.util.Iterator;
import java.util.Objects;
import p129G.C1477b;

/* JADX INFO: renamed from: de.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18098B implements InterfaceC18748r {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18100D f58251a;

    public C18098B(AbstractC18100D abstractC18100D) {
        Objects.requireNonNull(abstractC18100D);
        this.f58251a = abstractC18100D;
    }

    @Override // ge.InterfaceC18748r
    /* JADX INFO: renamed from: a */
    public final void mo7070a(String str, long j10, int i10, C1477b c1477b, long j11, long j12) {
        int i11;
        AbstractC18100D abstractC18100D = this.f58251a;
        try {
            i11 = i10;
            try {
                abstractC18100D.m20344a(new C18101E(new Status(i11, null, null, null)));
            } catch (IllegalStateException unused) {
                C18127h.f58339x.m24858c("Result already set when calling onRequestCompleted", new Object[0]);
            }
        } catch (IllegalStateException unused2) {
            i11 = i10;
        }
        Iterator it = abstractC18100D.f58255p.f58348j.iterator();
        while (it.hasNext()) {
            ((C18127h.a) it.next()).zza(str, j10, i11, j11, j12);
            i11 = i10;
        }
    }

    @Override // ge.InterfaceC18748r
    /* JADX INFO: renamed from: b */
    public final void mo7071b(String str, long j10, long j11, long j12) {
        AbstractC18100D abstractC18100D = this.f58251a;
        try {
            abstractC18100D.m20344a(new C18099C(abstractC18100D, new Status(2103, null, null, null)));
        } catch (IllegalStateException unused) {
            C18127h.f58339x.m24858c("Result already set when calling onRequestReplaced", new Object[0]);
        }
        Iterator it = abstractC18100D.f58255p.f58348j.iterator();
        while (it.hasNext()) {
            ((C18127h.a) it.next()).zza(str, j10, 2103, j11, j12);
        }
    }
}
