package p098Ea;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Ea.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.search.google.VoiceSearchHelper", m24904f = "VoiceSearchHelper.kt", m24905l = {C13449BR.impressionIds, C13449BR.isAvailable, C13449BR.isExplanationVisible}, m24906m = "search")
public final class C1051j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C1043b f3341a;

    /* JADX INFO: renamed from: b */
    public boolean f3342b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f3343c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1043b f3344d;

    /* JADX INFO: renamed from: e */
    public int f3345e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1051j(C1043b c1043b, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f3344d = c1043b;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f3343c = obj;
        this.f3345e |= Integer.MIN_VALUE;
        C1043b c1043b = C1043b.f3301a;
        return this.f3344d.m1776m(null, null, false, this);
    }
}
