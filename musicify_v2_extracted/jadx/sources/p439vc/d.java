package p439vc;

import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidget", f = "RecommendationsWidget.kt", l = {56, 81}, m = "provideGlance")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f77609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f77610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f77611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f77612d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, c cVar) {
        super(cVar);
        this.f77611c = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f77610b = obj;
        this.f77612d |= Integer.MIN_VALUE;
        return this.f77611c.e(null, null, this);
    }
}
