package p104ee;

import java.util.Objects;
import p082de.C4929h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends C4929h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f57289a;

    public /* synthetic */ q(r rVar) {
        Objects.requireNonNull(rVar);
        this.f57289a = rVar;
    }

    @Override // p082de.C4929h.a
    public final void onAdBreakStatusUpdated() {
        this.f57289a.b();
    }

    @Override // p082de.C4929h.a
    public final void onMetadataUpdated() {
        this.f57289a.b();
    }

    @Override // p082de.C4929h.a
    public final void onPreloadStatusUpdated() {
        this.f57289a.b();
    }

    @Override // p082de.C4929h.a
    public final void onQueueStatusUpdated() {
        this.f57289a.b();
    }

    @Override // p082de.C4929h.a
    public final void onStatusUpdated() {
        this.f57289a.b();
    }
}
