package p520Z2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.glance.appwidget.AbstractC9045a;
import androidx.glance.appwidget.protobuf.AbstractC9094i;
import kotlin.Unit;
import p574c3.C10122b;
import p803oi.InterfaceC21233l;
import p828q7.C21867k;
import p984z0.C25512C0;

/* JADX INFO: renamed from: Z2.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8149q0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28264a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f28265b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f28266c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Parcelable f28267d;

    public /* synthetic */ C8149q0(Object obj, int i10, Parcelable parcelable, int i11) {
        this.f28264a = i11;
        this.f28266c = obj;
        this.f28265b = i10;
        this.f28267d = parcelable;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = this.f28265b;
        Object obj2 = this.f28266c;
        Parcelable parcelable = this.f28267d;
        switch (this.f28264a) {
            case 0:
                C10122b.a aVar = (C10122b.a) obj;
                int i11 = AbstractC9045a.f31644b;
                C10122b.e.a aVarM14624y = C10122b.e.m14624y();
                String canonicalName = ((AbstractC9045a) obj2).getClass().getCanonicalName();
                aVarM14624y.m12760f();
                C10122b.e.m14620r((C10122b.e) aVarM14624y.f31850b, canonicalName);
                aVarM14624y.m12760f();
                C10122b.e.m14621s((C10122b.e) aVarM14624y.f31850b, i10);
                Parcel parcelObtain = Parcel.obtain();
                ((Bundle) parcelable).writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                AbstractC9094i.f fVar = AbstractC9094i.f31752b;
                AbstractC9094i.f fVarM12525f = AbstractC9094i.m12525f(bArrMarshall, 0, bArrMarshall.length);
                aVarM14624y.m12760f();
                C10122b.e.m14622t((C10122b.e) aVarM14624y.f31850b, fVarM12525f);
                C10122b.e eVarM12758c = aVarM14624y.m12758c();
                aVar.m12760f();
                C10122b.m14585s((C10122b) aVar.f31850b, eVarM12758c);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((C25512C0) parcelable).setValue(bool);
                ((C21867k) obj2).f71223f.invoke(Integer.valueOf(i10), bool);
                break;
        }
        return Unit.f64582a;
    }
}
