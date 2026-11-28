package p343Q7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Q7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion", m24904f = "UpsellBannerUtils.kt", m24905l = {C13449BR.isDarkArtwork, C13449BR.isDescriptionEnabled, C13449BR.isDescriptionVisible}, m24906m = "getStaticUpsellBannerTitle")
public final class C4752k extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public String f15911a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15912b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4755n.a f15913c;

    /* JADX INFO: renamed from: d */
    public int f15914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4752k(C4755n.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f15913c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f15912b = obj;
        this.f15914d |= Integer.MIN_VALUE;
        return this.f15913c.m7040b(this);
    }
}
