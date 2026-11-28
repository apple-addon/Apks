package Ic;

import J3.B;
import android.text.TextUtils;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7589e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f7590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b<T> f7591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f7593d;

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(byte[] bArr, T t9, MessageDigest messageDigest);
    }

    public h(String str, T t9, b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f7592c = str;
        this.f7590a = t9;
        this.f7591b = bVar;
    }

    public static h a(Object obj, String str) {
        return new h(str, obj, f7589e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f7592c.equals(((h) obj).f7592c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7592c.hashCode();
    }

    public final String toString() {
        return B.a(new StringBuilder("Option{key='"), this.f7592c, "'}");
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements b<Object> {
        @Override // Ic.h.b
        public final void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
