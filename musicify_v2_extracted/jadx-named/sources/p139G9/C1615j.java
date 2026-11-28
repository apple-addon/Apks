package p139G9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: G9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", m24904f = "AnthemSessionManagerImpl.kt", m24905l = {51}, m24906m = "initialize")
public final class C1615j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1612g f5209a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5210b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1612g f5211c;

    /* JADX INFO: renamed from: d */
    public int f5212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1615j(C1612g c1612g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5211c = c1612g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5210b = obj;
        this.f5212d |= Integer.MIN_VALUE;
        return this.f5211c.m2705e(null, null, null, null, this);
    }
}
