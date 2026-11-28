package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;
import p798od.AbstractC21205w;
import p818pd.InterfaceC21625a;

/* JADX INFO: renamed from: zd.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25826h extends AbstractC25830l<Calendar> {

    /* JADX INFO: renamed from: f */
    public static final C25826h f89359f = new C25826h(null, null);

    public C25826h(Boolean bool, DateFormat dateFormat) {
        super(Calendar.class, bool, dateFormat);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (m32225o(abstractC21205w)) {
            abstractC16302f.mo642v(calendar == null ? 0L : calendar.getTimeInMillis());
        } else {
            m32226p(calendar.getTime(), abstractC16302f, abstractC21205w);
        }
    }

    @Override // p996zd.AbstractC25830l
    /* JADX INFO: renamed from: q */
    public final AbstractC25830l<Calendar> mo32206q(Boolean bool, DateFormat dateFormat) {
        return new C25826h(bool, dateFormat);
    }
}
