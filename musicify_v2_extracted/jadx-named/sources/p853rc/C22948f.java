package p853rc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: rc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidgetRepository", m24904f = "PinsWidgetRepository.kt", m24905l = {54, 60}, m24906m = "getOrPopulateCollectionItem")
public final class C22948f extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22953k f76640a;

    /* JADX INFO: renamed from: b */
    public String f76641b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f76642c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C22953k f76643d;

    /* JADX INFO: renamed from: e */
    public int f76644e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22948f(C22953k c22953k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76643d = c22953k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76642c = obj;
        this.f76644e |= Integer.MIN_VALUE;
        return this.f76643d.m29266i(null, this);
    }
}
