package Z2;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.widget.RemoteViews;
import com.apple.android.music.R;
import java.io.File;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2753f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27753a = R.layout.glance_error_layout;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p216k3.h f27754b = p216k3.h.f61863a;

    public AbstractC2753f0(int i10) {
    }

    public static Object g(AbstractC2753f0 abstractC2753f0, Context context, int i10, p150gi.c cVar) {
        abstractC2753f0.getClass();
        if (n1.f27832a.get()) {
            Trace.beginAsyncSection("GlanceAppWidget::update", 0);
        }
        Object objB = abstractC2753f0.b(context, new C2758i(i10), null, new C2751e0(4, null), cVar);
        return objB == p129fi.a.COROUTINE_SUSPENDED ? objB : Unit.f62964a;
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
    public final Object a(Context context, int i10, p150gi.c cVar) {
        Z z10;
        C2758i c2758i;
        int i11;
        C2758i c2758i2;
        p216k3.f fVar;
        String strA;
        C2758i c2758i3;
        p216k3.f fVar2;
        String strA2;
        C2758i c2758i4;
        p216k3.f fVar3;
        String strA3;
        C2758i c2758i5;
        File fileD;
        if (cVar instanceof Z) {
            z10 = (Z) cVar;
            int i12 = z10.f27714f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                z10.f27714f = i12 - Integer.MIN_VALUE;
            } else {
                z10 = new Z(this, cVar);
            }
        } else {
            z10 = new Z(this, cVar);
        }
        Object obj = z10.f27712d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = z10.f27714f;
        p216k3.h hVar = this.f27754b;
        switch (i13) {
            case 0:
                p020ai.r.b(obj);
                c2758i = new C2758i(i10);
                p195j3.r rVar = p195j3.s.f60111a;
                C2743a0 c2743a0 = new C2743a0(c2758i, null);
                z10.f27709a = context;
                z10.f27710b = c2758i;
                z10.f27711c = i10;
                z10.f27714f = 1;
                rVar.getClass();
                if (p195j3.r.b(rVar, c2743a0, z10) != aVar) {
                    try {
                        z10.f27709a = context;
                        z10.f27710b = c2758i;
                        z10.f27711c = i10;
                        z10.f27714f = 2;
                        if (Unit.f62964a != aVar) {
                            C2758i c2758i6 = c2758i;
                            i11 = i10;
                            c2758i2 = c2758i6;
                            if (hVar != null) {
                                fVar3 = p216k3.f.f61860a;
                                strA3 = C2781u.a(i11);
                                z10.f27709a = context;
                                z10.f27710b = c2758i2;
                                z10.f27714f = 3;
                                if (fVar3.b(context, hVar, strA3, z10) != aVar) {
                                    c2758i5 = c2758i2;
                                    c2758i2 = c2758i5;
                                    if (c2758i2 != null && C2781u.b(c2758i2)) {
                                        try {
                                            J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                                        } catch (Exception unused) {
                                            Objects.toString(c2758i2);
                                        }
                                    }
                                }
                                break;
                            } else {
                                if (c2758i2 != null) {
                                    J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                                }
                                break;
                            }
                            return Unit.f62964a;
                        }
                    } catch (CancellationException unused2) {
                        if (hVar != null) {
                            fVar2 = p216k3.f.f61860a;
                            strA2 = C2781u.a(i10);
                            z10.f27709a = context;
                            z10.f27710b = c2758i;
                            z10.f27714f = 4;
                            if (fVar2.b(context, hVar, strA2, z10) != aVar) {
                                c2758i4 = c2758i;
                                c2758i = c2758i4;
                                if (c2758i != null) {
                                    fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                                    try {
                                        fileD.delete();
                                    } catch (Exception unused3) {
                                        Objects.toString(c2758i);
                                    }
                                }
                            }
                            break;
                        } else {
                            if (c2758i != null) {
                                fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                                fileD.delete();
                            }
                            break;
                        }
                        return Unit.f62964a;
                    } catch (Throwable unused4) {
                        if (hVar != null) {
                            fVar = p216k3.f.f61860a;
                            strA = C2781u.a(i10);
                            z10.f27709a = context;
                            z10.f27710b = c2758i;
                            z10.f27714f = 5;
                            if (fVar.b(context, hVar, strA, z10) != aVar) {
                                c2758i3 = c2758i;
                                c2758i = c2758i3;
                                if (c2758i != null) {
                                    fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                                    fileD.delete();
                                }
                            }
                            break;
                        } else {
                            if (c2758i != null) {
                                fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                                fileD.delete();
                            }
                            break;
                        }
                        return Unit.f62964a;
                    }
                }
                return aVar;
            case 1:
                i10 = z10.f27711c;
                C2758i c2758i7 = z10.f27710b;
                Context context2 = z10.f27709a;
                p020ai.r.b(obj);
                c2758i = c2758i7;
                context = context2;
                z10.f27709a = context;
                z10.f27710b = c2758i;
                z10.f27711c = i10;
                z10.f27714f = 2;
                if (Unit.f62964a != aVar) {
                    C2758i c2758i8 = c2758i;
                    i11 = i10;
                    c2758i2 = c2758i8;
                    if (hVar != null) {
                        fVar3 = p216k3.f.f61860a;
                        strA3 = C2781u.a(i11);
                        z10.f27709a = context;
                        z10.f27710b = c2758i2;
                        z10.f27714f = 3;
                        if (fVar3.b(context, hVar, strA3, z10) != aVar) {
                            c2758i5 = c2758i2;
                            c2758i2 = c2758i5;
                            if (c2758i2 != null) {
                                J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                            }
                        }
                        break;
                    } else {
                        if (c2758i2 != null) {
                            J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                        }
                        break;
                    }
                    return Unit.f62964a;
                }
                return aVar;
            case 2:
                int i14 = z10.f27711c;
                c2758i2 = z10.f27710b;
                Context context3 = z10.f27709a;
                try {
                    p020ai.r.b(obj);
                    i11 = i14;
                    context = context3;
                    if (hVar != null) {
                        fVar3 = p216k3.f.f61860a;
                        strA3 = C2781u.a(i11);
                        z10.f27709a = context;
                        z10.f27710b = c2758i2;
                        z10.f27714f = 3;
                        if (fVar3.b(context, hVar, strA3, z10) != aVar) {
                            c2758i5 = c2758i2;
                            c2758i2 = c2758i5;
                            if (c2758i2 != null) {
                                J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                            }
                            break;
                        }
                        return aVar;
                    }
                    if (c2758i2 != null) {
                        J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                    }
                    break;
                } catch (CancellationException unused5) {
                    c2758i = c2758i2;
                    i10 = i14;
                    context = context3;
                    if (hVar != null) {
                        fVar2 = p216k3.f.f61860a;
                        strA2 = C2781u.a(i10);
                        z10.f27709a = context;
                        z10.f27710b = c2758i;
                        z10.f27714f = 4;
                        if (fVar2.b(context, hVar, strA2, z10) != aVar) {
                            c2758i4 = c2758i;
                            c2758i = c2758i4;
                            if (c2758i != null) {
                                fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                                fileD.delete();
                            }
                        }
                        break;
                    } else {
                        if (c2758i != null) {
                            fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                            fileD.delete();
                        }
                        break;
                    }
                    return Unit.f62964a;
                } catch (Throwable unused6) {
                    c2758i = c2758i2;
                    i10 = i14;
                    context = context3;
                    if (hVar != null) {
                        fVar = p216k3.f.f61860a;
                        strA = C2781u.a(i10);
                        z10.f27709a = context;
                        z10.f27710b = c2758i;
                        z10.f27714f = 5;
                        if (fVar.b(context, hVar, strA, z10) != aVar) {
                            c2758i3 = c2758i;
                            c2758i = c2758i3;
                            if (c2758i != null) {
                                fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                                fileD.delete();
                            }
                        }
                        break;
                    } else {
                        if (c2758i != null) {
                            fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                            fileD.delete();
                        }
                        break;
                    }
                    return Unit.f62964a;
                }
                return Unit.f62964a;
            case 3:
                c2758i5 = z10.f27710b;
                context = z10.f27709a;
                p020ai.r.b(obj);
                c2758i2 = c2758i5;
                if (c2758i2 != null) {
                    J2.a.d(context, q1.b(c2758i2.f27770a)).delete();
                    break;
                }
                return Unit.f62964a;
            case 4:
                c2758i4 = z10.f27710b;
                context = z10.f27709a;
                p020ai.r.b(obj);
                c2758i = c2758i4;
                if (c2758i != null && C2781u.b(c2758i)) {
                    fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                    fileD.delete();
                    break;
                }
                return Unit.f62964a;
            case 5:
                c2758i3 = z10.f27710b;
                context = z10.f27709a;
                p020ai.r.b(obj);
                c2758i = c2758i3;
                if (c2758i != null && C2781u.b(c2758i)) {
                    fileD = J2.a.d(context, q1.b(c2758i.f27770a));
                    fileD.delete();
                    break;
                }
                return Unit.f62964a;
            case 6:
                C2758i c2758i9 = z10.f27710b;
                Context context4 = z10.f27709a;
                p020ai.r.b(obj);
                if (c2758i9 == null || !C2781u.b(c2758i9)) {
                    throw null;
                }
                try {
                    J2.a.d(context4, q1.b(c2758i9.f27770a)).delete();
                    throw null;
                } catch (Exception unused7) {
                    Objects.toString(c2758i9);
                    throw null;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object b(Context context, C2758i c2758i, Bundle bundle, p308oi.r rVar, p150gi.c cVar) {
        p195j3.r rVar2 = p195j3.s.f60111a;
        C2745b0 c2745b0 = new C2745b0(context, c2758i, this, bundle, rVar, null);
        rVar2.getClass();
        return p195j3.r.b(rVar2, c2745b0, cVar);
    }

    public abstract k1 c();

    public void d(Context context, X2.r rVar, int i10, Throwable th2) throws Throwable {
        int i11 = this.f27753a;
        if (i11 == 0) {
            throw th2;
        }
        AppWidgetManager.getInstance(context).updateAppWidget(i10, new RemoteViews(context.getPackageName(), i11));
    }

    public abstract p129fi.a e(Context context, X2.r rVar, p150gi.c cVar);

    public final Object f(Context context, X2.r rVar, p150gi.c cVar) {
        if (rVar instanceof C2758i) {
            C2758i c2758i = (C2758i) rVar;
            if (C2781u.b(c2758i)) {
                Object objG = g(this, context, c2758i.f27770a, cVar);
                return objG == p129fi.a.COROUTINE_SUSPENDED ? objG : Unit.f62964a;
            }
        }
        throw new IllegalArgumentException("Invalid Glance ID");
    }
}
