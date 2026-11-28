package p418u8;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f76501a = new LinkedHashMap();

    @Override // p418u8.b
    public final a a(a.EnumC0835a type) {
        a aVar;
        l.g(type, "type");
        synchronized (this) {
            aVar = (a) this.f76501a.get(type);
        }
        return aVar;
    }
}
