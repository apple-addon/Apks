package p712ja;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: ja.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager", m24904f = "ConcertsPreferencesManager.kt", m24905l = {C13449BR.reaction}, m24906m = "getConcertRecentLocationsCoordinates")
public final class C19470x extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19458r f62586a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f62587b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19458r f62588c;

    /* JADX INFO: renamed from: d */
    public int f62589d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19470x(C19458r c19458r, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62588c = c19458r;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62587b = obj;
        this.f62589d |= Integer.MIN_VALUE;
        return this.f62588c.m25816e(this);
    }
}
