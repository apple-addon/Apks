package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getStoreFront")
public final class E0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83078f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E0(P0 p8, c cVar) {
        super(cVar);
        this.f83077e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83076d = obj;
        this.f83078f |= Integer.MIN_VALUE;
        return this.f83077e.C(null, null, null, this);
    }
}
