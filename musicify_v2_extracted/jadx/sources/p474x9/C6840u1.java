package p474x9;

import com.google.android.gms.internal.cast.C4401g0;
import p150gi.c;
import p150gi.e;

/* JADX INFO: renamed from: x9.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchLandingImpl", f = "MediaApiSearchLandingImpl.kt", l = {52, 67, 70, 70}, m = "getSearchRecommendations")
public final class C6840u1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4401g0 f83621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83622f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6840u1(C4401g0 c4401g0, c cVar) {
        super(cVar);
        this.f83621e = c4401g0;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83620d = obj;
        this.f83622f |= Integer.MIN_VALUE;
        return this.f83621e.a(null, null, null, null, null, this);
    }
}
