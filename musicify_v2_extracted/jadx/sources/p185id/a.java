package p185id;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.math.BigDecimal;
import p226kd.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f59778e = (f.b.WRITE_NUMBERS_AS_STRINGS.g() | f.b.ESCAPE_NON_ASCII.g()) | f.b.STRICT_DUPLICATE_DETECTION.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f59779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f59781d;

    public final String D0(BigDecimal bigDecimal) throws IOException {
        if (!f.b.WRITE_BIGDECIMAL_AS_PLAIN.e(this.f59779b)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale >= -9999 && iScale <= 9999) {
            return bigDecimal.toPlainString();
        }
        a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        throw null;
    }

    public abstract void L0(String str) throws IOException;

    public final boolean M0(f.b bVar) {
        return (this.f59779b & bVar.g()) != 0;
    }

    @Override // com.fasterxml.jackson.core.f
    public final c c() {
        return this.f59781d;
    }

    @Override // com.fasterxml.jackson.core.f
    public final void d0(String str) throws IOException {
        L0("write raw value");
        L(str);
    }

    @Override // com.fasterxml.jackson.core.f
    public final void h(Object obj) {
        this.f59781d.f62832g = obj;
    }
}
