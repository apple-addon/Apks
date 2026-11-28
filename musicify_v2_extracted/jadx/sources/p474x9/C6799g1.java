package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiRadioImpl", f = "MediaApiRadioImpl.kt", l = {73, 88, 91, 91}, m = "getNextTracks")
public final class C6799g1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C6808j1 f83439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83440f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6799g1(C6808j1 c6808j1, c cVar) {
        super(cVar);
        this.f83439e = c6808j1;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83438d = obj;
        this.f83440f |= Integer.MIN_VALUE;
        return this.f83439e.b(null, null, null, null, null, null, this);
    }
}
