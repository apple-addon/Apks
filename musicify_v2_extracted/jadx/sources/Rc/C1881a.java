package Rc;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;

/* JADX INFO: renamed from: Rc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1881a<DataType> implements Ic.k<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ic.k<DataType, Bitmap> f17099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f17100b;

    public C1881a(Resources resources, Ic.k<DataType, Bitmap> kVar) {
        this.f17100b = resources;
        this.f17099a = kVar;
    }

    @Override // Ic.k
    public final boolean a(DataType datatype, Ic.i iVar) throws IOException {
        return this.f17099a.a(datatype, iVar);
    }

    @Override // Ic.k
    public final Kc.v<BitmapDrawable> b(DataType datatype, int i10, int i11, Ic.i iVar) throws IOException {
        Kc.v<Bitmap> vVarB = this.f17099a.b(datatype, i10, i11, iVar);
        if (vVarB == null) {
            return null;
        }
        return new v(this.f17100b, vVarB);
    }
}
