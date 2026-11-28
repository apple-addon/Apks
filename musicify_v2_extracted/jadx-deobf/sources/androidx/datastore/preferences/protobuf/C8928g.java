package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8928g extends AbstractC8930h.a {

    /* JADX INFO: renamed from: a */
    public int f31116a = 0;

    /* JADX INFO: renamed from: b */
    public final int f31117b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC8930h f31118c;

    public C8928g(AbstractC8930h abstractC8930h) {
        this.f31118c = abstractC8930h;
        this.f31117b = abstractC8930h.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31116a < this.f31117b;
    }
}
