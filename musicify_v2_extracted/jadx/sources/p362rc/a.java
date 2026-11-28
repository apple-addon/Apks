package p362rc;

import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.pins.PinsWidget", f = "PinsWidget.kt", l = {51, 78}, m = "provideGlance")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f74899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f74900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f74901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74902d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, c cVar) {
        super(cVar);
        this.f74901c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f74900b = obj;
        this.f74902d |= Integer.MIN_VALUE;
        return this.f74901c.e(null, null, this);
    }
}
