package p306Oc;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p183Ic.C2364i;

/* JADX INFO: renamed from: Oc.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4443B<Data> implements InterfaceC4461r<Uri, Data> {

    /* JADX INFO: renamed from: b */
    public static final Set<String> f15108b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a */
    public final InterfaceC4461r<C4453j, Data> f15109a;

    /* JADX INFO: renamed from: Oc.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC4462s<Uri, InputStream> {
        @Override // p306Oc.InterfaceC4462s
        /* JADX INFO: renamed from: c */
        public final InterfaceC4461r<Uri, InputStream> mo6762c(C4465v c4465v) {
            return new C4443B(c4465v.m6792b(C4453j.class, InputStream.class));
        }
    }

    public C4443B(InterfaceC4461r<C4453j, Data> interfaceC4461r) {
        this.f15109a = interfaceC4461r;
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: a */
    public final boolean mo6759a(Uri uri) {
        return f15108b.contains(uri.getScheme());
    }

    @Override // p306Oc.InterfaceC4461r
    /* JADX INFO: renamed from: b */
    public final InterfaceC4461r.a mo6760b(Uri uri, int i10, int i11, C2364i c2364i) {
        return this.f15109a.mo6760b(new C4453j(uri.toString()), i10, i11, c2364i);
    }
}
