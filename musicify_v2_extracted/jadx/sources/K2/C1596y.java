package K2;

import com.apple.android.music.playback.BR;
import java.io.Serializable;

/* JADX INFO: renamed from: K2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {BR.screenshots, BR.searchHint, 368, BR.secondaryLabelColor, BR.showBottomMargin, BR.showDescription}, m = "readDataOrHandleCorruption")
public final class C1596y extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f10126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.F f10127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10128e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10131h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10132j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1596y(C1585m c1585m, p150gi.c cVar) {
        super(cVar);
        this.f10131h = c1585m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10130g = obj;
        this.f10132j |= Integer.MIN_VALUE;
        return C1585m.f(this.f10131h, false, this);
    }
}
