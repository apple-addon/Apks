package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9092h extends AbstractC9094i.a {

    /* JADX INFO: renamed from: a */
    public int f31746a = 0;

    /* JADX INFO: renamed from: b */
    public final int f31747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9094i f31748c;

    public C9092h(AbstractC9094i abstractC9094i) {
        this.f31748c = abstractC9094i;
        this.f31747b = abstractC9094i.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31746a < this.f31747b;
    }
}
