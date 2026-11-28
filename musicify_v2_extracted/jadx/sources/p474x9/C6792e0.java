package p474x9;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiDefaultImpl", f = "MediaApiDefaultImpl.kt", l = {640, 655, 658, 658}, m = "getInflectionPoints")
public final class C6792e0 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0 f83411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83412f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6792e0(P0 p8, c cVar) {
        super(cVar);
        this.f83411e = p8;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83410d = obj;
        this.f83412f |= Integer.MIN_VALUE;
        return this.f83411e.g(null, null, null, null, null, this);
    }
}
