package id;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.math.BigDecimal;
import p736kd.C19917c;

/* JADX INFO: renamed from: id.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19141a extends AbstractC16302f {

    /* JADX INFO: renamed from: e */
    public static final int f61346e = (AbstractC16302f.b.WRITE_NUMBERS_AS_STRINGS.m20142g() | AbstractC16302f.b.ESCAPE_NON_ASCII.m20142g()) | AbstractC16302f.b.STRICT_DUPLICATE_DETECTION.m20142g();

    /* JADX INFO: renamed from: b */
    public int f61347b;

    /* JADX INFO: renamed from: c */
    public boolean f61348c;

    /* JADX INFO: renamed from: d */
    public C19917c f61349d;

    /* JADX INFO: renamed from: D0 */
    public final String m25378D0(BigDecimal bigDecimal) throws IOException {
        if (!AbstractC16302f.b.WRITE_BIGDECIMAL_AS_PLAIN.m20141e(this.f61347b)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale >= -9999 && iScale <= 9999) {
            return bigDecimal.toPlainString();
        }
        m20138a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        throw null;
    }

    /* JADX INFO: renamed from: L0 */
    public abstract void mo25379L0(String str) throws IOException;

    /* JADX INFO: renamed from: M0 */
    public final boolean m25380M0(AbstractC16302f.b bVar) {
        return (this.f61347b & bVar.m20142g()) != 0;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: c */
    public final C19917c mo624c() {
        return this.f61349d;
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: d0 */
    public final void mo626d0(String str) throws IOException {
        mo25379L0("write raw value");
        mo622L(str);
    }

    @Override // com.fasterxml.jackson.core.AbstractC16302f
    /* JADX INFO: renamed from: h */
    public final void mo20139h(Object obj) {
        this.f61349d.f64448g = obj;
    }
}
