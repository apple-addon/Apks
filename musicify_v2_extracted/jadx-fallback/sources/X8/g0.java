package X8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends p054c8.a {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final /* synthetic */ X8.m0 f26009X;

    public g0(X8.m0 r1) {
            r0 = this;
            r0.f26009X = r1
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void u(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
            r1 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            X8.m0 r1 = r1.f26009X
            r1.getClass()
            com.apple.android.music.room.h r1 = r1.f26057g
            java.util.LinkedHashSet r1 = r1.f48633a
            r1.add(r2)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void v(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
            r1 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r2, r0)
            X8.m0 r1 = r1.f26009X
            r1.getClass()
            com.apple.android.music.room.h r1 = r1.f26057g
            java.util.LinkedHashSet r1 = r1.f48633a
            r1.remove(r2)
            return
    }
}
