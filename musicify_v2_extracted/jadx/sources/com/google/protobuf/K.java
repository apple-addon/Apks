package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f55772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f55773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f55774c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends j<Boolean> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b extends j<Double> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<T extends c> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        boolean a(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f extends j<Float> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface g extends j<Integer> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<F> f55775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a<F, T> f55776b;

        /* JADX INFO: compiled from: MusicApp */
        public interface a<F, T> {
            T convert(F f10);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.f55775a = list;
            this.f55776b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public final T get(int i10) {
            return this.f55776b.convert(this.f55775a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            return this.f55775a.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface i extends j<Long> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface j<E> extends List<E>, RandomAccess {
        void i();

        boolean j();

        j<E> k(int i10);
    }

    static {
        Charset.forName(com.google.android.exoplayer2.C.ASCII_NAME);
        f55772a = Charset.forName(com.google.android.exoplayer2.C.UTF8_NAME);
        f55773b = Charset.forName(com.google.android.exoplayer2.C.ISO88591_NAME);
        byte[] bArr = new byte[0];
        f55774c = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC4892i.h(bArr, 0, 0, false);
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int c(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
