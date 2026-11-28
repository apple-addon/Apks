package p710j8;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j8.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.LocationOptionUtil", m24904f = "LocationOptionUtil.kt", m24905l = {60, 63}, m24906m = "getCachedNearbyLocationOption")
public final class C19332F extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19328B f61829a;

    /* JADX INFO: renamed from: b */
    public String f61830b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f61831c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19336J f61832d;

    /* JADX INFO: renamed from: e */
    public int f61833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19332F(C19336J c19336j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61832d = c19336j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61831c = obj;
        this.f61833e |= Integer.MIN_VALUE;
        return this.f61832d.m25655d(null, this);
    }
}
