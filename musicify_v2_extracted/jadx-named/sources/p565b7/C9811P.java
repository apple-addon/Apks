package p565b7;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: b7.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.androidauto.RadioMediaProvider", m24904f = "RadioMediaProvider.kt", m24905l = {C13449BR.pointerCenterX}, m24906m = "fetchRadioByGenre")
public final class C9811P extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f35741a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9819Y f35742b;

    /* JADX INFO: renamed from: c */
    public int f35743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9811P(C9819Y c9819y, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f35742b = c9819y;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f35741a = obj;
        this.f35743c |= Integer.MIN_VALUE;
        return this.f35742b.m14147h(this);
    }
}
