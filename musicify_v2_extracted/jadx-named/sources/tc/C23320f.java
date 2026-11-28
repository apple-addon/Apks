package tc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: tc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.radio.RadioWidgetRepository", m24904f = "RadioWidgetRepository.kt", m24905l = {44}, m24906m = "queryLiveStations")
public final class C23320f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f77980a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23321g f77981b;

    /* JADX INFO: renamed from: c */
    public int f77982c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23320f(C23321g c23321g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f77981b = c23321g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f77980a = obj;
        this.f77982c |= Integer.MIN_VALUE;
        return this.f77981b.m29628j(this);
    }
}
