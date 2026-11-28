package p001if;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends android.view.ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.chip.Chip f59841a;

    public b(com.google.android.material.chip.Chip r1) {
            r0 = this;
            r0.f59841a = r1
            r0.<init>()
            return
    }

    @Override // android.view.ViewOutlineProvider
    @android.annotation.TargetApi(21)
    public final void getOutline(android.view.View r1, android.graphics.Outline r2) {
            r0 = this;
            com.google.android.material.chip.Chip r0 = r0.f59841a
            com.google.android.material.chip.a r0 = r0.f54556e
            if (r0 == 0) goto La
            r0.getOutline(r2)
            return
        La:
            r0 = 0
            r2.setAlpha(r0)
            return
    }
}
