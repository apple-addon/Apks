package p268mh;

import C4.f;
import M0.q;
import android.os.Build;
import p506z0.C0;

/* JADX INFO: renamed from: mh.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5525w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q<C5510g> f65610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0 f65611b;

    public C5525w(boolean z10) {
        this.f65610a = new q<>();
        this.f65611b = f.h(Boolean.valueOf(z10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5525w() {
        this(Build.VERSION.SDK_INT >= 31);
        float f10 = C5512i.f65561a;
    }
}
