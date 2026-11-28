package p312p1;

import F.C;
import Pj.j;
import androidx.compose.ui.platform.b;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: p1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", l = {2196, 2231}, m = "boundsUpdatesEventLoop$ui", v = 1)
public final class C5683t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C f68031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f68032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f68033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f68034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68035e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5683t(b bVar, c cVar) {
        super(cVar);
        this.f68034d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f68033c = obj;
        this.f68035e |= Integer.MIN_VALUE;
        return this.f68034d.l(this);
    }
}
