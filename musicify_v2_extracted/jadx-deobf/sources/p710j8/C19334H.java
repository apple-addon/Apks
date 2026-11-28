package p710j8;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j8.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.LocationOptionUtil", m24904f = "LocationOptionUtil.kt", m24905l = {31, 33}, m24906m = "getRecentLocationOptions")
public final class C19334H extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19336J f61839a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61840b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19336J f61841c;

    /* JADX INFO: renamed from: d */
    public int f61842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19334H(C19336J c19336j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61841c = c19336j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61840b = obj;
        this.f61842d |= Integer.MIN_VALUE;
        return this.f61841c.m25657g(this);
    }
}
