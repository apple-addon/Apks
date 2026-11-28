package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4833x1 implements java.util.Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Iterator f54177a;

    public C4833x1(java.util.Iterator r1) {
            r0 = this;
            r0.<init>()
            r0.f54177a = r1
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r0 = this;
            java.util.Iterator r0 = r0.f54177a
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
            r1 = this;
            java.util.Iterator r1 = r1.f54177a
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getValue()
            boolean r0 = r0 instanceof com.google.android.gms.internal.play_billing.C4837y1
            if (r0 == 0) goto L16
            com.google.android.gms.internal.play_billing.w1 r0 = new com.google.android.gms.internal.play_billing.w1
            r0.<init>(r1)
            return r0
        L16:
            return r1
    }

    @Override // java.util.Iterator
    public final void remove() {
            r0 = this;
            java.util.Iterator r0 = r0.f54177a
            r0.remove()
            return
    }
}
