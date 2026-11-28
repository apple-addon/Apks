package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;
import p303od.w;
import p323pd.a;

/* JADX INFO: renamed from: zd.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@a
public final class C7067h extends AbstractC7071l<Calendar> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C7067h f87411f = new C7067h(null, null);

    public C7067h(Boolean bool, DateFormat dateFormat) {
        super(Calendar.class, bool, dateFormat);
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (o(wVar)) {
            fVar.v(calendar == null ? 0L : calendar.getTimeInMillis());
        } else {
            p(calendar.getTime(), fVar, wVar);
        }
    }

    @Override // p518zd.AbstractC7071l
    public final AbstractC7071l<Calendar> q(Boolean bool, DateFormat dateFormat) {
        return new C7067h(bool, dateFormat);
    }
}
