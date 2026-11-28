package androidx.paging;

import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends T.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f32760a = new ArrayList();

    @Override // androidx.paging.T.b
    public final void a(int i10, int i11) {
        ArrayList arrayList = this.f32760a;
        arrayList.add(0);
        arrayList.add(Integer.valueOf(i10));
        arrayList.add(Integer.valueOf(i11));
    }

    @Override // androidx.paging.T.b
    public final void b(int i10, int i11) {
        ArrayList arrayList = this.f32760a;
        arrayList.add(1);
        arrayList.add(Integer.valueOf(i10));
        arrayList.add(Integer.valueOf(i11));
    }

    @Override // androidx.paging.T.b
    public final void c(int i10, int i11) {
        ArrayList arrayList = this.f32760a;
        arrayList.add(2);
        arrayList.add(Integer.valueOf(i10));
        arrayList.add(Integer.valueOf(i11));
    }
}
