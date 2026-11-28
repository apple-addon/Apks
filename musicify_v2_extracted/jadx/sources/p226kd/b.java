package p226kd;

import J3.C1344j;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p185id.a;
import p205jd.e;
import p282nd.j;
import p303od.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends a {
    public static final int[] l = p205jd.a.f61095d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p174i2.a f62823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f62824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62825h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f62826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62827k;

    public b(p174i2.a aVar, int i10, p pVar) {
        this.f59779b = i10;
        this.f59781d = new c(0, null, f.b.STRICT_DUPLICATE_DETECTION.e(i10) ? new a(this) : null);
        this.f59780c = f.b.WRITE_NUMBERS_AS_STRINGS.e(i10);
        this.f62824g = l;
        this.f62826j = p282nd.e.f65873h;
        this.f62823f = aVar;
        if (f.b.ESCAPE_NON_ASCII.e(i10)) {
            this.f62825h = 127;
        }
        this.f62827k = !f.b.QUOTE_FIELD_NAMES.e(i10);
    }

    @Override // com.fasterxml.jackson.core.f
    public final void A0(String str, String str2) throws IOException {
        n(str);
        o0(str2);
    }

    public final void N0(String str) throws IOException {
        a(C1344j.e("Can not ", str, ", expecting field name (context: ", this.f59781d.b(), ")"));
        throw null;
    }

    public final void O0(int i10, String str) throws IOException {
        if (i10 == 0) {
            int i11 = this.f59781d.f52475a;
            if (i11 == 1) {
                this.f52471a.g(this);
                return;
            } else {
                if (i11 == 2) {
                    this.f52471a.c(this);
                    return;
                }
                return;
            }
        }
        if (i10 == 1) {
            this.f52471a.a(this);
            return;
        }
        if (i10 == 2) {
            this.f52471a.j(this);
            return;
        }
        if (i10 == 3) {
            this.f52471a.b(this);
        } else {
            if (i10 != 5) {
                int i12 = j.f65896a;
                throw new RuntimeException("Internal error: this code path should never get executed");
            }
            N0(str);
            throw null;
        }
    }

    public final f P0(f.b bVar) {
        int iG = bVar.g();
        this.f59779b &= ~iG;
        if ((iG & a.f59778e) != 0) {
            if (bVar == f.b.WRITE_NUMBERS_AS_STRINGS) {
                this.f59780c = false;
            } else if (bVar == f.b.ESCAPE_NON_ASCII) {
                this.f62825h = 0;
            } else if (bVar == f.b.STRICT_DUPLICATE_DETECTION) {
                c cVar = this.f59781d;
                cVar.f62829d = null;
                this.f59781d = cVar;
            }
        }
        if (bVar == f.b.QUOTE_FIELD_NAMES) {
            this.f62827k = true;
        }
        return this;
    }
}
