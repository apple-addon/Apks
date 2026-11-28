package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiAnthemImpl", f = "MediaApiAnthemImpl.kt", l = {143, BR.hasPrevious, BR.height, BR.height}, m = "postIntelligencePlaylistEdit")
public final class C6788d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6791e f83399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83400f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6788d(C6791e c6791e, c cVar) {
        super(cVar);
        this.f83399e = c6791e;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83398d = obj;
        this.f83400f |= Integer.MIN_VALUE;
        return this.f83399e.b(null, null, null, null, null, null, null, null, null, null, this);
    }
}
