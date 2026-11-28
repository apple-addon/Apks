package Q7;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion", f = "UpsellBannerUtils.kt", l = {BR.isDarkArtwork, BR.isDescriptionEnabled, BR.isDescriptionVisible}, m = "getStaticUpsellBannerTitle")
public final class k extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f15715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n.a f15717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(n.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f15717c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f15716b = obj;
        this.f15718d |= Integer.MIN_VALUE;
        return this.f15717c.b(this);
    }
}
