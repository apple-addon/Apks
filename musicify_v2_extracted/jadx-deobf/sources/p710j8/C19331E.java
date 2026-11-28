package p710j8;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j8.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.LocationOptionUtil", m24904f = "LocationOptionUtil.kt", m24905l = {121}, m24906m = "fetchReverseGeocode")
public final class C19331E extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19336J f61824a;

    /* JADX INFO: renamed from: b */
    public C19328B f61825b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f61826c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19336J f61827d;

    /* JADX INFO: renamed from: e */
    public int f61828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19331E(C19336J c19336j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61827d = c19336j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61826c = obj;
        this.f61828e |= Integer.MIN_VALUE;
        return this.f61827d.m25654c(null, this);
    }
}
