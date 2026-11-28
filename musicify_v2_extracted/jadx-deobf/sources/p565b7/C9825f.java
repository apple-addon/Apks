package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.HomeMediaProvider", m24904f = "HomeMediaProvider.kt", m24905l = {C13449BR.isEnabled}, m24906m = "fetchListenNowModuleTypes")
public final class C9825f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C9828i f35820a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f35821b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9828i f35822c;

    /* JADX INFO: renamed from: d */
    public int f35823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9825f(C9828i c9828i, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35822c = c9828i;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35821b = obj;
        this.f35823d |= Integer.MIN_VALUE;
        return this.f35822c.m14162d(this);
    }
}
