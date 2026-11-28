package p263mc;

import Z2.C2758i;
import android.content.Context;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: mc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.BaseConfigurableWidgetRepository", f = "BaseConfigurableWidgetRepository.kt", l = {91, 95}, m = "setDataSource")
public final class C5486e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC5489h f65354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f65355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2758i f65356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f65358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC5489h f65359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f65360g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5486e(AbstractC5489h abstractC5489h, c cVar) {
        super(cVar);
        this.f65359f = abstractC5489h;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65358e = obj;
        this.f65360g |= Integer.MIN_VALUE;
        return this.f65359f.i(0, null, null, this);
    }
}
