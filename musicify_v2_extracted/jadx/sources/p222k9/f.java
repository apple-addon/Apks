package p222k9;

import I.k1;
import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mapapi.MapApiImpl", f = "MapApiImpl.kt", l = {98, 113, BR.displayTextTitle, BR.displayTextTitle}, m = "getBulkReverseGeocode")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f62604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f62605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f62606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f62607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k1 f62608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f62609f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k1 k1Var, c cVar) {
        super(cVar);
        this.f62608e = k1Var;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f62607d = obj;
        this.f62609f |= Integer.MIN_VALUE;
        return this.f62608e.b(this, null, null, null);
    }
}
