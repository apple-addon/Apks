package L3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends java.util.LinkedHashMap<android.net.Uri, byte[]> {
    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(java.util.Map.Entry<android.net.Uri, byte[]> r1) {
            r0 = this;
            int r0 = r0.size()
            r1 = 4
            if (r0 <= r1) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }
}
