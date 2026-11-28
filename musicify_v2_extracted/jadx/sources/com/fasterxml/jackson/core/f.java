package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f52471a;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f52472a;

        static {
            int[] iArr = new int[p264md.a.EnumC0774a.values().length];
            f52472a = iArr;
            try {
                iArr[p264md.a.EnumC0774a.PARENT_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52472a[p264md.a.EnumC0774a.PAYLOAD_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52472a[p264md.a.EnumC0774a.METADATA_PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52472a[p264md.a.EnumC0774a.WRAPPER_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f52472a[p264md.a.EnumC0774a.WRAPPER_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        ESCAPE_NON_ASCII(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false);

        private final boolean _defaultState;
        private final int _mask = 1 << ordinal();

        b(boolean z10) {
            this._defaultState = z10;
        }

        public static int a() {
            int i10 = 0;
            for (b bVar : values()) {
                if (bVar._defaultState) {
                    i10 |= bVar._mask;
                }
            }
            return i10;
        }

        public final boolean e(int i10) {
            return (this._mask & i10) != 0;
        }

        public final int g() {
            return this._mask;
        }
    }

    public static void b(int i10, int i11) {
        if (i11 > i10) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", 0, Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public void A0(String str, String str2) throws IOException {
        n(str);
        o0(str2);
    }

    public abstract void C(short s10) throws IOException;

    public abstract void G(char c10) throws IOException;

    public abstract void L(String str) throws IOException;

    public abstract void S(p205jd.e eVar) throws IOException;

    public final void a(String str) throws e {
        throw new e(this, str);
    }

    public abstract p226kd.c c();

    public abstract void c0(char[] cArr, int i10) throws IOException;

    public abstract void d0(String str) throws IOException;

    public abstract void e0() throws IOException;

    public abstract void f0() throws IOException;

    public void h(Object obj) {
        p226kd.c cVarC = c();
        if (cVarC != null) {
            cVarC.f62832g = obj;
        }
    }

    public abstract int i(com.fasterxml.jackson.core.a aVar, Bd.f fVar, int i10) throws IOException;

    public abstract void j(com.fasterxml.jackson.core.a aVar, byte[] bArr, int i10, int i11) throws IOException;

    public abstract void k(boolean z10) throws IOException;

    public abstract void l() throws IOException;

    public abstract void l0(Object obj) throws IOException;

    public abstract void m() throws IOException;

    public abstract void n(String str) throws IOException;

    public abstract void o(p205jd.e eVar) throws IOException;

    public abstract void o0(String str) throws IOException;

    public abstract void p() throws IOException;

    public abstract void r(double d10) throws IOException;

    public abstract void t(float f10) throws IOException;

    public abstract void u(int i10) throws IOException;

    public abstract void v(long j10) throws IOException;

    public abstract void v0(p205jd.e eVar) throws IOException;

    public abstract void w(String str) throws IOException;

    public abstract void x(BigDecimal bigDecimal) throws IOException;

    public abstract void z(BigInteger bigInteger) throws IOException;

    public abstract void z0(char[] cArr, int i10, int i11) throws IOException;
}
