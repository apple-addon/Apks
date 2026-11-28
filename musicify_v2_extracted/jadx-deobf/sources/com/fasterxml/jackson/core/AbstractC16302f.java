package com.fasterxml.jackson.core;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import md.C20652a;
import p035Bd.C0357f;
import p715jd.C19501e;
import p736kd.C19917c;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16302f implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    public InterfaceC16309m f53887a;

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f53888a;

        static {
            int[] iArr = new int[C20652a.a.values().length];
            f53888a = iArr;
            try {
                iArr[C20652a.a.PARENT_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53888a[C20652a.a.PAYLOAD_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53888a[C20652a.a.METADATA_PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53888a[C20652a.a.WRAPPER_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f53888a[C20652a.a.WRAPPER_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.f$b */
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

        /* JADX INFO: renamed from: a */
        public static int m20140a() {
            int i10 = 0;
            for (b bVar : values()) {
                if (bVar._defaultState) {
                    i10 |= bVar._mask;
                }
            }
            return i10;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m20141e(int i10) {
            return (this._mask & i10) != 0;
        }

        /* JADX INFO: renamed from: g */
        public final int m20142g() {
            return this._mask;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20136b(int i10, int i11) {
        if (i11 > i10) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", 0, Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void mo20137A0(String str, String str2) throws IOException {
        mo635n(str);
        mo637o0(str2);
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo620C(short s10) throws IOException;

    /* JADX INFO: renamed from: G */
    public abstract void mo621G(char c10) throws IOException;

    /* JADX INFO: renamed from: L */
    public abstract void mo622L(String str) throws IOException;

    /* JADX INFO: renamed from: S */
    public abstract void mo623S(C19501e c19501e) throws IOException;

    /* JADX INFO: renamed from: a */
    public final void m20138a(String str) throws C16301e {
        throw new C16301e(this, str);
    }

    /* JADX INFO: renamed from: c */
    public abstract C19917c mo624c();

    /* JADX INFO: renamed from: c0 */
    public abstract void mo625c0(char[] cArr, int i10) throws IOException;

    /* JADX INFO: renamed from: d0 */
    public abstract void mo626d0(String str) throws IOException;

    /* JADX INFO: renamed from: e0 */
    public abstract void mo627e0() throws IOException;

    /* JADX INFO: renamed from: f0 */
    public abstract void mo628f0() throws IOException;

    /* JADX INFO: renamed from: h */
    public void mo20139h(Object obj) {
        C19917c c19917cMo624c = mo624c();
        if (c19917cMo624c != null) {
            c19917cMo624c.f64448g = obj;
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo629i(C16297a c16297a, C0357f c0357f, int i10) throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract void mo630j(C16297a c16297a, byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract void mo631k(boolean z10) throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract void mo632l() throws IOException;

    /* JADX INFO: renamed from: l0 */
    public abstract void mo633l0(Object obj) throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract void mo634m() throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract void mo635n(String str) throws IOException;

    /* JADX INFO: renamed from: o */
    public abstract void mo636o(C19501e c19501e) throws IOException;

    /* JADX INFO: renamed from: o0 */
    public abstract void mo637o0(String str) throws IOException;

    /* JADX INFO: renamed from: p */
    public abstract void mo638p() throws IOException;

    /* JADX INFO: renamed from: r */
    public abstract void mo639r(double d10) throws IOException;

    /* JADX INFO: renamed from: t */
    public abstract void mo640t(float f10) throws IOException;

    /* JADX INFO: renamed from: u */
    public abstract void mo641u(int i10) throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract void mo642v(long j10) throws IOException;

    /* JADX INFO: renamed from: v0 */
    public abstract void mo643v0(C19501e c19501e) throws IOException;

    /* JADX INFO: renamed from: w */
    public abstract void mo644w(String str) throws IOException;

    /* JADX INFO: renamed from: x */
    public abstract void mo645x(BigDecimal bigDecimal) throws IOException;

    /* JADX INFO: renamed from: z */
    public abstract void mo646z(BigInteger bigInteger) throws IOException;

    /* JADX INFO: renamed from: z0 */
    public abstract void mo647z0(char[] cArr, int i10, int i11) throws IOException;
}
