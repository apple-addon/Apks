package K2;

import com.apple.android.music.playback.BR;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: K2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {BR.memoryUsageString, BR.monthTextColor, BR.normalScale}, m = "readDataAndUpdateCache")
public final class C1593v extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1585m f10110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k0 f10111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f10113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f10114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10115f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1593v(C1585m<Object> c1585m, Continuation<? super C1593v> continuation) {
        super(continuation);
        this.f10114e = c1585m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10113d = obj;
        this.f10115f |= Integer.MIN_VALUE;
        return C1585m.e(this.f10114e, false, this);
    }
}
