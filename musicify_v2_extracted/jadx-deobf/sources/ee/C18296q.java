package ee;

import de.C18127h;
import java.util.Objects;

/* JADX INFO: renamed from: ee.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18296q extends C18127h.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18297r f58808a;

    public /* synthetic */ C18296q(C18297r c18297r) {
        Objects.requireNonNull(c18297r);
        this.f58808a = c18297r;
    }

    @Override // de.C18127h.a
    public final void onAdBreakStatusUpdated() {
        this.f58808a.m24313b();
    }

    @Override // de.C18127h.a
    public final void onMetadataUpdated() {
        this.f58808a.m24313b();
    }

    @Override // de.C18127h.a
    public final void onPreloadStatusUpdated() {
        this.f58808a.m24313b();
    }

    @Override // de.C18127h.a
    public final void onQueueStatusUpdated() {
        this.f58808a.m24313b();
    }

    @Override // de.C18127h.a
    public final void onStatusUpdated() {
        this.f58808a.m24313b();
    }
}
