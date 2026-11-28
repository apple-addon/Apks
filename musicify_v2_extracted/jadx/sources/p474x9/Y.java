package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getConcert")
public final class Y extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(P0 p8, c cVar) {
        super(cVar);
        this.f83336e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83335d = obj;
        this.f83337f |= Integer.MIN_VALUE;
        return this.f83336e.w(null, null, null, null, null, null, this);
    }
}
