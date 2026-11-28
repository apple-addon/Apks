package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import p013Ad.C0128n;
import p035Bd.C0369r;
import p118F9.C1364j;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.C21203u;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p832qd.C22796a;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25830l<T> extends AbstractC25812T<T> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public final Boolean f89361c;

    /* JADX INFO: renamed from: d */
    public final DateFormat f89362d;

    /* JADX INFO: renamed from: e */
    public final AtomicReference<DateFormat> f89363e;

    public AbstractC25830l(Class<T> cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this.f89361c = bool;
        this.f89362d = dateFormat;
        this.f89363e = dateFormat == null ? null : new AtomicReference<>();
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        Class<T> cls = this.f89335a;
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, cls);
        if (dVarM32210k != null) {
            InterfaceC18939i.c cVar = dVarM32210k.f60764b;
            TimeZone timeZone = null;
            if (cVar.m25139a()) {
                return mo32206q(Boolean.TRUE, null);
            }
            String str = dVarM32210k.f60766d;
            Locale locale = dVarM32210k.f60765c;
            C21203u c21203u = abstractC21205w.f69085a;
            String str2 = dVarM32210k.f60763a;
            if (str2 != null && str2.length() > 0) {
                if (locale == null) {
                    locale = c21203u.f75995b.f75985e;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, locale);
                if (dVarM32210k.m25142c()) {
                    TimeZone timeZone2 = dVarM32210k.f60769g;
                    if (timeZone2 != null) {
                        timeZone = timeZone2;
                    } else if (str != null) {
                        timeZone = TimeZone.getTimeZone(str);
                        dVarM32210k.f60769g = timeZone;
                    }
                } else {
                    c21203u.f75995b.getClass();
                    timeZone = C22796a.f75980g;
                }
                simpleDateFormat.setTimeZone(timeZone);
                return mo32206q(Boolean.FALSE, simpleDateFormat);
            }
            boolean z10 = locale != null;
            boolean zM25142c = dVarM32210k.m25142c();
            boolean z11 = cVar == InterfaceC18939i.c.STRING;
            if (z10 || zM25142c || z11) {
                DateFormat dateFormat = c21203u.f75995b.f75984d;
                if (!(dateFormat instanceof C0369r)) {
                    if (!(dateFormat instanceof SimpleDateFormat)) {
                        String strM2297c = C1364j.m2297c("Configured `DateFormat` (", dateFormat.getClass().getName(), ") not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`");
                        if (cls != null) {
                            abstractC21205w.m27975o().m302b(null, cls, C0128n.f434d);
                        }
                        abstractC21205w.m27981u(strM2297c);
                        throw null;
                    }
                    SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) dateFormat;
                    SimpleDateFormat simpleDateFormat3 = z10 ? new SimpleDateFormat(simpleDateFormat2.toPattern(), locale) : (SimpleDateFormat) simpleDateFormat2.clone();
                    TimeZone timeZone3 = dVarM32210k.f60769g;
                    if (timeZone3 != null) {
                        timeZone = timeZone3;
                    } else if (str != null) {
                        timeZone = TimeZone.getTimeZone(str);
                        dVarM32210k.f60769g = timeZone;
                    }
                    if (timeZone != null && !timeZone.equals(simpleDateFormat3.getTimeZone())) {
                        simpleDateFormat3.setTimeZone(timeZone);
                    }
                    return mo32206q(Boolean.FALSE, simpleDateFormat3);
                }
                C0369r c0369r = (C0369r) dateFormat;
                if (locale != null && !locale.equals(c0369r.f1262b)) {
                    c0369r = new C0369r(c0369r.f1261a, locale, c0369r.f1263c);
                }
                if (dVarM32210k.m25142c()) {
                    TimeZone timeZone4 = dVarM32210k.f60769g;
                    if (timeZone4 != null) {
                        timeZone = timeZone4;
                    } else if (str != null) {
                        timeZone = TimeZone.getTimeZone(str);
                        dVarM32210k.f60769g = timeZone;
                    }
                    c0369r.getClass();
                    if (timeZone == null) {
                        timeZone = C0369r.f1256j;
                    }
                    TimeZone timeZone5 = c0369r.f1261a;
                    if (timeZone != timeZone5 && !timeZone.equals(timeZone5)) {
                        c0369r = new C0369r(timeZone, c0369r.f1262b, c0369r.f1263c);
                    }
                }
                return mo32206q(Boolean.FALSE, c0369r);
            }
        }
        return this;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m32225o(AbstractC21205w abstractC21205w) {
        Boolean bool = this.f89361c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f89362d != null) {
            return false;
        }
        if (abstractC21205w == null) {
            throw new IllegalArgumentException("Null SerializerProvider passed for ".concat(this.f89335a.getName()));
        }
        return abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_DATES_AS_TIMESTAMPS);
    }

    /* JADX INFO: renamed from: p */
    public final void m32226p(Date date, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        DateFormat dateFormat = this.f89362d;
        if (dateFormat == null) {
            abstractC21205w.getClass();
            if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_DATES_AS_TIMESTAMPS)) {
                abstractC16302f.mo642v(date.getTime());
                return;
            } else {
                abstractC16302f.mo637o0(abstractC21205w.m27967g().format(date));
                return;
            }
        }
        AtomicReference<DateFormat> atomicReference = this.f89363e;
        DateFormat andSet = atomicReference.getAndSet(null);
        if (andSet == null) {
            andSet = (DateFormat) dateFormat.clone();
        }
        abstractC16302f.mo637o0(andSet.format(date));
        while (!atomicReference.compareAndSet(null, andSet) && atomicReference.get() == null) {
        }
    }

    /* JADX INFO: renamed from: q */
    public abstract AbstractC25830l<T> mo32206q(Boolean bool, DateFormat dateFormat);
}
