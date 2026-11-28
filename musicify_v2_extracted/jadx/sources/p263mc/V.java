package p263mc;

import kotlin.jvm.internal.F;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.widget.WidgetHelper", f = "WidgetHelper.kt", l = {819}, m = "requestPlaceholderBitmap-jTug3wk")
public final class V extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F f65336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f65337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O f65338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f65339d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(O o10, c cVar) {
        super(cVar);
        this.f65338c = o10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f65337b = obj;
        this.f65339d |= Integer.MIN_VALUE;
        return this.f65338c.o(null, 0.0f, 0, 0.0f, false, this);
    }
}
