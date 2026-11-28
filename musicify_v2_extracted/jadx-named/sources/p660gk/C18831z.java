package p660gk;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: gk.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18831z {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f60504a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final C18830y m25079a() {
        return new C18830y(this.f60504a);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC18817l m25080b(AbstractC18817l element, String key) {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(element, "element");
        return (AbstractC18817l) this.f60504a.put(key, element);
    }
}
