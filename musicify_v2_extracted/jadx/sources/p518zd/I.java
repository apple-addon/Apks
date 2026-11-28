package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import p303od.w;
import p323pd.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class I extends AbstractC7071l<Date> {
    public I() {
        this(null, null);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Date date = (Date) obj;
        if (o(wVar)) {
            fVar.v(date == null ? 0L : date.getTime());
        } else if (this.f87414d == null) {
            fVar.o0(date.toString());
        } else {
            p(date, fVar, wVar);
        }
    }

    @Override // p518zd.AbstractC7071l
    public final AbstractC7071l<Date> q(Boolean bool, DateFormat dateFormat) {
        return new I(bool, dateFormat);
    }

    public I(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }
}
