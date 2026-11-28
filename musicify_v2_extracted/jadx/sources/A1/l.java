package A1;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements CharacterIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f140c = 0;

    public l(int i10, CharSequence charSequence) {
        this.f138a = charSequence;
        this.f139b = i10;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i10 = this.f140c;
        if (i10 == this.f139b) {
            return (char) 65535;
        }
        return this.f138a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f140c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f139b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f140c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i10 = this.f139b;
        if (i10 == 0) {
            this.f140c = i10;
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f140c = i11;
        return this.f138a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i10 = this.f140c + 1;
        this.f140c = i10;
        int i11 = this.f139b;
        if (i10 < i11) {
            return this.f138a.charAt(i10);
        }
        this.f140c = i11;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i10 = this.f140c;
        if (i10 <= 0) {
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f140c = i11;
        return this.f138a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i10) {
        if (i10 > this.f139b || i10 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f140c = i10;
        return current();
    }
}
