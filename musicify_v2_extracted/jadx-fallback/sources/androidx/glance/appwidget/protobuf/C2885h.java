package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2885h extends androidx.glance.appwidget.protobuf.AbstractC2886i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.appwidget.protobuf.AbstractC2886i f31284c;

    public C2885h(androidx.glance.appwidget.protobuf.AbstractC2886i r2) {
            r1 = this;
            r1.<init>()
            r1.f31284c = r2
            r0 = 0
            r1.f31282a = r0
            int r2 = r2.size()
            r1.f31283b = r2
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f31282a
            int r1 = r1.f31283b
            if (r0 >= r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }
}
