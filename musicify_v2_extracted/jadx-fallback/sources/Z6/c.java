package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends com.apple.android.music.model.BaseResponse implements Z6.f {
    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Z6.f
    public void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public com.apple.android.music.model.CollectionItemView clone() {
            r0 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L7
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0     // Catch: java.lang.CloneNotSupportedException -> L7
            return r0
        L7:
            r0 = 0
            return r0
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m11clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    @Override // Z6.f
    public java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getItemCount() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public int getItemPosition(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // Z6.f
    public boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void release() {
            r0 = this;
            return
    }

    @Override // Z6.f
    public void removeItemAt(int r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
