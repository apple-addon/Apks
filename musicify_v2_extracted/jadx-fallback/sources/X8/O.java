package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O implements com.airbnb.epoxy.b0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f25937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f25938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f25939c;

    public O(X8.m0 r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f25937a = r1
            r0.f25938b = r2
            r0.f25939c = r3
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2, int r3) {
            r0 = this;
            c8.a r1 = (p054c8.a) r1
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            X8.m0 r1 = r0.f25937a
            com.apple.android.music.room.h r1 = r1.f26057g
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.f25938b
            com.apple.android.music.mediaapi.models.EditorialElement r2 = (com.apple.android.music.mediaapi.models.EditorialElement) r2
            r1.getClass()
            int r0 = r0.f25939c
            com.apple.android.music.room.h.a(r2, r0)
            return
    }
}
