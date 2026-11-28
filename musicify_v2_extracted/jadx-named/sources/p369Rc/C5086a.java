package p369Rc;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Rc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5086a<DataType> implements InterfaceC2366k<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2366k<DataType, Bitmap> f17317a;

    /* JADX INFO: renamed from: b */
    public final Resources f17318b;

    public C5086a(Resources resources, InterfaceC2366k<DataType, Bitmap> interfaceC2366k) {
        this.f17318b = resources;
        this.f17317a = interfaceC2366k;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(DataType datatype, C2364i c2364i) throws IOException {
        return this.f17317a.mo3734a(datatype, c2364i);
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<BitmapDrawable> mo3735b(DataType datatype, int i10, int i11, C2364i c2364i) throws IOException {
        InterfaceC3281v<Bitmap> interfaceC3281vMo3735b = this.f17317a.mo3735b(datatype, i10, i11, c2364i);
        if (interfaceC3281vMo3735b == null) {
            return null;
        }
        return new C5107v(this.f17318b, interfaceC3281vMo3735b);
    }
}
