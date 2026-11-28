package org.bytedeco.javacpp.indexer;

import java.nio.CharBuffer;
import org.bytedeco.javacpp.CharPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class CharIndexer extends Indexer {
    public static final int VALUE_BYTES = 2;

    public CharIndexer(Index index) {
        super(index);
    }

    public static CharIndexer create(char[] cArr) {
        return new CharArrayIndexer(cArr);
    }

    public abstract char get(long j10);

    public abstract char get(long j10, long j11);

    public abstract char get(long j10, long j11, long j12);

    public abstract char get(long... jArr);

    public abstract CharIndexer get(long j10, long j11, char[] cArr, int i10, int i11);

    public CharIndexer get(long j10, char[] cArr) {
        return get(j10, cArr, 0, cArr.length);
    }

    public abstract CharIndexer get(long j10, char[] cArr, int i10, int i11);

    public abstract CharIndexer get(long[] jArr, char[] cArr, int i10, int i11);

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public double getDouble(long... jArr) {
        return get(jArr);
    }

    public abstract CharIndexer put(long j10, char c10);

    public abstract CharIndexer put(long j10, long j11, char c10);

    public abstract CharIndexer put(long j10, long j11, long j12, char c10);

    public abstract CharIndexer put(long j10, long j11, char[] cArr, int i10, int i11);

    public CharIndexer put(long j10, char... cArr) {
        return put(j10, cArr, 0, cArr.length);
    }

    public abstract CharIndexer put(long j10, char[] cArr, int i10, int i11);

    public abstract CharIndexer put(long[] jArr, char c10);

    public abstract CharIndexer put(long[] jArr, char[] cArr, int i10, int i11);

    public CharIndexer(long[] jArr, long[] jArr2) {
        super(jArr, jArr2);
    }

    public static CharIndexer create(CharBuffer charBuffer) {
        return new CharBufferIndexer(charBuffer);
    }

    public CharIndexer get(long j10, long j11, char[] cArr) {
        return get(j10, j11, cArr, 0, cArr.length);
    }

    public CharIndexer put(long j10, long j11, char... cArr) {
        return put(j10, j11, cArr, 0, cArr.length);
    }

    @Override // org.bytedeco.javacpp.indexer.Indexer
    public CharIndexer putDouble(long[] jArr, double d10) {
        return put(jArr, (char) d10);
    }

    public static CharIndexer create(CharPointer charPointer) {
        return new CharRawIndexer(charPointer);
    }

    public CharIndexer get(long[] jArr, char[] cArr) {
        return get(jArr, cArr, 0, cArr.length);
    }

    public CharIndexer put(long[] jArr, char... cArr) {
        return put(jArr, cArr, 0, cArr.length);
    }

    public static CharIndexer create(char[] cArr, Index index) {
        return new CharArrayIndexer(cArr, index);
    }

    public static CharIndexer create(CharBuffer charBuffer, Index index) {
        return new CharBufferIndexer(charBuffer, index);
    }

    public static CharIndexer create(CharPointer charPointer, Index index) {
        return new CharRawIndexer(charPointer, index);
    }

    public static CharIndexer create(char[] cArr, long... jArr) {
        return new CharArrayIndexer(cArr, jArr);
    }

    public static CharIndexer create(CharBuffer charBuffer, long... jArr) {
        return new CharBufferIndexer(charBuffer, jArr);
    }

    public static CharIndexer create(CharPointer charPointer, long... jArr) {
        return new CharRawIndexer(charPointer, jArr);
    }

    public static CharIndexer create(char[] cArr, long[] jArr, long[] jArr2) {
        return new CharArrayIndexer(cArr, jArr, jArr2);
    }

    public static CharIndexer create(CharBuffer charBuffer, long[] jArr, long[] jArr2) {
        return new CharBufferIndexer(charBuffer, jArr, jArr2);
    }

    public static CharIndexer create(CharPointer charPointer, long[] jArr, long[] jArr2) {
        return new CharRawIndexer(charPointer, jArr, jArr2);
    }

    public static CharIndexer create(CharPointer charPointer, long[] jArr, long[] jArr2, boolean z10) {
        return create(charPointer, Index.create(jArr, jArr2), z10);
    }

    public static CharIndexer create(final CharPointer charPointer, Index index, boolean z10) {
        if (z10) {
            return Raw.getInstance() != null ? new CharRawIndexer(charPointer, index) : new CharBufferIndexer(charPointer.asBuffer(), index);
        }
        final long jPosition = charPointer.position();
        char[] cArr = new char[(int) Math.min(charPointer.limit() - jPosition, 2147483647L)];
        charPointer.get(cArr);
        return new CharArrayIndexer(cArr, index) { // from class: org.bytedeco.javacpp.indexer.CharIndexer.1
            @Override // org.bytedeco.javacpp.indexer.CharArrayIndexer, org.bytedeco.javacpp.indexer.Indexer
            public void release() {
                charPointer.position(jPosition).put(this.array);
                super.release();
            }
        };
    }
}
