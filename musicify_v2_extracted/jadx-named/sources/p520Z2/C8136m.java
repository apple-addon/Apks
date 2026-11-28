package p520Z2;

import android.content.Context;
import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p480X2.AbstractC7613p;

/* JADX INFO: renamed from: Z2.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetSession", m24904f = "AppWidgetSession.kt", m24905l = {C13449BR.hideEndMargin, C13449BR.isActionDisabled, C13449BR.isActionDisabled, C13449BR.isActionDisabled, C13449BR.isActionDisabled}, m24906m = "processEmittableTree$suspendImpl", m24907v = 1)
public final class C8136m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f28206a;

    /* JADX INFO: renamed from: b */
    public Context f28207b;

    /* JADX INFO: renamed from: c */
    public AbstractC7613p f28208c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f28209d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8133l f28210e;

    /* JADX INFO: renamed from: f */
    public int f28211f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8136m(C8133l c8133l, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f28210e = c8133l;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f28209d = obj;
        this.f28211f |= Integer.MIN_VALUE;
        return C8133l.m10657j(this.f28210e, null, null, this);
    }
}
