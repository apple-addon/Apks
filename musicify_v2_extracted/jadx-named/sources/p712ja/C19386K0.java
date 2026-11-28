package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.RestrictionsPreferencesManager", m24904f = "RestrictionsPreferencesManager.kt", m24905l = {C13449BR.tileDescription}, m24906m = "getShowsRating")
public final class C19386K0 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62073a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19388L0 f62074b;

    /* JADX INFO: renamed from: c */
    public int f62075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19386K0(C19388L0 c19388l0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62074b = c19388l0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62073a = obj;
        this.f62075c |= Integer.MIN_VALUE;
        return this.f62074b.m25702c(this);
    }
}
