package vc;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: vc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.widget.recommendations.RecommendationsWidget", m24904f = "RecommendationsWidget.kt", m24905l = {56, 81}, m24906m = "provideGlance")
public final class C23725d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f79368a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f79369b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23728g f79370c;

    /* JADX INFO: renamed from: d */
    public int f79371d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23725d(C23728g c23728g, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f79370c = c23728g;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f79369b = obj;
        this.f79371d |= Integer.MIN_VALUE;
        return this.f79370c.mo10643e(null, null, this);
    }
}
