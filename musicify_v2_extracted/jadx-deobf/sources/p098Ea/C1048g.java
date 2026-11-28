package p098Ea;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ea.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper", m24904f = "VoiceSearchHelper.kt", m24905l = {706}, m24906m = "makeSearchRequest")
public final class C1048g extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1043b f3335a;

    /* JADX INFO: renamed from: b */
    public C1043b.a f3336b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f3337c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1043b f3338d;

    /* JADX INFO: renamed from: e */
    public int f3339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1048g(C1043b c1043b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f3338d = c1043b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f3337c = obj;
        this.f3339e |= Integer.MIN_VALUE;
        return C1043b.m1768e(this.f3338d, null, null, null, this);
    }
}
