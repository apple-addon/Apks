package p301ob;

import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.foothill.MescalUtils", f = "MescalUtils.kt", l = {39, 44}, m = "primeSession")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f67287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e.a f67288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f67289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f67290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f67291e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f67292f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e eVar, c cVar) {
        super(cVar);
        this.f67291e = eVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f67290d = obj;
        this.f67292f |= Integer.MIN_VALUE;
        return this.f67291e.e(null, null, this);
    }
}
