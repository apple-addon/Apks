package Z2;

import android.content.Context;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: Z2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetSession", f = "AppWidgetSession.kt", l = {BR.hideEndMargin, BR.isActionDisabled, BR.isActionDisabled, BR.isActionDisabled, BR.isActionDisabled}, m = "processEmittableTree$suspendImpl", v = 1)
public final class C2766m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f27813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f27814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X2.p f27815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f27816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2764l f27817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27818f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2766m(C2764l c2764l, p150gi.c cVar) {
        super(cVar);
        this.f27817e = c2764l;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f27816d = obj;
        this.f27818f |= Integer.MIN_VALUE;
        return C2764l.j(this.f27817e, null, null, this);
    }
}
