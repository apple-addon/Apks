package p710j8;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j8.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.LocationOptionUtil", m24904f = "LocationOptionUtil.kt", m24905l = {45}, m24906m = "getCachedSelectedLocationOption")
public final class C19333G extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19328B f61834a;

    /* JADX INFO: renamed from: b */
    public String f61835b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f61836c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19336J f61837d;

    /* JADX INFO: renamed from: e */
    public int f61838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19333G(C19336J c19336j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61837d = c19336j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61836c = obj;
        this.f61838e |= Integer.MIN_VALUE;
        C19336J c19336j = C19336J.f61848a;
        return this.f61837d.m25656e(null, this);
    }
}
