package p233l0;

import Ba.C0966i;
import E1.C1058q;
import Nj.H;
import Qj.i0;
import S.C2064g0;
import android.os.Build;
import android.view.View;
import p020ai.h;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p312p1.U0;
import p312p1.p1;

/* JADX INFO: renamed from: l0.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5286j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f63301a = {"*/*", "image/*", "video/*"};

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final a a(U0 u9, m1 m1Var, l1 l1Var, C1058q c1058q, M.a aVar, b1.e.a.C0750a c0750a, C0966i c0966i, i0 i0Var, p1 p1Var, C2064g0 c2064g0, c cVar) {
        C5276e c5276e;
        if (cVar instanceof C5276e) {
            c5276e = (C5276e) cVar;
            int i10 = c5276e.f63199b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5276e.f63199b = i10 - Integer.MIN_VALUE;
            } else {
                c5276e = new C5276e(cVar);
            }
        } else {
            c5276e = new C5276e(cVar);
        }
        C5276e c5276e2 = c5276e;
        Object obj = c5276e2.f63198a;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = c5276e2.f63199b;
        if (i11 == 0) {
            r.b(obj);
            View view = u9.getView();
            C5298p c5300q = Build.VERSION.SDK_INT >= 34 ? new C5300q(view) : new C5298p(view);
            c5276e2.f63199b = 1;
            if (b(u9, m1Var, l1Var, c1058q, aVar, c0750a, c0966i, c5300q, i0Var, p1Var, c2064g0, c5276e2) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final a b(U0 u9, m1 m1Var, l1 l1Var, C1058q c1058q, M.a aVar, b1.e.a.C0750a c0750a, C0966i c0966i, C5298p c5298p, i0 i0Var, p1 p1Var, C2064g0 c2064g0, c cVar) {
        C5278f c5278f;
        if (cVar instanceof C5278f) {
            c5278f = (C5278f) cVar;
            int i10 = c5278f.f63217b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5278f.f63217b = i10 - Integer.MIN_VALUE;
            } else {
                c5278f = new C5278f(cVar);
            }
        } else {
            c5278f = new C5278f(cVar);
        }
        Object obj = c5278f.f63216a;
        a aVar2 = a.COROUTINE_SUSPENDED;
        int i11 = c5278f.f63217b;
        if (i11 == 0) {
            r.b(obj);
            C5284i c5284i = new C5284i(i0Var, m1Var, l1Var, c5298p, u9, c1058q, aVar, c0750a, c0966i, p1Var, c2064g0, null);
            c5278f.f63217b = 1;
            if (H.e(c5284i, c5278f) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        throw new h();
    }
}
