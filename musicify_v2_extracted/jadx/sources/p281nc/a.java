package p281nc;

import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.charts.ChartsWidget", f = "ChartsWidget.kt", l = {56, 81}, m = "provideGlance")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f65805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f65806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f65807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65808d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, c cVar) {
        super(cVar);
        this.f65807c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65806b = obj;
        this.f65808d |= Integer.MIN_VALUE;
        return this.f65807c.e(null, null, this);
    }
}
