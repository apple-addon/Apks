package p897uc;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: uc.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidgetRepository", m24904f = "RecentlyPlayedWidgetRepository.kt", m24905l = {86, 88}, m24906m = "queryRecentlyPlayed")
public final class C23452I extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f78320a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23453J f78321b;

    /* JADX INFO: renamed from: c */
    public int f78322c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23452I(C23453J c23453j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f78321b = c23453j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f78320a = obj;
        this.f78322c |= Integer.MIN_VALUE;
        return this.f78321b.m29747k(false, this);
    }
}
