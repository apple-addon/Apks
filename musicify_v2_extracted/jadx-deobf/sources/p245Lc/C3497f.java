package p245Lc;

/* JADX INFO: renamed from: Lc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3497f implements InterfaceC3492a<int[]> {
    @Override // p245Lc.InterfaceC3492a
    /* JADX INFO: renamed from: a */
    public final int mo5412a() {
        return 4;
    }

    @Override // p245Lc.InterfaceC3492a
    /* JADX INFO: renamed from: b */
    public final int mo5413b(int[] iArr) {
        return iArr.length;
    }

    @Override // p245Lc.InterfaceC3492a
    public final String getTag() {
        return "IntegerArrayPool";
    }

    @Override // p245Lc.InterfaceC3492a
    public final int[] newArray(int i10) {
        return new int[i10];
    }
}
