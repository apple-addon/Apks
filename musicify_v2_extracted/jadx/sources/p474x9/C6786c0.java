package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getEditorialGrouping")
public final class C6786c0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83393f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6786c0(P0 p8, c cVar) {
        super(cVar);
        this.f83392e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83391d = obj;
        this.f83393f |= Integer.MIN_VALUE;
        return this.f83392e.r(null, null, null, null, null, null, null, this);
    }
}
