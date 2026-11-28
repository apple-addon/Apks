package K2;

import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: K2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$InitDataStore", f = "DataStoreImpl.kt", l = {BR.text, BR.thumbnailImageUrl}, m = "doRun")
public final class C1582j extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1585m.a f10018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object>.a f10020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10021d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582j(C1585m.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f10020c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f10019b = obj;
        this.f10021d |= Integer.MIN_VALUE;
        return this.f10020c.d(this);
    }
}
