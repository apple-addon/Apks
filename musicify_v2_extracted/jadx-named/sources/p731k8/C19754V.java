package p731k8;

import ai.C8532i;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.ComponentCallbacksC9028o;
import bi.C10073l;
import com.apple.android.music.library3.C12957W;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17013L5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17041P5;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p123Fe.BinderC1425h;
import p123Fe.C1418a;
import p123Fe.C1421d;
import p123Fe.C1422e;
import p123Fe.C1424g;
import p195J3.C2499g;
import p279N5.RunnableC3910x;
import p292Nj.AbstractC4044C;
import p292Nj.AbstractC4083W;
import p292Nj.AbstractC4098e0;
import p292Nj.C4067N0;
import p292Nj.C4086X0;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p371Re.InterfaceC5193Q;
import p399T1.AbstractC6264b;
import p399T1.C6267e;
import p399T1.EnumC6266d;
import p436Uj.C6880g;
import p436Uj.C6881h;
import p452Ve.C7202l;
import p533Zf.InterfaceFutureC8297q;
import p625ei.InterfaceC18310e;
import p750le.InterfaceC20374n;
import p803oi.InterfaceC21237p;
import p984z0.C25609o1;
import p984z0.InterfaceC25571c;

/* JADX INFO: renamed from: k8.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19754V implements InterfaceC20374n, InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63835a;

    public /* synthetic */ C19754V(int i10) {
        this.f63835a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m26289b(InterfaceFutureC8297q interfaceFutureC8297q, Continuation continuation) throws Throwable {
        try {
            if (interfaceFutureC8297q.isDone()) {
                return AbstractC6264b.m8591r(interfaceFutureC8297q);
            }
            C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
            interfaceFutureC8297q.mo8594o(new RunnableC3910x(interfaceFutureC8297q, c4111l, 1), EnumC6266d.INSTANCE);
            c4111l.m6247u(new C6267e(interfaceFutureC8297q));
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                throw cause;
            }
            C8532i c8532i = new C8532i();
            C19981l.m26529k(c8532i, C19981l.class.getName());
            throw c8532i;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26290c(C25609o1 c25609o1, InterfaceC25571c interfaceC25571c, int i10) {
        while (true) {
            int i11 = c25609o1.f88019v;
            if (i10 > i11 && i10 < c25609o1.f88018u) {
                return;
            }
            if (i11 == 0 && i10 == 0) {
                return;
            }
            c25609o1.m31861O();
            if (c25609o1.m31894y(c25609o1.f88019v)) {
                interfaceC25571c.mo28050l();
            }
            c25609o1.m31879j();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26291d(Bundle bundle, ComponentCallbacksC9028o componentCallbacksC9028o, String requestKey) {
        C19981l.m26525g(componentCallbacksC9028o, "<this>");
        C19981l.m26525g(requestKey, "requestKey");
        componentCallbacksC9028o.getParentFragmentManager().m12189g0(requestKey, bundle);
    }

    /* JADX INFO: renamed from: e */
    public static final void m26292e(ComponentCallbacksC9028o componentCallbacksC9028o, String str, InterfaceC21237p interfaceC21237p) {
        componentCallbacksC9028o.getParentFragmentManager().m12191h0(str, componentCallbacksC9028o, new C2499g(interfaceC21237p, 4));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public static final Object m26293f(AbstractC18775c abstractC18775c) {
        Object obj;
        InterfaceC18310e context = abstractC18775c.getContext();
        C4130u0.m6265i(context);
        Continuation continuationM16698c = C12957W.m16698c(abstractC18775c);
        C6880g c6880g = continuationM16698c instanceof C6880g ? (C6880g) continuationM16698c : null;
        if (c6880g == null) {
            obj = Unit.f64582a;
        } else {
            AbstractC4044C abstractC4044C = c6880g.f23219d;
            if (C6881h.m9251c(abstractC4044C, context)) {
                c6880g.f23221f = Unit.f64582a;
                c6880g.f13766c = 1;
                abstractC4044C.mo6125l0(context, c6880g);
            } else {
                C4086X0 c4086x0 = new C4086X0();
                InterfaceC18310e interfaceC18310ePlus = context.plus(c4086x0);
                Unit unit = Unit.f64582a;
                c6880g.f23221f = unit;
                c6880g.f13766c = 1;
                abstractC4044C.mo6125l0(interfaceC18310ePlus, c6880g);
                if (c4086x0.f13769a) {
                    AbstractC4098e0 abstractC4098e0M6172a = C4067N0.m6172a();
                    C10073l<AbstractC4083W<?>> c10073l = abstractC4098e0M6172a.f13793d;
                    if (c10073l != null ? c10073l.isEmpty() : true) {
                        obj = Unit.f64582a;
                    } else {
                        if (abstractC4098e0M6172a.f13791b >= 4294967296L) {
                            c6880g.f23221f = unit;
                            c6880g.f13766c = 1;
                            abstractC4098e0M6172a.m6208A0(c6880g);
                            obj = EnumC18475a.COROUTINE_SUSPENDED;
                        } else {
                            abstractC4098e0M6172a.m6209D0(true);
                            try {
                                c6880g.run();
                                do {
                                } while (abstractC4098e0M6172a.m6211M0());
                            } catch (Throwable th2) {
                                try {
                                    c6880g.m6197i(th2);
                                } catch (Throwable th3) {
                                    abstractC4098e0M6172a.m6212z0(true);
                                    throw th3;
                                }
                            }
                            abstractC4098e0M6172a.m6212z0(true);
                            obj = Unit.f64582a;
                        }
                    }
                }
            }
            obj = EnumC18475a.COROUTINE_SUSPENDED;
        }
        return obj == EnumC18475a.COROUTINE_SUSPENDED ? obj : Unit.f64582a;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f63835a) {
            case 4:
                return Boolean.valueOf(((InterfaceC17041P5) C17013L5.f54994b.get()).mo21017e());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20926g0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) {
        C1422e c1422e = (C1422e) ((C1424g) obj).m27411z();
        BinderC1425h binderC1425h = new BinderC1425h((C7202l) obj2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i10 = C1421d.f4420a;
        parcelObtain.writeStrongBinder(binderC1425h);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            c1422e.f4421f.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    public /* synthetic */ C19754V(C1418a c1418a) {
        this.f63835a = 2;
    }
}
