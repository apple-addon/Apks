package p518zd;

import Bd.g;
import Bd.i;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;
import p303od.v;
import p303od.w;
import p498yd.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f87383a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends U<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f87384c;

        public a(int i10, Class<?> cls) {
            super(0, cls);
            this.f87384c = i10;
        }

        @Override // p303od.l
        public final void f(Object obj, f fVar, w wVar) throws IOException {
            String strValueOf;
            switch (this.f87384c) {
                case 1:
                    Date date = (Date) obj;
                    wVar.getClass();
                    if (!wVar.f67407a.j(v.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
                        fVar.n(wVar.g().format(date));
                    } else {
                        fVar.n(String.valueOf(date.getTime()));
                    }
                    break;
                case 2:
                    long timeInMillis = ((Calendar) obj).getTimeInMillis();
                    wVar.getClass();
                    if (!wVar.f67407a.j(v.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
                        fVar.n(wVar.g().format(new Date(timeInMillis)));
                    } else {
                        fVar.n(String.valueOf(timeInMillis));
                    }
                    break;
                case 3:
                    fVar.n(((Class) obj).getName());
                    break;
                case 4:
                    if (wVar.f67407a.j(v.WRITE_ENUMS_USING_TO_STRING)) {
                        strValueOf = obj.toString();
                    } else {
                        Enum r11 = (Enum) obj;
                        strValueOf = wVar.f67407a.j(v.WRITE_ENUMS_USING_INDEX) ? String.valueOf(r11.ordinal()) : r11.name();
                    }
                    fVar.n(strValueOf);
                    break;
                case 5:
                case 6:
                    long jLongValue = ((Number) obj).longValue();
                    fVar.getClass();
                    fVar.n(Long.toString(jLongValue));
                    break;
                case 7:
                    com.fasterxml.jackson.core.a aVar = wVar.f67407a.f74283b.f74274f;
                    byte[] bArr = (byte[]) obj;
                    aVar.getClass();
                    int length = bArr.length;
                    StringBuilder sb2 = new StringBuilder((length >> 2) + length + (length >> 3));
                    int i10 = aVar.f52458g >> 2;
                    int i11 = length - 3;
                    int i12 = 0;
                    while (true) {
                        int i13 = i10;
                        do {
                            char[] cArr = aVar.f52453b;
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
                                    if (aVar.f52456e) {
                                        char c10 = aVar.f52457f;
                                        sb2.append(i14 == 2 ? cArr[(i16 >> 6) & 63] : c10);
                                        sb2.append(c10);
                                    } else if (i14 == 2) {
                                        sb2.append(cArr[(i16 >> 6) & 63]);
                                    }
                                }
                                fVar.n(sb2.toString());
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
                    fVar.n(obj.toString());
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends U<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient l f87385c;

        public b() {
            super(0, String.class);
            this.f87385c = l.b.f85235a;
        }

        @Override // p303od.l
        public final void f(Object obj, f fVar, w wVar) throws IOException {
            Class<?> cls = obj.getClass();
            l lVar = this.f87385c;
            p303od.l<Object> lVarC = lVar.c(cls);
            if (lVarC == null) {
                if (cls == Object.class) {
                    lVarC = new a(8, cls);
                    this.f87385c = lVar.b(cls, lVarC);
                } else {
                    lVarC = wVar.i(wVar.f67407a.b(cls), null);
                    l lVarB = lVar.b(cls, lVarC);
                    if (lVar != lVarB) {
                        this.f87385c = lVarB;
                    }
                }
            }
            lVarC.f(obj, fVar, wVar);
        }

        public Object readResolve() {
            this.f87385c = l.b.f85235a;
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends U<Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i f87386c;

        public c(Class<?> cls, i iVar) {
            super(0, cls);
            this.f87386c = iVar;
        }

        @Override // p303od.l
        public final void f(Object obj, f fVar, w wVar) throws IOException {
            if (wVar.f67407a.j(v.WRITE_ENUMS_USING_TO_STRING)) {
                fVar.n(obj.toString());
                return;
            }
            Enum r10 = (Enum) obj;
            if (wVar.f67407a.j(v.WRITE_ENUMS_USING_INDEX)) {
                fVar.n(String.valueOf(r10.ordinal()));
            } else {
                fVar.o(this.f87386c.f1255b[r10.ordinal()]);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends U<Object> {
        @Override // p303od.l
        public final void f(Object obj, f fVar, w wVar) throws IOException {
            fVar.n((String) obj);
        }
    }

    static {
        new Q(Object.class);
        f87383a = new d(0, String.class);
    }

    public static U a(Class cls, boolean z10) {
        if (cls == null || cls == Object.class) {
            return new b();
        }
        if (cls == String.class) {
            return f87383a;
        }
        if (cls.isPrimitive()) {
            Annotation[] annotationArr = g.f1245a;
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
