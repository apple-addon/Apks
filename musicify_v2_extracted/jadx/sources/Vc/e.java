package Vc;

import Ic.m;
import Kc.v;
import P0.o;
import Rc.C1885e;
import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements m<c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m<Bitmap> f24130b;

    public e(m<Bitmap> mVar) {
        o.h(mVar, "Argument must not be null");
        this.f24130b = mVar;
    }

    @Override // Ic.m
    public final v<c> a(Context context, v<c> vVar, int i10, int i11) {
        c cVar = vVar.get();
        v<Bitmap> c1885e = new C1885e(com.bumptech.glide.c.a(context).f52344a, cVar.f24119a.f24129a.l);
        m<Bitmap> mVar = this.f24130b;
        v<Bitmap> vVarA = mVar.a(context, c1885e, i10, i11);
        if (!c1885e.equals(vVarA)) {
            c1885e.b();
        }
        cVar.f24119a.f24129a.c(mVar, vVarA.get());
        return vVar;
    }

    @Override // Ic.f
    public final void b(MessageDigest messageDigest) {
        this.f24130b.b(messageDigest);
    }

    @Override // Ic.f
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f24130b.equals(((e) obj).f24130b);
        }
        return false;
    }

    @Override // Ic.f
    public final int hashCode() {
        return this.f24130b.hashCode();
    }
}
