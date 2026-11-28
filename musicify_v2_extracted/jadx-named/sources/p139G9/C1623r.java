package p139G9;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: G9.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionRepository", m24904f = "AnthemSessionRepository.kt", m24905l = {94}, m24906m = "queryAnthem")
public final class C1623r extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1624s f5254a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5255b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1624s f5256c;

    /* JADX INFO: renamed from: d */
    public int f5257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1623r(C1624s c1624s, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f5256c = c1624s;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f5255b = obj;
        this.f5257d |= Integer.MIN_VALUE;
        return this.f5256c.m2714e(null, null, null, null, null, null, null, null, null, this);
    }
}
