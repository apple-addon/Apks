package p518zd;

import Ad.n;
import Bd.r;
import F9.j;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import p164hd.InterfaceC5015i;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.u;
import p303od.v;
import p303od.w;
import p342qd.a;
import p478xd.h;

/* JADX INFO: renamed from: zd.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7071l<T> extends T<T> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f87413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DateFormat f87414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference<DateFormat> f87415e;

    public AbstractC7071l(Class<T> cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this.f87413c = bool;
        this.f87414d = dateFormat;
        this.f87415e = dateFormat == null ? null : new AtomicReference<>();
    }

    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        Class<T> cls = this.f87388a;
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, cls);
        if (dVarK != null) {
            InterfaceC5015i.c cVar2 = dVarK.f59204b;
            TimeZone timeZone = null;
            if (cVar2.a()) {
                return q(Boolean.TRUE, null);
            }
            String str = dVarK.f59206d;
            Locale locale = dVarK.f59205c;
            u uVar = wVar.f67407a;
            String str2 = dVarK.f59203a;
            if (str2 != null && str2.length() > 0) {
                if (locale == null) {
                    locale = uVar.f74283b.f74273e;
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, locale);
                if (dVarK.c()) {
                    TimeZone timeZone2 = dVarK.f59209g;
                    if (timeZone2 != null) {
                        timeZone = timeZone2;
                    } else if (str != null) {
                        timeZone = TimeZone.getTimeZone(str);
                        dVarK.f59209g = timeZone;
                    }
                } else {
                    uVar.f74283b.getClass();
                    timeZone = a.f74268g;
                }
                simpleDateFormat.setTimeZone(timeZone);
                return q(Boolean.FALSE, simpleDateFormat);
            }
            boolean z10 = locale != null;
            boolean zC = dVarK.c();
            boolean z11 = cVar2 == InterfaceC5015i.c.STRING;
            if (z10 || zC || z11) {
                DateFormat dateFormat = uVar.f74283b.f74272d;
                if (!(dateFormat instanceof r)) {
                    if (!(dateFormat instanceof SimpleDateFormat)) {
                        String strC = j.c("Configured `DateFormat` (", dateFormat.getClass().getName(), ") not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`");
                        if (cls != null) {
                            wVar.o().b(null, cls, n.f464d);
                        }
                        wVar.u(strC);
                        throw null;
                    }
                    SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) dateFormat;
                    SimpleDateFormat simpleDateFormat3 = z10 ? new SimpleDateFormat(simpleDateFormat2.toPattern(), locale) : (SimpleDateFormat) simpleDateFormat2.clone();
                    TimeZone timeZone3 = dVarK.f59209g;
                    if (timeZone3 != null) {
                        timeZone = timeZone3;
                    } else if (str != null) {
                        timeZone = TimeZone.getTimeZone(str);
                        dVarK.f59209g = timeZone;
                    }
                    if (timeZone != null && !timeZone.equals(simpleDateFormat3.getTimeZone())) {
                        simpleDateFormat3.setTimeZone(timeZone);
                    }
                    return q(Boolean.FALSE, simpleDateFormat3);
                }
                r rVar = (r) dateFormat;
                if (locale != null && !locale.equals(rVar.f1279b)) {
                    rVar = new r(rVar.f1278a, locale, rVar.f1280c);
                }
                if (dVarK.c()) {
                    TimeZone timeZone4 = dVarK.f59209g;
                    if (timeZone4 != null) {
                        timeZone = timeZone4;
                    } else if (str != null) {
                        timeZone = TimeZone.getTimeZone(str);
                        dVarK.f59209g = timeZone;
                    }
                    rVar.getClass();
                    if (timeZone == null) {
                        timeZone = r.f1274j;
                    }
                    TimeZone timeZone5 = rVar.f1278a;
                    if (timeZone != timeZone5 && !timeZone.equals(timeZone5)) {
                        rVar = new r(timeZone, rVar.f1279b, rVar.f1280c);
                    }
                }
                return q(Boolean.FALSE, rVar);
            }
        }
        return this;
    }

    @Override // p303od.l
    public final boolean d(Object obj, w wVar) {
        return false;
    }

    public final boolean o(w wVar) {
        Boolean bool = this.f87413c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.f87414d != null) {
            return false;
        }
        if (wVar == null) {
            throw new IllegalArgumentException("Null SerializerProvider passed for ".concat(this.f87388a.getName()));
        }
        return wVar.f67407a.j(v.WRITE_DATES_AS_TIMESTAMPS);
    }

    public final void p(Date date, f fVar, w wVar) throws IOException {
        DateFormat dateFormat = this.f87414d;
        if (dateFormat == null) {
            wVar.getClass();
            if (wVar.f67407a.j(v.WRITE_DATES_AS_TIMESTAMPS)) {
                fVar.v(date.getTime());
                return;
            } else {
                fVar.o0(wVar.g().format(date));
                return;
            }
        }
        AtomicReference<DateFormat> atomicReference = this.f87415e;
        DateFormat andSet = atomicReference.getAndSet(null);
        if (andSet == null) {
            andSet = (DateFormat) dateFormat.clone();
        }
        fVar.o0(andSet.format(date));
        while (!atomicReference.compareAndSet(null, andSet) && atomicReference.get() == null) {
        }
    }

    public abstract AbstractC7071l<T> q(Boolean bool, DateFormat dateFormat);
}
