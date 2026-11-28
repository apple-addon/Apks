package p401tc;

import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.radio.RadioWidget", f = "RadioWidget.kt", l = {50, 69}, m = "provideGlance")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f76216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f76217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f76218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f76219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, c cVar) {
        super(cVar);
        this.f76218c = dVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f76217b = obj;
        this.f76219d |= Integer.MIN_VALUE;
        return this.f76218c.e(null, null, this);
    }
}
