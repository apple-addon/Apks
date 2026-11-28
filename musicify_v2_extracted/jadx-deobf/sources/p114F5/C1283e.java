package p114F5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: F5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1283e implements C1282d.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Method f3898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3899b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f3900c;

    public C1283e(Method method, Object obj, Object obj2) {
        this.f3898a = method;
        this.f3899b = obj;
        this.f3900c = obj2;
    }

    @Override // p114F5.C1282d.b
    public final void dispose() throws IllegalAccessException, InvocationTargetException {
        this.f3898a.invoke(this.f3899b, this.f3900c);
    }
}
