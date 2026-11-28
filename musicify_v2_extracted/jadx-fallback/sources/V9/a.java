package V9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends Z6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList f23522a;

    @Override // Z6.c, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f23522a
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
    }

    @Override // Z6.c, Z6.f
    public final int getItemCount() {
            r0 = this;
            java.util.ArrayList r0 = r0.f23522a
            int r0 = r0.size()
            return r0
    }
}
