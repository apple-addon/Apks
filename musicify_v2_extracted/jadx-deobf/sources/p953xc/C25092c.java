package p953xc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: xc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$Companion", m24904f = "SVGroupActivitiesImpl.kt", m24905l = {56}, m24906m = "create")
public final class C25092c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f85604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25093d.a f85605b;

    /* JADX INFO: renamed from: c */
    public int f85606c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25092c(C25093d.a aVar, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85605b = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85604a = obj;
        this.f85606c |= Integer.MIN_VALUE;
        return this.f85605b.m31190a(null, this);
    }
}
