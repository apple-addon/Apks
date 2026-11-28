package K2;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {BR.querySummarizationText}, m = "writeData$datastore_core_release")
public final class I extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.D f9917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9920d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(C1585m c1585m, p150gi.c cVar) {
        super(cVar);
        this.f9919c = c1585m;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9918b = obj;
        this.f9920d |= Integer.MIN_VALUE;
        return this.f9919c.j(null, false, this);
    }
}
