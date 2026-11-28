package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import p798od.AbstractC21205w;
import p818pd.InterfaceC21625a;

/* JADX INFO: renamed from: zd.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25802I extends AbstractC25830l<Date> {
    public C25802I() {
        this(null, null);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Date date = (Date) obj;
        if (m32225o(abstractC21205w)) {
            abstractC16302f.mo642v(date == null ? 0L : date.getTime());
        } else if (this.f89362d == null) {
            abstractC16302f.mo637o0(date.toString());
        } else {
            m32226p(date, abstractC16302f, abstractC21205w);
        }
    }

    @Override // p996zd.AbstractC25830l
    /* JADX INFO: renamed from: q */
    public final AbstractC25830l<Date> mo32206q(Boolean bool, DateFormat dateFormat) {
        return new C25802I(bool, dateFormat);
    }

    public C25802I(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }
}
