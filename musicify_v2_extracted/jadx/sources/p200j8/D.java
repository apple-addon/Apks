package p200j8;

import java.util.List;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.concerts.LocationOptionUtil", f = "LocationOptionUtil.kt", l = {80}, m = "fetchBulkReverseGeocode")
public final class D extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f60249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f60250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f60251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60252d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(J j10, c cVar) {
        super(cVar);
        this.f60251c = j10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f60250b = obj;
        this.f60252d |= Integer.MIN_VALUE;
        J j10 = J.f60277a;
        return this.f60251c.b(null, this);
    }
}
