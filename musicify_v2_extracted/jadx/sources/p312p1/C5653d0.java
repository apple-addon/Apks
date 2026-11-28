package p312p1;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: p1.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", f = "PlatformTextInputModifierNode.kt", l = {219}, m = "textInputSession", v = 1)
public final class C5653d0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f67898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5663i0 f67899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67900c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5653d0(C5663i0 c5663i0, c cVar) {
        super(cVar);
        this.f67899b = c5663i0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67898a = obj;
        this.f67900c |= Integer.MIN_VALUE;
        return this.f67899b.a(null, null, this);
    }
}
