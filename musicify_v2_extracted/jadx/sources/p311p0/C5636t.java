package p311p0;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: p0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl", f = "PlatformSelectionBehaviors.android.kt", l = {BR.secondaryLabelColor, BR.showBottomMargin}, m = "classifyText-M8tDOmk", v = 1)
public final class C5636t extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f67699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f67700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Zj.c f67701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f67702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f67703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5640x f67704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f67705g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5636t(C5640x c5640x, c cVar) {
        super(cVar);
        this.f67704f = c5640x;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67703e = obj;
        this.f67705g |= Integer.MIN_VALUE;
        return C5640x.d(this.f67704f, null, 0L, null, this);
    }
}
