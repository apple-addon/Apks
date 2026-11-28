package p434Uf;

import java.util.Map;

/* JADX INFO: renamed from: Uf.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6780U extends AbstractC6802i<Object, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map.Entry f23016a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6784Y.b f23017b;

    public C6780U(Map.Entry entry, C6784Y.b bVar) {
        this.f23016a = entry;
        this.f23017b = bVar;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f23016a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.f23016a;
        return this.f23017b.mo9161a(entry.getKey(), entry.getValue());
    }
}
