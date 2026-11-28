package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2885h extends AbstractC2886i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31282a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2886i f31284c;

    public C2885h(AbstractC2886i abstractC2886i) {
        this.f31284c = abstractC2886i;
        this.f31283b = abstractC2886i.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31282a < this.f31283b;
    }
}
