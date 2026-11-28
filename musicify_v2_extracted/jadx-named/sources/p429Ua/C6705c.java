package p429Ua;

import android.graphics.Bitmap;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5783U;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Ua.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6705c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21222a<String> f22707a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<C7017y> f22708b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21222a<Bitmap> f22709c;

    public C6705c() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6705c)) {
            return false;
        }
        C6705c c6705c = (C6705c) obj;
        return C19981l.m26521c(this.f22707a, c6705c.f22707a) && C19981l.m26521c(this.f22708b, c6705c.f22708b) && C19981l.m26521c(this.f22709c, c6705c.f22709c);
    }

    public final int hashCode() {
        return this.f22709c.hashCode() + ((this.f22708b.hashCode() + (this.f22707a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ArtworkInfo(artworkUrl=" + this.f22707a + ", firstColor=" + this.f22708b + ", bitmap=" + this.f22709c + ")";
    }

    public C6705c(InterfaceC21222a<String> artworkUrl, InterfaceC21222a<C7017y> firstColor, InterfaceC21222a<Bitmap> bitmap) {
        C19981l.m26525g(artworkUrl, "artworkUrl");
        C19981l.m26525g(firstColor, "firstColor");
        C19981l.m26525g(bitmap, "bitmap");
        this.f22707a = artworkUrl;
        this.f22708b = firstColor;
        this.f22709c = bitmap;
    }

    public /* synthetic */ C6705c(C6692Q c6692q, int i10) {
        this((i10 & 1) != 0 ? new C5783U(1) : c6692q, (i10 & 2) != 0 ? C6701a.f22698a : C6698X.a.f22676a, C6703b.f22700a);
    }
}
