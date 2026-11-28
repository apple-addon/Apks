package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "reportAConcern")
public final class O0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83213f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0(P0 p8, c cVar) {
        super(cVar);
        this.f83212e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83211d = obj;
        this.f83213f |= Integer.MIN_VALUE;
        return this.f83212e.s(null, null, null, null, null, this);
    }
}
