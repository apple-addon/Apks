package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2834g extends AbstractC2835h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30661a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2835h f30663c;

    public C2834g(AbstractC2835h abstractC2835h) {
        this.f30663c = abstractC2835h;
        this.f30662b = abstractC2835h.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f30661a < this.f30662b;
    }
}
