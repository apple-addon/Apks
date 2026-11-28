package p215K2;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p019Aj.AbstractC0144C;
import p537Zj.InterfaceC8346a;

/* JADX INFO: renamed from: K2.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.RunOnce", m24904f = "DataStoreImpl.kt", m24905l = {544, 497}, m24906m = "runIfNeeded")
public final class C3114c0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public AbstractC0144C f10087a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8346a f10088b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f10089c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC0144C f10090d;

    /* JADX INFO: renamed from: e */
    public int f10091e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3114c0(AbstractC0144C abstractC0144C, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f10090d = abstractC0144C;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f10089c = obj;
        this.f10091e |= Integer.MIN_VALUE;
        return this.f10090d.m328i(this);
    }
}
