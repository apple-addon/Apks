package Ak;

import com.apple.android.music.playback.BR;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import wk.InterfaceC6717g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Pattern f574m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.u f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jk.u.a f578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.A.a f579e = new jk.A.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.t.a f580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jk.w f581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jk.x.a f583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final jk.q.a f584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public jk.C f585k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends jk.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.C f586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final jk.w f587b;

        public a(jk.C c10, jk.w wVar) {
            this.f586a = c10;
            this.f587b = wVar;
        }

        @Override // jk.C
        public final long a() throws IOException {
            return this.f586a.a();
        }

        @Override // jk.C
        public final jk.w b() {
            return this.f587b;
        }

        @Override // jk.C
        public final void c(InterfaceC6717g interfaceC6717g) throws IOException {
            this.f586a.c(interfaceC6717g);
        }
    }

    public C(String str, jk.u uVar, String str2, jk.t tVar, jk.w wVar, boolean z10, boolean z11, boolean z12) {
        this.f575a = str;
        this.f576b = uVar;
        this.f577c = str2;
        this.f581g = wVar;
        this.f582h = z10;
        if (tVar != null) {
            this.f580f = tVar.f();
        } else {
            this.f580f = new jk.t.a();
        }
        if (z11) {
            this.f584j = new jk.q.a();
            return;
        }
        if (z12) {
            jk.x.a aVar = new jk.x.a();
            this.f583i = aVar;
            jk.w type = jk.x.f61477f;
            kotlin.jvm.internal.l.g(type, "type");
            if (type.f61473b.equals("multipart")) {
                aVar.f61486b = type;
            } else {
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
        }
    }

    public final void a(String name, String value, boolean z10) {
        jk.q.a aVar = this.f584j;
        if (z10) {
            aVar.getClass();
            kotlin.jvm.internal.l.g(name, "name");
            aVar.f61440a.add(jk.u.b.a(0, 0, 83, name, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            aVar.f61441b.add(jk.u.b.a(0, 0, 83, value, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            return;
        }
        aVar.getClass();
        kotlin.jvm.internal.l.g(name, "name");
        kotlin.jvm.internal.l.g(value, "value");
        aVar.f61440a.add(jk.u.b.a(0, 0, 91, name, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        aVar.f61441b.add(jk.u.b.a(0, 0, 91, value, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    public final void b(String str, String str2, boolean z10) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = jk.w.f61470e;
                this.f581g = jk.w.a.a(str2);
                return;
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(A.b.e("Malformed content type: ", str2), e10);
            }
        }
        jk.t.a aVar = this.f580f;
        if (z10) {
            aVar.d(str, str2);
        } else {
            aVar.a(str, str2);
        }
    }

    public final void c(jk.t tVar, jk.C body) {
        jk.x.a aVar = this.f583i;
        aVar.getClass();
        kotlin.jvm.internal.l.g(body, "body");
        if (tVar.d("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (tVar.d("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        aVar.f61487c.add(new jk.x.b(tVar, body));
    }

    public final void d(String encodedName, String str, boolean z10) {
        String str2 = this.f577c;
        if (str2 != null) {
            jk.u uVar = this.f576b;
            jk.u.a aVarG = uVar.g(str2);
            this.f578d = aVarG;
            if (aVarG == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + uVar + ", Relative: " + this.f577c);
            }
            this.f577c = null;
        }
        if (!z10) {
            this.f578d.a(encodedName, str);
            return;
        }
        jk.u.a aVar = this.f578d;
        aVar.getClass();
        kotlin.jvm.internal.l.g(encodedName, "encodedName");
        if (aVar.f61468g == null) {
            aVar.f61468g = new ArrayList();
        }
        ArrayList arrayList = aVar.f61468g;
        kotlin.jvm.internal.l.d(arrayList);
        arrayList.add(jk.u.b.a(0, 0, BR.isDarkArtwork, encodedName, " \"'<>#&="));
        ArrayList arrayList2 = aVar.f61468g;
        kotlin.jvm.internal.l.d(arrayList2);
        arrayList2.add(str != null ? jk.u.b.a(0, 0, BR.isDarkArtwork, str, " \"'<>#&=") : null);
    }
}
