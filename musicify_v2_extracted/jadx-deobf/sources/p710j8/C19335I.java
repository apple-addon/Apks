package p710j8;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j8.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.concerts.LocationOptionUtil", m24904f = "LocationOptionUtil.kt", m24905l = {37, 39, 39}, m24906m = "getSelectedLocationOption")
public final class C19335I extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19336J f61843a;

    /* JADX INFO: renamed from: b */
    public C19328B f61844b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f61845c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19336J f61846d;

    /* JADX INFO: renamed from: e */
    public int f61847e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19335I(C19336J c19336j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61846d = c19336j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61845c = obj;
        this.f61847e |= Integer.MIN_VALUE;
        return this.f61846d.m25658h(this);
    }
}
