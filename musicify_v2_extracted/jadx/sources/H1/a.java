package H1;

import N5.b0;
import Nj.C1726u;
import Nj.Q0;
import Nj.U;
import Nj.y0;
import Re.Q;
import Uj.u;
import V0.AbstractC2555v;
import V0.InterfaceC2557x;
import V0.e0;
import android.database.SQLException;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.DragEvent;
import com.apple.android.music.library3.W;
import com.google.android.gms.internal.measurement.C4690s5;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.InterfaceC4683r5;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.C5258b;
import kotlin.jvm.internal.J;
import p507z1.C7030s;
import p507z1.C7032u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Q, p286nh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5972a;

    public /* synthetic */ a(int i10) {
        this.f5972a = i10;
    }

    public static void g(float f10, float[] fArr) {
        if (f10 <= 0.5f) {
            fArr[0] = 1.0f - (f10 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f10 * 2.0f) - 1.0f;
        }
    }

    public static final boolean h(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            C5258b c5258bS = D1.c.s(fileArrListFiles);
            while (c5258bS.hasNext()) {
                File file2 = (File) c5258bS.next();
                kotlin.jvm.internal.l.d(file2);
                if (!h(file2)) {
                    break;
                }
            }
        }
        return file.delete();
    }

    public static final void i(C7030s c7030s, InterfaceC2557x interfaceC2557x, AbstractC2555v abstractC2555v, float f10, e0 e0Var, K1.i iVar, X0.f fVar) {
        ArrayList arrayList = c7030s.f86404h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C7032u c7032u = (C7032u) arrayList.get(i10);
            c7032u.f86410a.l(interfaceC2557x, abstractC2555v, f10, e0Var, iVar, fVar);
            interfaceC2557x.a(0.0f, c7032u.f86410a.d());
        }
    }

    public static final void j(String sql, p295o5.a aVar) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        kotlin.jvm.internal.l.g(sql, "sql");
        p295o5.c cVarJ0 = aVar.J0(sql);
        try {
            cVarJ0.H0();
            cVarJ0.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public static final long k(R0.d dVar) {
        DragEvent dragEvent = dVar.f16291a;
        float x10 = dragEvent.getX();
        float y10 = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x10)) << 32) | (((long) Float.floatToRawIntBits(y10)) & 4294967295L);
    }

    public static final Object l(u uVar, boolean z10, u uVar2, p308oi.p pVar) {
        Object c1726u;
        Object objN0;
        try {
            if (pVar == null) {
                c1726u = W.e(pVar, uVar2, uVar);
            } else {
                J.d(2, pVar);
                c1726u = pVar.invoke(uVar2, uVar);
            }
        } catch (U e10) {
            Throwable th2 = e10.f13588a;
            uVar.m0(new C1726u(th2, false));
            throw th2;
        } catch (Throwable th3) {
            c1726u = new C1726u(th3, false);
        }
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (c1726u == aVar || (objN0 = uVar.n0(c1726u)) == y0.f13680b) {
            return aVar;
        }
        uVar.C0();
        if (!(objN0 instanceof C1726u)) {
            return y0.a(objN0);
        }
        if (!z10) {
            Throwable th4 = ((C1726u) objN0).f13662a;
            if ((th4 instanceof Q0) && ((Q0) th4).f13581a == uVar) {
                if (c1726u instanceof C1726u) {
                    throw ((C1726u) c1726u).f13662a;
                }
                return c1726u;
            }
        }
        throw ((C1726u) objN0).f13662a;
    }

    public static final void m(R8.a error, String str) {
        kotlin.jvm.internal.l.g(error, "error");
        throw new R8.b(error, str, null, null, 12);
    }

    public static void n(int i10) {
        if (i10 != 0) {
            throw new R8.b(R8.a.Failed, null, Integer.valueOf(i10), null, 8);
        }
    }

    public static final void o(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i10);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }

    public static final void p() {
        throw new UnsupportedOperationException();
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f5972a) {
            case 4:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).n());
            default:
                return Double.valueOf(((InterfaceC4683r5) C4690s5.f53879b.get()).a());
        }
    }

    @Override // p286nh.a
    public boolean f(Canvas canvas) {
        return true;
    }

    @Override // p286nh.a
    public p286nh.a c() {
        return this;
    }

    @Override // p286nh.a
    public void destroy() {
    }

    @Override // p286nh.a
    public void e() {
    }

    @Override // p286nh.a
    public p286nh.a b(boolean z10) {
        return this;
    }

    @Override // p286nh.a
    public p286nh.a d(Drawable drawable) {
        return this;
    }
}
