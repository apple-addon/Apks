package p198j6;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends n implements l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<View> f60227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f60228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f60229c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, ViewTreeObserver viewTreeObserver, j jVar) {
        super(1);
        this.f60227a = kVar;
        this.f60228b = viewTreeObserver;
        this.f60229c = jVar;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        this.f60227a.p(this.f60228b, this.f60229c);
        return Unit.f62964a;
    }
}
