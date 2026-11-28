package p520Z2;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.List;

/* JADX INFO: renamed from: Z2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetSession", m24904f = "AppWidgetSession.kt", m24905l = {C13449BR.itemChecked}, m24906m = "recreateWithEvents$suspendImpl", m24907v = 1)
public final class C8145p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C8133l f28249a;

    /* JADX INFO: renamed from: b */
    public C8133l f28250b;

    /* JADX INFO: renamed from: c */
    public List f28251c;

    /* JADX INFO: renamed from: d */
    public int f28252d;

    /* JADX INFO: renamed from: e */
    public int f28253e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f28254f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C8133l f28255g;

    /* JADX INFO: renamed from: h */
    public int f28256h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8145p(C8133l c8133l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28255g = c8133l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28254f = obj;
        this.f28256h |= Integer.MIN_VALUE;
        return C8133l.m10659l(this.f28255g, null, this);
    }
}
