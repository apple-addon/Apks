package p736kd;

import com.fasterxml.jackson.core.AbstractC16302f;
import id.AbstractC19141a;
import java.io.IOException;
import p195J3.C2505j;
import p684i2.C19084a;
import p715jd.C19497a;
import p715jd.C19501e;
import p780nd.C20801e;
import p780nd.C20806j;
import p798od.C21198p;

/* JADX INFO: renamed from: kd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19916b extends AbstractC19141a {

    /* JADX INFO: renamed from: l */
    public static final int[] f64438l = C19497a.f62684d;

    /* JADX INFO: renamed from: f */
    public final C19084a f64439f;

    /* JADX INFO: renamed from: g */
    public final int[] f64440g;

    /* JADX INFO: renamed from: h */
    public int f64441h;

    /* JADX INFO: renamed from: j */
    public C19501e f64442j;

    /* JADX INFO: renamed from: k */
    public boolean f64443k;

    public AbstractC19916b(C19084a c19084a, int i10, C21198p c21198p) {
        this.f61347b = i10;
        this.f61349d = new C19917c(0, null, AbstractC16302f.b.STRICT_DUPLICATE_DETECTION.m20141e(i10) ? new C19915a(this) : null);
        this.f61348c = AbstractC16302f.b.WRITE_NUMBERS_AS_STRINGS.m20141e(i10);
        this.f64440g = f64438l;
        this.f64442j = C20801e.f67529h;
        this.f64439f = c19084a;
        if (AbstractC16302f.b.ESCAPE_NON_ASCII.m20141e(i10)) {
            this.f64441h = 127;
        }
        this.f64443k = !AbstractC16302f.b.QUOTE_FIELD_NAMES.m20141e(i10);
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: A0 */
    public final void mo20137A0(String str, String str2) throws IOException {
        mo635n(str);
        mo637o0(str2);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m26356N0(String str) throws IOException {
        m20138a(C2505j.m3999e("Can not ", str, ", expecting field name (context: ", this.f61349d.m20145b(), ")"));
        throw null;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m26357O0(int i10, String str) throws IOException {
        if (i10 == 0) {
            int i11 = this.f61349d.f53891a;
            if (i11 == 1) {
                this.f53887a.mo20152g(this);
                return;
            } else {
                if (i11 == 2) {
                    this.f53887a.mo20148c(this);
                    return;
                }
                return;
            }
        }
        if (i10 == 1) {
            this.f53887a.mo20146a(this);
            return;
        }
        if (i10 == 2) {
            this.f53887a.mo20155j(this);
            return;
        }
        if (i10 == 3) {
            this.f53887a.mo20147b(this);
        } else {
            if (i10 != 5) {
                int i12 = C20806j.f67552a;
                throw new RuntimeException("Internal error: this code path should never get executed");
            }
            m26356N0(str);
            throw null;
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final AbstractC16302f m26358P0(AbstractC16302f.b bVar) {
        int iM20142g = bVar.m20142g();
        this.f61347b &= ~iM20142g;
        if ((iM20142g & AbstractC19141a.f61346e) != 0) {
            if (bVar == AbstractC16302f.b.WRITE_NUMBERS_AS_STRINGS) {
                this.f61348c = false;
            } else if (bVar == AbstractC16302f.b.ESCAPE_NON_ASCII) {
                this.f64441h = 0;
            } else if (bVar == AbstractC16302f.b.STRICT_DUPLICATE_DETECTION) {
                C19917c c19917c = this.f61349d;
                c19917c.f64445d = null;
                this.f61349d = c19917c;
            }
        }
        if (bVar == AbstractC16302f.b.QUOTE_FIELD_NAMES) {
            this.f64443k = true;
        }
        return this;
    }
}
