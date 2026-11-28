package F5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Method f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3887c;

    public e(Method method, Object obj, Object obj2) {
        this.f3885a = method;
        this.f3886b = obj;
        this.f3887c = obj2;
    }

    @Override // F5.d.b
    public final void dispose() throws IllegalAccessException, InvocationTargetException {
        this.f3885a.invoke(this.f3886b, this.f3887c);
    }
}
