package Oc;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B<Data> implements r<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f14919b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<j, Data> f14920a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements s<Uri, InputStream> {
        @Override // Oc.s
        public final r<Uri, InputStream> c(v vVar) {
            return new B(vVar.b(j.class, InputStream.class));
        }
    }

    public B(r<j, Data> rVar) {
        this.f14920a = rVar;
    }

    @Override // Oc.r
    public final boolean a(Uri uri) {
        return f14919b.contains(uri.getScheme());
    }

    @Override // Oc.r
    public final r.a b(Uri uri, int i10, int i11, Ic.i iVar) {
        return this.f14920a.b(new j(uri.toString()), i10, i11, iVar);
    }
}
