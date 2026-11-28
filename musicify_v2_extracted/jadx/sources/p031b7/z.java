package p031b7;

import com.apple.android.music.playback.BR;
import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.LibraryMediaProvider", f = "LibraryMediaProvider.kt", l = {463, BR.widthPercent}, m = "provideChildrenForPlaylistFolder")
public final class z extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f35381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public B f35382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f35384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35385e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(B b10, c cVar) {
        super(cVar);
        this.f35384d = b10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35383c = obj;
        this.f35385e |= Integer.MIN_VALUE;
        return this.f35384d.q(null, this);
    }
}
