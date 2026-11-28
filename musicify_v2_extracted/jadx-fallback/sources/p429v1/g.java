package p429v1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", l = {324}, m = "scrollBy", v = 1)
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f77175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A1.m f77176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77177c;

    public g(A1.m r1, p150gi.c r2) {
            r0 = this;
            r0.f77176b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f77175a = r2
            int r2 = r1.f77177c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f77177c = r2
            A1.m r2 = r1.f77176b
            r0 = 0
            java.lang.Object r1 = r2.b(r0, r1)
            return r1
    }
}
