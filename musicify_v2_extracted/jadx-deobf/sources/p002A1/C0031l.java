package p002A1;

import java.text.CharacterIterator;

/* JADX INFO: renamed from: A1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0031l implements CharacterIterator {

    /* JADX INFO: renamed from: a */
    public final CharSequence f99a;

    /* JADX INFO: renamed from: b */
    public final int f100b;

    /* JADX INFO: renamed from: c */
    public int f101c = 0;

    public C0031l(int i10, CharSequence charSequence) {
        this.f99a = charSequence;
        this.f100b = i10;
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
        int i10 = this.f101c;
        if (i10 == this.f100b) {
            return (char) 65535;
        }
        return this.f99a.charAt(i10);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f101c = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f100b;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f101c;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i10 = this.f100b;
        if (i10 == 0) {
            this.f101c = i10;
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f101c = i11;
        return this.f99a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i10 = this.f101c + 1;
        this.f101c = i10;
        int i11 = this.f100b;
        if (i10 < i11) {
            return this.f99a.charAt(i10);
        }
        this.f101c = i11;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i10 = this.f101c;
        if (i10 <= 0) {
            return (char) 65535;
        }
        int i11 = i10 - 1;
        this.f101c = i11;
        return this.f99a.charAt(i11);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i10) {
        if (i10 > this.f100b || i10 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f101c = i10;
        return current();
    }
}
