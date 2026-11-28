package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements java.lang.Iterable<p422ud.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.LinkedHashMap f76782a;

    @Override // java.lang.Iterable
    public final java.util.Iterator<p422ud.h> iterator() {
            r0 = this;
            java.util.LinkedHashMap r0 = r0.f76782a
            if (r0 != 0) goto L9
            java.util.Iterator r0 = java.util.Collections.emptyIterator()
            return r0
        L9:
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }
}
