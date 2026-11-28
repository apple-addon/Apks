package p202ja;

import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: ja.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.AppStatePreferencesManager", f = "AppStatePreferencesManager.kt", l = {1459, 1460, 1461, 1462, 1463, 1464, 1465, 1466, 1477}, m = "clearAllPreferencesInternal")
public final class C5111e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C5107c f60787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E0 f60788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f60790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f60791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f60792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f60793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f60794h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f60795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f60796k;
    public final /* synthetic */ C5107c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f60797x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5111e(C5107c c5107c, c cVar) {
        super(cVar);
        this.l = c5107c;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60796k = obj;
        this.f60797x |= Integer.MIN_VALUE;
        return C5107c.a(this.l, this);
    }
}
