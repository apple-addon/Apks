package Z2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.glance.appwidget.protobuf.AbstractC2886i;
import kotlin.Unit;

/* JADX INFO: renamed from: Z2.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2775q0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f27871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Parcelable f27873d;

    public /* synthetic */ C2775q0(Object obj, int i10, Parcelable parcelable, int i11) {
        this.f27870a = i11;
        this.f27872c = obj;
        this.f27871b = i10;
        this.f27873d = parcelable;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = this.f27871b;
        Object obj2 = this.f27872c;
        Parcelable parcelable = this.f27873d;
        switch (this.f27870a) {
            case 0:
                c3.b.a aVar = (c3.b.a) obj;
                int i11 = androidx.glance.appwidget.a.f31181b;
                c3.b.e.a aVarY = c3.b.e.y();
                String canonicalName = ((androidx.glance.appwidget.a) obj2).getClass().getCanonicalName();
                aVarY.f();
                c3.b.e.r((c3.b.e) aVarY.f31385b, canonicalName);
                aVarY.f();
                c3.b.e.s((c3.b.e) aVarY.f31385b, i10);
                Parcel parcelObtain = Parcel.obtain();
                ((Bundle) parcelable).writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                AbstractC2886i.f fVar = AbstractC2886i.f31288b;
                AbstractC2886i.f fVarF = AbstractC2886i.f(bArrMarshall, 0, bArrMarshall.length);
                aVarY.f();
                c3.b.e.t((c3.b.e) aVarY.f31385b, fVarF);
                c3.b.e eVarC = aVarY.c();
                aVar.f();
                p049c3.b.s((p049c3.b) aVar.f31385b, eVarC);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((p506z0.C0) parcelable).setValue(bool);
                ((p337q7.k) obj2).f69515f.invoke(Integer.valueOf(i10), bool);
                break;
        }
        return Unit.f62964a;
    }
}
