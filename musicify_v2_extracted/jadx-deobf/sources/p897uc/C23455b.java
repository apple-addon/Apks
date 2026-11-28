package p897uc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: uc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget", m24904f = "RecentlyPlayedWidget.kt", m24905l = {48, 73}, m24906m = "provideGlance")
public final class C23455b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f78335a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f78336b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23458e f78337c;

    /* JADX INFO: renamed from: d */
    public int f78338d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23455b(C23458e c23458e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f78337c = c23458e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f78336b = obj;
        this.f78338d |= Integer.MIN_VALUE;
        return this.f78337c.mo10643e(null, null, this);
    }
}
