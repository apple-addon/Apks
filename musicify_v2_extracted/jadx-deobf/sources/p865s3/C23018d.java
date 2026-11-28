package p865s3;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: s3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23018d extends AbstractC23015a {
    public C23018d(AbstractC23015a initialExtras) {
        C19981l.m26525g(initialExtras, "initialExtras");
        LinkedHashMap initialExtras2 = initialExtras.f76902a;
        C19981l.m26525g(initialExtras2, "initialExtras");
        this.f76902a.putAll(initialExtras2);
    }

    @Override // p865s3.AbstractC23015a
    /* JADX INFO: renamed from: a */
    public final <T> T mo29348a(AbstractC23015a.b<T> bVar) {
        return (T) this.f76902a.get(bVar);
    }

    public /* synthetic */ C23018d(Object obj) {
        this((AbstractC23015a) AbstractC23015a.a.f76903b);
    }
}
