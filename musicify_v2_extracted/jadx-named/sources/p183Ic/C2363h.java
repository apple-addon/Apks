package p183Ic;

import android.text.TextUtils;
import java.security.MessageDigest;
import p195J3.C2446B;

/* JADX INFO: renamed from: Ic.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2363h<T> {

    /* JADX INFO: renamed from: e */
    public static final a f7669e = new a();

    /* JADX INFO: renamed from: a */
    public final T f7670a;

    /* JADX INFO: renamed from: b */
    public final b<T> f7671b;

    /* JADX INFO: renamed from: c */
    public final String f7672c;

    /* JADX INFO: renamed from: d */
    public volatile byte[] f7673d;

    /* JADX INFO: renamed from: Ic.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo3732a(byte[] bArr, T t9, MessageDigest messageDigest);
    }

    public C2363h(String str, T t9, b<T> bVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f7672c = str;
        this.f7670a = t9;
        this.f7671b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public static C2363h m3731a(Object obj, String str) {
        return new C2363h(str, obj, f7669e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2363h) {
            return this.f7672c.equals(((C2363h) obj).f7672c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7672c.hashCode();
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("Option{key='"), this.f7672c, "'}");
    }

    /* JADX INFO: renamed from: Ic.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements b<Object> {
        @Override // p183Ic.C2363h.b
        /* JADX INFO: renamed from: a */
        public final void mo3732a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
