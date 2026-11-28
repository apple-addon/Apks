package com.google.protobuf;

import com.google.android.exoplayer2.C16311C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17949K {

    /* JADX INFO: renamed from: a */
    public static final Charset f57250a;

    /* JADX INFO: renamed from: b */
    public static final Charset f57251b;

    /* JADX INFO: renamed from: c */
    public static final byte[] f57252c;

    /* JADX INFO: renamed from: com.google.protobuf.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends j<Boolean> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b extends j<Double> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d<T extends c> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo23279a(int i10);
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends j<Float> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g extends j<Integer> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a */
        public final List<F> f57253a;

        /* JADX INFO: renamed from: b */
        public final a<F, T> f57254b;

        /* JADX INFO: renamed from: com.google.protobuf.K$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public interface a<F, T> {
            T convert(F f10);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.f57253a = list;
            this.f57254b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int i10) {
            return this.f57254b.convert(this.f57253a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f57253a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$i */
    /* JADX INFO: compiled from: MusicApp */
    public interface i extends j<Long> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.K$j */
    /* JADX INFO: compiled from: MusicApp */
    public interface j<E> extends List<E>, RandomAccess {
        /* JADX INFO: renamed from: i */
        void mo23280i();

        /* JADX INFO: renamed from: j */
        boolean mo23281j();

        /* JADX INFO: renamed from: k */
        j<E> mo23218k(int i10);
    }

    static {
        Charset.forName(C16311C.ASCII_NAME);
        f57250a = Charset.forName(C16311C.UTF8_NAME);
        f57251b = Charset.forName(C16311C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f57252c = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC17991i.m23453h(bArr, 0, 0, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m23276a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m23277b(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: c */
    public static int m23278c(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
