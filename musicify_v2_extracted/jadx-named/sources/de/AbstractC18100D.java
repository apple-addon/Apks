package de;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import ge.C18746p;
import ge.InterfaceC18748r;
import java.util.Iterator;
import java.util.Objects;
import ke.InterfaceC19930k;
import p750le.C20330D;

/* JADX INFO: renamed from: de.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18100D extends BasePendingResult {

    /* JADX INFO: renamed from: n */
    public C18098B f58253n;

    /* JADX INFO: renamed from: o */
    public final boolean f58254o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C18127h f58255p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC18100D(C18127h c18127h, boolean z10) {
        super((C20330D) null);
        Objects.requireNonNull(c18127h);
        this.f58255p = c18127h;
        this.f58254o = z10;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC19930k mo11018d(Status status) {
        return new C18099C(this, status);
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo24083l() throws C18746p;

    /* JADX INFO: renamed from: m */
    public final InterfaceC18748r m24084m() {
        if (this.f58253n == null) {
            this.f58253n = new C18098B(this);
        }
        return this.f58253n;
    }

    /* JADX INFO: renamed from: n */
    public final void m24085n() {
        if (!this.f58254o) {
            C18127h c18127h = this.f58255p;
            Iterator it = c18127h.f58347h.iterator();
            while (it.hasNext()) {
                ((C18127h.b) it.next()).m24155d();
            }
            Iterator it2 = c18127h.f58348j.iterator();
            while (it2.hasNext()) {
                ((C18127h.a) it2.next()).onSendingRemoteMediaRequest();
            }
        }
        try {
            synchronized (this.f58255p.f58340a) {
                mo24083l();
            }
        } catch (C18746p unused) {
            m20344a(new C18099C(this, new Status(2100, null, null, null)));
        }
    }
}
