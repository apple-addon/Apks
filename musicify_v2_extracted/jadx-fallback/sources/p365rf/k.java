package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends androidx.appcompat.view.menu.f {
    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final android.view.SubMenu addSubMenu(int r1, int r2, int r3, java.lang.CharSequence r4) {
            r0 = this;
            androidx.appcompat.view.menu.h r1 = r0.a(r1, r2, r3, r4)
            rf.n r2 = new rf.n
            android.content.Context r3 = r0.f29429a
            r2.<init>(r3, r0, r1)
            r1.f29470o = r2
            java.lang.CharSequence r0 = r1.f29461e
            r2.setHeaderTitle(r0)
            return r2
    }
}
