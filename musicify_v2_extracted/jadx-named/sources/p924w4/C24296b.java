package p924w4;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import p025B3.C0229a;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;

/* JADX INFO: renamed from: w4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24296b {
    /* JADX INFO: renamed from: a */
    public static byte[] m30515a(AbstractC6765E abstractC6765E, long j10) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(abstractC6765E.size());
        Iterator<E> it = abstractC6765E.iterator();
        while (it.hasNext()) {
            C0229a c0229a = (C0229a) it.next();
            Bundle bundleM476c = c0229a.m476c();
            Bitmap bitmap = c0229a.f816d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                C1255m.m2211y(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                bundleM476c.putByteArray(C0229a.f810x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(bundleM476c);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j10);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
