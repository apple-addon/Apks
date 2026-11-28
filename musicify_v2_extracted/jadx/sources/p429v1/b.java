package p429v1;

import O1.k;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", l = {BR.explanation, 138, 142}, m = "onScrollCaptureImageRequest", v = 1)
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f77162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f77163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f77164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f77165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f77166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f77167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f77168g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, c cVar) {
        super(cVar);
        this.f77167f = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f77166e = obj;
        this.f77168g |= Integer.MIN_VALUE;
        return a.a(this.f77167f, null, null, this);
    }
}
