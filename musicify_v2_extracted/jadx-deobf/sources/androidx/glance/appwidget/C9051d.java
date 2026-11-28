package androidx.glance.appwidget;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: androidx.glance.appwidget.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory", m24904f = "GlanceRemoteViewsService.kt", m24905l = {C13449BR.duration, 129, 132}, m24906m = "startSessionIfNeededAndWaitUntilReady", m24907v = 1)
public final class C9051d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f31679a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GlanceRemoteViewsService.C9042a f31680b;

    /* JADX INFO: renamed from: c */
    public int f31681c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9051d(GlanceRemoteViewsService.C9042a c9042a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f31680b = c9042a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f31679a = obj;
        this.f31681c |= Integer.MIN_VALUE;
        return GlanceRemoteViewsService.C9042a.m12358a(this.f31680b, null, this);
    }
}
