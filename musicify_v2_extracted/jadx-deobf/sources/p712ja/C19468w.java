package p712ja;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager", m24904f = "ConcertsPreferencesManager.kt", m24905l = {332}, m24906m = "getConcertNearbyCoordinate")
public final class C19468w extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19458r f62583b;

    /* JADX INFO: renamed from: c */
    public int f62584c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19468w(C19458r c19458r, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62583b = c19458r;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62582a = obj;
        this.f62584c |= Integer.MIN_VALUE;
        return this.f62583b.m25815d(this);
    }
}
