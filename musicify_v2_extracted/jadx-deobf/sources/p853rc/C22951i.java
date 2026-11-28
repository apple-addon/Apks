package p853rc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: rc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidgetRepository", m24904f = "PinsWidgetRepository.kt", m24905l = {142}, m24906m = "queryLibraryPins")
public final class C22951i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f76651a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C22953k f76652b;

    /* JADX INFO: renamed from: c */
    public int f76653c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22951i(C22953k c22953k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76652b = c22953k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76651a = obj;
        this.f76653c |= Integer.MIN_VALUE;
        return this.f76652b.m29269l(this);
    }
}
