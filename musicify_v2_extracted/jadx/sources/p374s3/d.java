package p374s3;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a {
    public d(a initialExtras) {
        l.g(initialExtras, "initialExtras");
        LinkedHashMap initialExtras2 = initialExtras.f75176a;
        l.g(initialExtras2, "initialExtras");
        this.f75176a.putAll(initialExtras2);
    }

    @Override // p374s3.a
    public final <T> T a(a.b<T> bVar) {
        return (T) this.f75176a.get(bVar);
    }

    public /* synthetic */ d(Object obj) {
        this((a) a.C0822a.f75177b);
    }
}
