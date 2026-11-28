package p098Ea;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ea.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper", m24904f = "VoiceSearchHelper.kt", m24905l = {545}, m24906m = "makeOldRequest")
public final class C1046e extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1043b.b f3326a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3327b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1043b f3328c;

    /* JADX INFO: renamed from: d */
    public int f3329d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1046e(C1043b c1043b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f3328c = c1043b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f3327b = obj;
        this.f3329d |= Integer.MIN_VALUE;
        return C1043b.m1766c(this.f3328c, null, null, null, null, this);
    }
}
