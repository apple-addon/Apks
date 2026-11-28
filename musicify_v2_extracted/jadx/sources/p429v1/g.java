package p429v1;

import A1.m;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", l = {324}, m = "scrollBy", v = 1)
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f77175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f77176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77177c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, c cVar) {
        super(cVar);
        this.f77176b = mVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f77175a = obj;
        this.f77177c |= Integer.MIN_VALUE;
        return this.f77176b.b(0.0f, this);
    }
}
