package p371Re;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Iterator;
import p799oe.AbstractC21206a;

/* JADX INFO: renamed from: Re.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5138F extends AbstractC21206a implements Iterable<String> {
    public static final Parcelable.Creator<C5138F> CREATOR = new C5148H();

    /* JADX INFO: renamed from: a */
    public final Bundle f17460a;

    public C5138F(Bundle bundle) {
        this.f17460a = bundle;
    }

    /* JADX INFO: renamed from: a0 */
    public final Double m7425a0() {
        return Double.valueOf(this.f17460a.getDouble("value"));
    }

    /* JADX INFO: renamed from: b0 */
    public final Bundle m7426b0() {
        return new Bundle(this.f17460a);
    }

    /* JADX INFO: renamed from: d0 */
    public final String m7427d0() {
        return this.f17460a.getString("currency");
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        C5133E c5133e = new C5133E();
        c5133e.f17452a = this.f17460a.keySet().iterator();
        return c5133e;
    }

    public final String toString() {
        return this.f17460a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iM21496x = C17167h0.m21496x(parcel, 20293);
        C17167h0.m21483k(parcel, 2, m7426b0());
        C17167h0.m21497y(parcel, iM21496x);
    }
}
