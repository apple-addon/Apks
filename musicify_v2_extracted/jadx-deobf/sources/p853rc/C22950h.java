package p853rc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;

/* JADX INFO: renamed from: rc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.pins.PinsWidgetRepository", m24904f = "PinsWidgetRepository.kt", m24905l = {81, 86}, m24906m = "queryAndCachePins")
public final class C22950h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C22953k f76646a;

    /* JADX INFO: renamed from: b */
    public ArrayList f76647b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f76648c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C22953k f76649d;

    /* JADX INFO: renamed from: e */
    public int f76650e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22950h(C22953k c22953k, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f76649d = c22953k;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f76648c = obj;
        this.f76650e |= Integer.MIN_VALUE;
        C22953k c22953k = C22953k.f76661c;
        return this.f76649d.m29268k(this);
    }
}
