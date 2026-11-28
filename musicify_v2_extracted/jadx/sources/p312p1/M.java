package p312p1;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", f = "AndroidPlatformTextInputSession.android.kt", l = {71}, m = "startInputMethod", v = 1)
public final class M extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f67817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67818c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(P p8, c cVar) {
        super(cVar);
        this.f67817b = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67816a = obj;
        this.f67818c |= Integer.MIN_VALUE;
        return this.f67817b.a(null, this);
    }
}
