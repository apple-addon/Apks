package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;

/* JADX INFO: renamed from: b7.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.spotlightSubtitle}, m24906m = "parseStationsForBroadcasters")
public final class C9814T extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public ArrayList f35750a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f35751b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9819Y f35752c;

    /* JADX INFO: renamed from: d */
    public int f35753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9814T(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35752c = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35751b = obj;
        this.f35753d |= Integer.MIN_VALUE;
        return this.f35752c.m14150k(null, this);
    }
}
