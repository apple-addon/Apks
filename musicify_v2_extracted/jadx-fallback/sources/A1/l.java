package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements java.text.CharacterIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.CharSequence f138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f140c;

    public l(int r1, java.lang.CharSequence r2) {
            r0 = this;
            r0.<init>()
            r0.f138a = r2
            r0.f139b = r1
            r1 = 0
            r0.f140c = r1
            return
    }

    @Override // java.text.CharacterIterator
    public final java.lang.Object clone() {
            r0 = this;
            java.lang.Object r0 = super.clone()     // Catch: java.lang.CloneNotSupportedException -> L5
            return r0
        L5:
            java.lang.InternalError r0 = new java.lang.InternalError
            r0.<init>()
            throw r0
    }

    @Override // java.text.CharacterIterator
    public final char current() {
            r2 = this;
            int r0 = r2.f140c
            int r1 = r2.f139b
            if (r0 != r1) goto La
            r2 = 65535(0xffff, float:9.1834E-41)
            return r2
        La:
            java.lang.CharSequence r2 = r2.f138a
            char r2 = r2.charAt(r0)
            return r2
    }

    @Override // java.text.CharacterIterator
    public final char first() {
            r1 = this;
            r0 = 0
            r1.f140c = r0
            char r1 = r1.current()
            return r1
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
            r0 = this;
            int r0 = r0.f139b
            return r0
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f140c
            return r0
    }

    @Override // java.text.CharacterIterator
    public final char last() {
            r1 = this;
            int r0 = r1.f139b
            if (r0 != 0) goto La
            r1.f140c = r0
            r1 = 65535(0xffff, float:9.1834E-41)
            return r1
        La:
            int r0 = r0 + (-1)
            r1.f140c = r0
            java.lang.CharSequence r1 = r1.f138a
            char r1 = r1.charAt(r0)
            return r1
    }

    @Override // java.text.CharacterIterator
    public final char next() {
            r2 = this;
            int r0 = r2.f140c
            int r0 = r0 + 1
            r2.f140c = r0
            int r1 = r2.f139b
            if (r0 < r1) goto L10
            r2.f140c = r1
            r2 = 65535(0xffff, float:9.1834E-41)
            return r2
        L10:
            java.lang.CharSequence r2 = r2.f138a
            char r2 = r2.charAt(r0)
            return r2
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
            r1 = this;
            int r0 = r1.f140c
            if (r0 > 0) goto L8
            r1 = 65535(0xffff, float:9.1834E-41)
            return r1
        L8:
            int r0 = r0 + (-1)
            r1.f140c = r0
            java.lang.CharSequence r1 = r1.f138a
            char r1 = r1.charAt(r0)
            return r1
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int r2) {
            r1 = this;
            int r0 = r1.f139b
            if (r2 > r0) goto Ld
            if (r2 < 0) goto Ld
            r1.f140c = r2
            char r1 = r1.current()
            return r1
        Ld:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid position"
            r1.<init>(r2)
            throw r1
    }
}
