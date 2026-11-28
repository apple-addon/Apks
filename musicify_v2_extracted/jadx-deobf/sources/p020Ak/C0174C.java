package p020Ak;

import com.apple.android.music.playback.C13449BR;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p721jk.AbstractC19574C;
import p721jk.C19572A;
import p721jk.C19596q;
import p721jk.C19599t;
import p721jk.C19600u;
import p721jk.C19602w;
import p721jk.C19603x;
import p939wk.InterfaceC24743g;

/* JADX INFO: renamed from: Ak.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0174C {

    /* JADX INFO: renamed from: l */
    public static final char[] f548l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: m */
    public static final Pattern f549m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* JADX INFO: renamed from: a */
    public final String f550a;

    /* JADX INFO: renamed from: b */
    public final C19600u f551b;

    /* JADX INFO: renamed from: c */
    public String f552c;

    /* JADX INFO: renamed from: d */
    public C19600u.a f553d;

    /* JADX INFO: renamed from: e */
    public final C19572A.a f554e = new C19572A.a();

    /* JADX INFO: renamed from: f */
    public final C19599t.a f555f;

    /* JADX INFO: renamed from: g */
    public C19602w f556g;

    /* JADX INFO: renamed from: h */
    public final boolean f557h;

    /* JADX INFO: renamed from: i */
    public final C19603x.a f558i;

    /* JADX INFO: renamed from: j */
    public final C19596q.a f559j;

    /* JADX INFO: renamed from: k */
    public AbstractC19574C f560k;

    /* JADX INFO: renamed from: Ak.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC19574C {

        /* JADX INFO: renamed from: a */
        public final AbstractC19574C f561a;

        /* JADX INFO: renamed from: b */
        public final C19602w f562b;

        public a(AbstractC19574C abstractC19574C, C19602w c19602w) {
            this.f561a = abstractC19574C;
            this.f562b = c19602w;
        }

        @Override // p721jk.AbstractC19574C
        /* JADX INFO: renamed from: a */
        public final long mo345a() throws IOException {
            return this.f561a.mo345a();
        }

        @Override // p721jk.AbstractC19574C
        /* JADX INFO: renamed from: b */
        public final C19602w mo346b() {
            return this.f562b;
        }

        @Override // p721jk.AbstractC19574C
        /* JADX INFO: renamed from: c */
        public final void mo347c(InterfaceC24743g interfaceC24743g) throws IOException {
            this.f561a.mo347c(interfaceC24743g);
        }
    }

    public C0174C(String str, C19600u c19600u, String str2, C19599t c19599t, C19602w c19602w, boolean z10, boolean z11, boolean z12) {
        this.f550a = str;
        this.f551b = c19600u;
        this.f552c = str2;
        this.f556g = c19602w;
        this.f557h = z10;
        if (c19599t != null) {
            this.f555f = c19599t.m26024f();
        } else {
            this.f555f = new C19599t.a();
        }
        if (z11) {
            this.f559j = new C19596q.a();
            return;
        }
        if (z12) {
            C19603x.a aVar = new C19603x.a();
            this.f558i = aVar;
            C19602w type = C19603x.f63072f;
            C19981l.m26525g(type, "type");
            if (type.f63068b.equals("multipart")) {
                aVar.f63081b = type;
            } else {
                throw new IllegalArgumentException(("multipart != " + type).toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m341a(String name, String value, boolean z10) {
        C19596q.a aVar = this.f559j;
        if (z10) {
            aVar.getClass();
            C19981l.m26525g(name, "name");
            aVar.f63035a.add(C19600u.b.m26051a(0, 0, 83, name, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            aVar.f63036b.add(C19600u.b.m26051a(0, 0, 83, value, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            return;
        }
        aVar.getClass();
        C19981l.m26525g(name, "name");
        C19981l.m26525g(value, "value");
        aVar.f63035a.add(C19600u.b.m26051a(0, 0, 91, name, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
        aVar.f63036b.add(C19600u.b.m26051a(0, 0, 91, value, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
    }

    /* JADX INFO: renamed from: b */
    public final void m342b(String str, String str2, boolean z10) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                Pattern pattern = C19602w.f63065e;
                this.f556g = C19602w.a.m26062a(str2);
                return;
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException(C0001b.m5e("Malformed content type: ", str2), e10);
            }
        }
        C19599t.a aVar = this.f555f;
        if (z10) {
            aVar.m26031d(str, str2);
        } else {
            aVar.m26028a(str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m343c(C19599t c19599t, AbstractC19574C body) {
        C19603x.a aVar = this.f558i;
        aVar.getClass();
        C19981l.m26525g(body, "body");
        if (c19599t.m26022d("Content-Type") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        }
        if (c19599t.m26022d("Content-Length") != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
        aVar.f63082c.add(new C19603x.b(c19599t, body));
    }

    /* JADX INFO: renamed from: d */
    public final void m344d(String encodedName, String str, boolean z10) {
        String str2 = this.f552c;
        if (str2 != null) {
            C19600u c19600u = this.f551b;
            C19600u.a aVarM26044g = c19600u.m26044g(str2);
            this.f553d = aVarM26044g;
            if (aVarM26044g == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + c19600u + ", Relative: " + this.f552c);
            }
            this.f552c = null;
        }
        if (!z10) {
            this.f553d.m26047a(encodedName, str);
            return;
        }
        C19600u.a aVar = this.f553d;
        aVar.getClass();
        C19981l.m26525g(encodedName, "encodedName");
        if (aVar.f63063g == null) {
            aVar.f63063g = new ArrayList();
        }
        ArrayList arrayList = aVar.f63063g;
        C19981l.m26522d(arrayList);
        arrayList.add(C19600u.b.m26051a(0, 0, C13449BR.isDarkArtwork, encodedName, " \"'<>#&="));
        ArrayList arrayList2 = aVar.f63063g;
        C19981l.m26522d(arrayList2);
        arrayList2.add(str != null ? C19600u.b.m26051a(0, 0, C13449BR.isDarkArtwork, str, " \"'<>#&=") : null);
    }
}
