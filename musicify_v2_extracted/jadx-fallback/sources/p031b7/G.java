package p031b7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G<T, R> implements Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p031b7.G<T, R> f35138a = null;

    static {
            b7.G r0 = new b7.G
            r0.<init>()
            p031b7.G.f35138a = r0
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L1c
            int r0 = r1.getItemCount()
            if (r0 != 0) goto Lb
            goto L1c
        Lb:
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r0)
            r1.release()
            boolean r0 = r0.isFolder()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1c:
            if (r1 == 0) goto L21
            r1.release()
        L21:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }
}
