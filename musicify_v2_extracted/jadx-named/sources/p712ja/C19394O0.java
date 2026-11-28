package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SearchPreferencesManager", m24904f = "SearchPreferencesManager.kt", m24905l = {C13449BR.isAddMusicMode}, m24906m = "getRecentSearchesMediaEntity")
public final class C19394O0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62115a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19390M0 f62116b;

    /* JADX INFO: renamed from: c */
    public int f62117c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19394O0(C19390M0 c19390m0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62116b = c19390m0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62115a = obj;
        this.f62117c |= Integer.MIN_VALUE;
        return C19390M0.m25703a(this.f62116b, this);
    }
}
