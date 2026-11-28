package K2;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {BR.isDescriptionEnabled, BR.drawableResId}, m = "writeScope")
public final class S extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f9951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V f9954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f9955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ T<Object> f9956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9957g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(T t9, p150gi.c cVar) {
        super(cVar);
        this.f9956f = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9955e = obj;
        this.f9957g |= Integer.MIN_VALUE;
        return this.f9956f.a(null, this);
    }
}
