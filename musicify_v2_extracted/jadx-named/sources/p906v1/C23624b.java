package p906v1;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p295O1.C4297k;

/* JADX INFO: renamed from: v1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", m24904f = "ComposeScrollCaptureCallback.android.kt", m24905l = {C13449BR.explanation, 138, 142}, m24906m = "onScrollCaptureImageRequest", m24907v = 1)
public final class C23624b extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f78918a;

    /* JADX INFO: renamed from: b */
    public C4297k f78919b;

    /* JADX INFO: renamed from: c */
    public int f78920c;

    /* JADX INFO: renamed from: d */
    public int f78921d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f78922e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScrollCaptureCallbackC23623a f78923f;

    /* JADX INFO: renamed from: g */
    public int f78924g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23624b(ScrollCaptureCallbackC23623a scrollCaptureCallbackC23623a, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f78923f = scrollCaptureCallbackC23623a;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f78922e = obj;
        this.f78924g |= Integer.MIN_VALUE;
        return ScrollCaptureCallbackC23623a.m29972a(this.f78923f, null, null, this);
    }
}
