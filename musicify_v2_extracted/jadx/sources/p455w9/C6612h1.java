package p455w9;

import com.apple.android.music.mediaapi.repository.ErrorResponseFactory;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: renamed from: w9.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl", f = "MediaApiImpl.kt", l = {1592, 1593, 1609, 1618, 1644, 1652}, m = "getSeeAllRecommendation")
public final class C6612h1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f81417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ErrorResponseFactory f81418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a2 f81419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f81420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Exception f81421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f81422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f81423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Q f81424h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f81425j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6612h1(Q q2, c cVar) {
        super(cVar);
        this.f81424h = q2;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f81423g = obj;
        this.f81425j |= Integer.MIN_VALUE;
        return this.f81424h.L(this, null, null);
    }
}
