package p520Z2;

import ai.C8541r;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p194J2.C2443a;
import p480X2.InterfaceC7615r;
import p705j3.C19291r;
import p705j3.C19292s;
import p726k3.C19670f;
import p726k3.C19672h;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: Z2.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8116f0 {

    /* JADX INFO: renamed from: a */
    public final int f28145a = R.layout.glance_error_layout;

    /* JADX INFO: renamed from: b */
    public final C19672h f28146b = C19672h.f63467a;

    public AbstractC8116f0(int i10) {
    }

    /* JADX INFO: renamed from: g */
    public static Object m10638g(AbstractC8116f0 abstractC8116f0, Context context, int i10, AbstractC18775c abstractC18775c) {
        abstractC8116f0.getClass();
        if (C8141n1.f28225a.get()) {
            Trace.beginAsyncSection("GlanceAppWidget::update", 0);
        }
        Object objM10640b = abstractC8116f0.m10640b(context, new C8124i(i10), null, new C8113e0(4, null), abstractC18775c);
        return objM10640b == EnumC18475a.COROUTINE_SUSPENDED ? objM10640b : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8 A[DONT_INVERT, PHI: r7 r8
      0x00d8: PHI (r7v11 android.content.Context) = (r7v6 android.content.Context), (r7v12 android.content.Context) binds: [B:37:0x00bf, B:42:0x00d7] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r8v12 Z2.i) = (r8v8 Z2.i), (r8v13 Z2.i) binds: [B:37:0x00bf, B:42:0x00d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x0108  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a A[DONT_INVERT, PHI: r7 r9
      0x010a: PHI (r7v17 android.content.Context) = (r7v4 android.content.Context), (r7v18 android.content.Context) binds: [B:50:0x00f2, B:55:0x0109] A[DONT_GENERATE, DONT_INLINE]
      0x010a: PHI (r9v16 Z2.i) = (r9v6 Z2.i), (r9v17 Z2.i) binds: [B:50:0x00f2, B:55:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0126  */
    /* JADX WARN: Code duplicated, block: B:67:0x013a  */
    /* JADX WARN: Code duplicated, block: B:69:0x013c A[DONT_INVERT, PHI: r7 r9
      0x013c: PHI (r7v14 android.content.Context) = (r7v5 android.content.Context), (r7v15 android.content.Context) binds: [B:63:0x0124, B:68:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x013c: PHI (r9v13 Z2.i) = (r9v7 Z2.i), (r9v14 Z2.i) binds: [B:63:0x0124, B:68:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10639a(Context context, int i10, AbstractC18775c abstractC18775c) {
        C8098Z c8098z;
        C8124i c8124i;
        int i11;
        C8124i c8124i2;
        C19670f c19670f;
        String strM10677a;
        C8124i c8124i3;
        C19670f c19670f2;
        String strM10677a2;
        C8124i c8124i4;
        C19670f c19670f3;
        String strM10677a3;
        C8124i c8124i5;
        File fileM3841d;
        if (abstractC18775c instanceof C8098Z) {
            c8098z = (C8098Z) abstractC18775c;
            int i12 = c8098z.f28106f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c8098z.f28106f = i12 - Integer.MIN_VALUE;
            } else {
                c8098z = new C8098Z(this, abstractC18775c);
            }
        } else {
            c8098z = new C8098Z(this, abstractC18775c);
        }
        Object obj = c8098z.f28104d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c8098z.f28106f;
        C19672h c19672h = this.f28146b;
        switch (i13) {
            case 0:
                C8541r.m11034b(obj);
                c8124i = new C8124i(i10);
                C19291r c19291r = C19292s.f61681a;
                C8101a0 c8101a0 = new C8101a0(c8124i, null);
                c8098z.f28101a = context;
                c8098z.f28102b = c8124i;
                c8098z.f28103c = i10;
                c8098z.f28106f = 1;
                c19291r.getClass();
                if (C19291r.m25637b(c19291r, c8101a0, c8098z) != enumC18475a) {
                    try {
                        c8098z.f28101a = context;
                        c8098z.f28102b = c8124i;
                        c8098z.f28103c = i10;
                        c8098z.f28106f = 2;
                        if (Unit.f64582a != enumC18475a) {
                            C8124i c8124i6 = c8124i;
                            i11 = i10;
                            c8124i2 = c8124i6;
                            if (c19672h != null) {
                                c19670f3 = C19670f.f63464a;
                                strM10677a3 = C8159u.m10677a(i11);
                                c8098z.f28101a = context;
                                c8098z.f28102b = c8124i2;
                                c8098z.f28106f = 3;
                                if (c19670f3.m26249b(context, c19672h, strM10677a3, c8098z) != enumC18475a) {
                                    c8124i5 = c8124i2;
                                    c8124i2 = c8124i5;
                                    if (c8124i2 != null && C8159u.m10678b(c8124i2)) {
                                        try {
                                            C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                                        } catch (Exception unused) {
                                            Objects.toString(c8124i2);
                                        }
                                    }
                                }
                                break;
                            } else {
                                if (c8124i2 != null) {
                                    C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                                }
                                break;
                            }
                            return Unit.f64582a;
                        }
                    } catch (CancellationException unused2) {
                        if (c19672h != null) {
                            c19670f2 = C19670f.f63464a;
                            strM10677a2 = C8159u.m10677a(i10);
                            c8098z.f28101a = context;
                            c8098z.f28102b = c8124i;
                            c8098z.f28106f = 4;
                            if (c19670f2.m26249b(context, c19672h, strM10677a2, c8098z) != enumC18475a) {
                                c8124i4 = c8124i;
                                c8124i = c8124i4;
                                if (c8124i != null) {
                                    fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                                    try {
                                        fileM3841d.delete();
                                    } catch (Exception unused3) {
                                        Objects.toString(c8124i);
                                    }
                                }
                            }
                            break;
                        } else {
                            if (c8124i != null) {
                                fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                                fileM3841d.delete();
                            }
                            break;
                        }
                        return Unit.f64582a;
                    } catch (Throwable unused4) {
                        if (c19672h != null) {
                            c19670f = C19670f.f63464a;
                            strM10677a = C8159u.m10677a(i10);
                            c8098z.f28101a = context;
                            c8098z.f28102b = c8124i;
                            c8098z.f28106f = 5;
                            if (c19670f.m26249b(context, c19672h, strM10677a, c8098z) != enumC18475a) {
                                c8124i3 = c8124i;
                                c8124i = c8124i3;
                                if (c8124i != null) {
                                    fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                                    fileM3841d.delete();
                                }
                            }
                            break;
                        } else {
                            if (c8124i != null) {
                                fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                                fileM3841d.delete();
                            }
                            break;
                        }
                        return Unit.f64582a;
                    }
                }
                return enumC18475a;
            case 1:
                i10 = c8098z.f28103c;
                C8124i c8124i7 = c8098z.f28102b;
                Context context2 = c8098z.f28101a;
                C8541r.m11034b(obj);
                c8124i = c8124i7;
                context = context2;
                c8098z.f28101a = context;
                c8098z.f28102b = c8124i;
                c8098z.f28103c = i10;
                c8098z.f28106f = 2;
                if (Unit.f64582a != enumC18475a) {
                    C8124i c8124i8 = c8124i;
                    i11 = i10;
                    c8124i2 = c8124i8;
                    if (c19672h != null) {
                        c19670f3 = C19670f.f63464a;
                        strM10677a3 = C8159u.m10677a(i11);
                        c8098z.f28101a = context;
                        c8098z.f28102b = c8124i2;
                        c8098z.f28106f = 3;
                        if (c19670f3.m26249b(context, c19672h, strM10677a3, c8098z) != enumC18475a) {
                            c8124i5 = c8124i2;
                            c8124i2 = c8124i5;
                            if (c8124i2 != null) {
                                C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                            }
                        }
                        break;
                    } else {
                        if (c8124i2 != null) {
                            C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                        }
                        break;
                    }
                    return Unit.f64582a;
                }
                return enumC18475a;
            case 2:
                int i14 = c8098z.f28103c;
                c8124i2 = c8098z.f28102b;
                Context context3 = c8098z.f28101a;
                try {
                    C8541r.m11034b(obj);
                    i11 = i14;
                    context = context3;
                    if (c19672h != null) {
                        c19670f3 = C19670f.f63464a;
                        strM10677a3 = C8159u.m10677a(i11);
                        c8098z.f28101a = context;
                        c8098z.f28102b = c8124i2;
                        c8098z.f28106f = 3;
                        if (c19670f3.m26249b(context, c19672h, strM10677a3, c8098z) != enumC18475a) {
                            c8124i5 = c8124i2;
                            c8124i2 = c8124i5;
                            if (c8124i2 != null) {
                                C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                            }
                            break;
                        }
                        return enumC18475a;
                    }
                    if (c8124i2 != null) {
                        C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                    }
                    break;
                } catch (CancellationException unused5) {
                    c8124i = c8124i2;
                    i10 = i14;
                    context = context3;
                    if (c19672h != null) {
                        c19670f2 = C19670f.f63464a;
                        strM10677a2 = C8159u.m10677a(i10);
                        c8098z.f28101a = context;
                        c8098z.f28102b = c8124i;
                        c8098z.f28106f = 4;
                        if (c19670f2.m26249b(context, c19672h, strM10677a2, c8098z) != enumC18475a) {
                            c8124i4 = c8124i;
                            c8124i = c8124i4;
                            if (c8124i != null) {
                                fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                                fileM3841d.delete();
                            }
                        }
                        break;
                    } else {
                        if (c8124i != null) {
                            fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                            fileM3841d.delete();
                        }
                        break;
                    }
                    return Unit.f64582a;
                } catch (Throwable unused6) {
                    c8124i = c8124i2;
                    i10 = i14;
                    context = context3;
                    if (c19672h != null) {
                        c19670f = C19670f.f63464a;
                        strM10677a = C8159u.m10677a(i10);
                        c8098z.f28101a = context;
                        c8098z.f28102b = c8124i;
                        c8098z.f28106f = 5;
                        if (c19670f.m26249b(context, c19672h, strM10677a, c8098z) != enumC18475a) {
                            c8124i3 = c8124i;
                            c8124i = c8124i3;
                            if (c8124i != null) {
                                fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                                fileM3841d.delete();
                            }
                        }
                        break;
                    } else {
                        if (c8124i != null) {
                            fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                            fileM3841d.delete();
                        }
                        break;
                    }
                    return Unit.f64582a;
                }
                return Unit.f64582a;
            case 3:
                c8124i5 = c8098z.f28102b;
                context = c8098z.f28101a;
                C8541r.m11034b(obj);
                c8124i2 = c8124i5;
                if (c8124i2 != null) {
                    C2443a.m3841d(context, C8150q1.m10673b(c8124i2.f28162a)).delete();
                    break;
                }
                return Unit.f64582a;
            case 4:
                c8124i4 = c8098z.f28102b;
                context = c8098z.f28101a;
                C8541r.m11034b(obj);
                c8124i = c8124i4;
                if (c8124i != null && C8159u.m10678b(c8124i)) {
                    fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                    fileM3841d.delete();
                    break;
                }
                return Unit.f64582a;
            case 5:
                c8124i3 = c8098z.f28102b;
                context = c8098z.f28101a;
                C8541r.m11034b(obj);
                c8124i = c8124i3;
                if (c8124i != null && C8159u.m10678b(c8124i)) {
                    fileM3841d = C2443a.m3841d(context, C8150q1.m10673b(c8124i.f28162a));
                    fileM3841d.delete();
                    break;
                }
                return Unit.f64582a;
            case 6:
                C8124i c8124i9 = c8098z.f28102b;
                Context context4 = c8098z.f28101a;
                C8541r.m11034b(obj);
                if (c8124i9 == null || !C8159u.m10678b(c8124i9)) {
                    throw null;
                }
                try {
                    C2443a.m3841d(context4, C8150q1.m10673b(c8124i9.f28162a)).delete();
                    throw null;
                } catch (Exception unused7) {
                    Objects.toString(c8124i9);
                    throw null;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m10640b(Context context, C8124i c8124i, Bundle bundle, InterfaceC21239r interfaceC21239r, AbstractC18775c abstractC18775c) {
        C19291r c19291r = C19292s.f61681a;
        C8104b0 c8104b0 = new C8104b0(context, c8124i, this, bundle, interfaceC21239r, null);
        c19291r.getClass();
        return C19291r.m25637b(c19291r, c8104b0, abstractC18775c);
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC8132k1 mo10641c();

    /* JADX INFO: renamed from: d */
    public void mo10642d(Context context, InterfaceC7615r interfaceC7615r, int i10, Throwable th2) throws Throwable {
        int i11 = this.f28145a;
        if (i11 == 0) {
            throw th2;
        }
        AppWidgetManager.getInstance(context).updateAppWidget(i10, new RemoteViews(context.getPackageName(), i11));
    }

    /* JADX INFO: renamed from: e */
    public abstract EnumC18475a mo10643e(Context context, InterfaceC7615r interfaceC7615r, AbstractC18775c abstractC18775c);

    /* JADX INFO: renamed from: f */
    public final Object m10644f(Context context, InterfaceC7615r interfaceC7615r, AbstractC18775c abstractC18775c) {
        if (interfaceC7615r instanceof C8124i) {
            C8124i c8124i = (C8124i) interfaceC7615r;
            if (C8159u.m10678b(c8124i)) {
                Object objM10638g = m10638g(this, context, c8124i.f28162a, abstractC18775c);
                return objM10638g == EnumC18475a.COROUTINE_SUSPENDED ? objM10638g : Unit.f64582a;
            }
        }
        throw new IllegalArgumentException("Invalid Glance ID");
    }
}
