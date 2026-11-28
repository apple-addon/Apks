package p705j3;

import ai.C8541r;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.C9569m;
import androidx.work.impl.utils.C9570n;
import bi.C10076o;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3059w0;
import p258M5.C3615C;
import p258M5.C3638q;
import p258M5.C3642u;
import p258M5.EnumC3631j;
import p279N5.C3870Z;
import p399T1.C6265c;
import p443V5.InterfaceC7045b;
import p731k8.C19754V;

/* JADX INFO: renamed from: j3.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19273K {

    /* JADX INFO: renamed from: a */
    public static final a f61611a = new a();

    /* JADX INFO: renamed from: j3.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public final Object m25622a(Context context, String str, EnumC3631j enumC3631j, C3642u c3642u, C19289p c19289p) throws Throwable {
            C19981l.m26525g(context, "context");
            C3870Z c3870zM5949f = C3870Z.m5949f(context);
            C19981l.m26524f(c3870zM5949f, "getInstance(...)");
            Object objM26289b = C19754V.m26289b(c3870zM5949f.m5628a(str, enumC3631j, c3642u).getResult(), c19289p);
            return objM26289b == EnumC18475a.COROUTINE_SUSPENDED ? objM26289b : Unit.f64582a;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX INFO: renamed from: b */
        public final Object m25623b(Context context, String name, AbstractC18775c abstractC18775c) throws Throwable {
            C19272J c19272j;
            if (abstractC18775c instanceof C19272J) {
                c19272j = (C19272J) abstractC18775c;
                int i10 = c19272j.f61610c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c19272j.f61610c = i10 - Integer.MIN_VALUE;
                } else {
                    c19272j = new C19272J(this, abstractC18775c);
                }
            } else {
                c19272j = new C19272J(this, abstractC18775c);
            }
            Object objM26289b = c19272j.f61608a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = c19272j.f61610c;
            boolean z10 = true;
            if (i11 == 0) {
                C8541r.m11034b(objM26289b);
                C19981l.m26525g(context, "context");
                C3870Z c3870zM5949f = C3870Z.m5949f(context);
                C19981l.m26524f(c3870zM5949f, "getInstance(...)");
                WorkDatabase workDatabase = c3870zM5949f.f13175c;
                C19981l.m26525g(workDatabase, "<this>");
                InterfaceC7045b executor = c3870zM5949f.f13176d;
                C19981l.m26525g(executor, "executor");
                C19981l.m26525g(name, "name");
                C3059w0 c3059w0 = new C3059w0(name, 2);
                C9569m c9569mMo9553b = executor.mo9553b();
                C19981l.m26524f(c9569mMo9553b, "getSerialTaskExecutor(...)");
                C6265c.d dVarM5641a = C3638q.m5641a(c9569mMo9553b, "loadStatusFuture", new C9570n(c3059w0, 0, workDatabase));
                c19272j.f61610c = 1;
                objM26289b = C19754V.m26289b(dVarM5641a, c19272j);
                if (objM26289b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM26289b);
            }
            List list = (List) objM26289b;
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (C10076o.m14390t(C3615C.b.RUNNING, C3615C.b.ENQUEUED).contains(((C3615C) list.get(i12)).f12379b)) {
                    return Boolean.valueOf(z10);
                }
            }
            z10 = false;
            return Boolean.valueOf(z10);
        }
    }
}
