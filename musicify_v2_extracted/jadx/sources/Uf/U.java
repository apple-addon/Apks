package Uf;

import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends AbstractC2483i<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f22724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y.b f22725b;

    public U(Map.Entry entry, Y.b bVar) {
        this.f22724a = entry;
        this.f22725b = bVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f22724a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.f22724a;
        return this.f22725b.a(entry.getKey(), entry.getValue());
    }
}
