package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import p303od.w;
import p323pd.a;

/* JADX INFO: renamed from: zd.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class C7070k extends AbstractC7071l<Date> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C7070k f87412f = new C7070k(null, null);

    public C7070k(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Date date = (Date) obj;
        if (o(wVar)) {
            fVar.v(date == null ? 0L : date.getTime());
        } else {
            p(date, fVar, wVar);
        }
    }

    @Override // p518zd.AbstractC7071l
    public final AbstractC7071l<Date> q(Boolean bool, DateFormat dateFormat) {
        return new C7070k(bool, dateFormat);
    }
}
