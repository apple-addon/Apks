package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.FileStorageConnection", f = "FileStorage.kt", l = {101}, m = "readScope")
public final class Q<R> extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f9945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M f9946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T<Object> f9949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9950f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(T t9, p150gi.c cVar) {
        super(cVar);
        this.f9949e = t9;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f9948d = obj;
        this.f9950f |= Integer.MIN_VALUE;
        return this.f9949e.b(null, this);
    }
}
