package K2;

import Nj.C1722s;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {BR.isLoading, BR.isPlayerVisible, BR.isPointerOnTop}, m = "handleUpdate")
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1585m f10092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1722s f10093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10096f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1585m c1585m, p150gi.c cVar) {
        super(cVar);
        this.f10095e = c1585m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10094d = obj;
        this.f10096f |= Integer.MIN_VALUE;
        return C1585m.c(this.f10095e, null, this);
    }
}
