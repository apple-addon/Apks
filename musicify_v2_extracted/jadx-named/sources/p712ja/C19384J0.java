package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.RestrictionsPreferencesManager", m24904f = "RestrictionsPreferencesManager.kt", m24905l = {C13449BR.skipTopPadding}, m24906m = "getMoviesRating")
public final class C19384J0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62068a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19388L0 f62069b;

    /* JADX INFO: renamed from: c */
    public int f62070c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19384J0(C19388L0 c19388l0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62069b = c19388l0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62068a = obj;
        this.f62070c |= Integer.MIN_VALUE;
        return this.f62069b.m25701b(this);
    }
}
