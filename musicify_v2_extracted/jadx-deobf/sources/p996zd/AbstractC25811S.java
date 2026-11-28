package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.C16297a;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;
import p035Bd.C0358g;
import p035Bd.C0360i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p976yd.AbstractC25386l;

/* JADX INFO: renamed from: zd.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25811S {

    /* JADX INFO: renamed from: a */
    public static final d f89330a;

    /* JADX INFO: renamed from: zd.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC25813U<Object> {

        /* JADX INFO: renamed from: c */
        public final int f89331c;

        public a(int i10, Class<?> cls) {
            super(0, cls);
            this.f89331c = i10;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            String strValueOf;
            switch (this.f89331c) {
                case 1:
                    Date date = (Date) obj;
                    abstractC21205w.getClass();
                    if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
                        abstractC16302f.mo635n(abstractC21205w.m27967g().format(date));
                    } else {
                        abstractC16302f.mo635n(String.valueOf(date.getTime()));
                    }
                    break;
                case 2:
                    long timeInMillis = ((Calendar) obj).getTimeInMillis();
                    abstractC21205w.getClass();
                    if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
                        abstractC16302f.mo635n(abstractC21205w.m27967g().format(new Date(timeInMillis)));
                    } else {
                        abstractC16302f.mo635n(String.valueOf(timeInMillis));
                    }
                    break;
                case 3:
                    abstractC16302f.mo635n(((Class) obj).getName());
                    break;
                case 4:
                    if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_ENUMS_USING_TO_STRING)) {
                        strValueOf = obj.toString();
                    } else {
                        Enum r11 = (Enum) obj;
                        strValueOf = abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_ENUMS_USING_INDEX) ? String.valueOf(r11.ordinal()) : r11.name();
                    }
                    abstractC16302f.mo635n(strValueOf);
                    break;
                case 5:
                case 6:
                    long jLongValue = ((Number) obj).longValue();
                    abstractC16302f.getClass();
                    abstractC16302f.mo635n(Long.toString(jLongValue));
                    break;
                case 7:
                    C16297a c16297a = abstractC21205w.f69085a.f75995b.f75986f;
                    byte[] bArr = (byte[]) obj;
                    c16297a.getClass();
                    int length = bArr.length;
                    StringBuilder sb2 = new StringBuilder((length >> 2) + length + (length >> 3));
                    int i10 = c16297a.f53874g >> 2;
                    int i11 = length - 3;
                    int i12 = 0;
                    while (true) {
                        int i13 = i10;
                        do {
                            char[] cArr = c16297a.f53869b;
                            if (i12 > i11) {
                                int i14 = length - i12;
                                if (i14 > 0) {
                                    int i15 = i12 + 1;
                                    int i16 = bArr[i12] << 16;
                                    if (i14 == 2) {
                                        i16 |= (bArr[i15] & 255) << 8;
                                    }
                                    sb2.append(cArr[(i16 >> 18) & 63]);
                                    sb2.append(cArr[(i16 >> 12) & 63]);
                                    if (c16297a.f53872e) {
                                        char c10 = c16297a.f53873f;
                                        sb2.append(i14 == 2 ? cArr[(i16 >> 6) & 63] : c10);
                                        sb2.append(c10);
                                    } else if (i14 == 2) {
                                        sb2.append(cArr[(i16 >> 6) & 63]);
                                    }
                                }
                                abstractC16302f.mo635n(sb2.toString());
                            } else {
                                int i17 = i12 + 2;
                                int i18 = ((bArr[i12 + 1] & 255) | (bArr[i12] << 8)) << 8;
                                i12 += 3;
                                int i19 = i18 | (bArr[i17] & 255);
                                sb2.append(cArr[(i19 >> 18) & 63]);
                                sb2.append(cArr[(i19 >> 12) & 63]);
                                sb2.append(cArr[(i19 >> 6) & 63]);
                                sb2.append(cArr[i19 & 63]);
                                i13--;
                            }
                            break;
                        } while (i13 > 0);
                        sb2.append("\\n");
                    }
                    break;
                default:
                    abstractC16302f.mo635n(obj.toString());
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: zd.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC25813U<Object> {

        /* JADX INFO: renamed from: c */
        public transient AbstractC25386l f89332c;

        public b() {
            super(0, String.class);
            this.f89332c = AbstractC25386l.b.f87129a;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            Class<?> cls = obj.getClass();
            AbstractC25386l abstractC25386l = this.f89332c;
            AbstractC21194l<Object> abstractC21194lMo31403c = abstractC25386l.mo31403c(cls);
            if (abstractC21194lMo31403c == null) {
                if (cls == Object.class) {
                    abstractC21194lMo31403c = new a(8, cls);
                    this.f89332c = abstractC25386l.mo31402b(cls, abstractC21194lMo31403c);
                } else {
                    abstractC21194lMo31403c = abstractC21205w.m27969i(abstractC21205w.f69085a.m29120b(cls), null);
                    AbstractC25386l abstractC25386lMo31402b = abstractC25386l.mo31402b(cls, abstractC21194lMo31403c);
                    if (abstractC25386l != abstractC25386lMo31402b) {
                        this.f89332c = abstractC25386lMo31402b;
                    }
                }
            }
            abstractC21194lMo31403c.mo27947f(obj, abstractC16302f, abstractC21205w);
        }

        public Object readResolve() {
            this.f89332c = AbstractC25386l.b.f87129a;
            return this;
        }
    }

    /* JADX INFO: renamed from: zd.S$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC25813U<Object> {

        /* JADX INFO: renamed from: c */
        public final C0360i f89333c;

        public c(Class<?> cls, C0360i c0360i) {
            super(0, cls);
            this.f89333c = c0360i;
        }

        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_ENUMS_USING_TO_STRING)) {
                abstractC16302f.mo635n(obj.toString());
                return;
            }
            Enum r10 = (Enum) obj;
            if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_ENUMS_USING_INDEX)) {
                abstractC16302f.mo635n(String.valueOf(r10.ordinal()));
            } else {
                abstractC16302f.mo636o(this.f89333c.f1237b[r10.ordinal()]);
            }
        }
    }

    /* JADX INFO: renamed from: zd.S$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC25813U<Object> {
        @Override // p798od.AbstractC21194l
        /* JADX INFO: renamed from: f */
        public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
            abstractC16302f.mo635n((String) obj);
        }
    }

    static {
        new C25810Q(Object.class);
        f89330a = new d(0, String.class);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC25813U m32208a(Class cls, boolean z10) {
        if (cls == null || cls == Object.class) {
            return new b();
        }
        if (cls == String.class) {
            return f89330a;
        }
        if (cls.isPrimitive()) {
            Annotation[] annotationArr = C0358g.f1227a;
            if (cls == Integer.TYPE) {
                cls = Integer.class;
            } else if (cls == Long.TYPE) {
                cls = Long.class;
            } else if (cls == Boolean.TYPE) {
                cls = Boolean.class;
            } else if (cls == Double.TYPE) {
                cls = Double.class;
            } else if (cls == Float.TYPE) {
                cls = Float.class;
            } else if (cls == Byte.TYPE) {
                cls = Byte.class;
            } else if (cls == Short.TYPE) {
                cls = Short.class;
            } else {
                if (cls != Character.TYPE) {
                    throw new IllegalArgumentException("Class " + cls.getName() + " is not a primitive type");
                }
                cls = Character.class;
            }
        }
        if (cls == Integer.class) {
            return new a(5, cls);
        }
        if (cls == Long.class) {
            return new a(6, cls);
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls)) {
            return new a(8, cls);
        }
        if (cls == Class.class) {
            return new a(3, cls);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return new a(1, cls);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return new a(2, cls);
        }
        if (cls == UUID.class) {
            return new a(8, cls);
        }
        if (cls == byte[].class) {
            return new a(7, cls);
        }
        if (z10) {
            return new a(8, cls);
        }
        return null;
    }
}
