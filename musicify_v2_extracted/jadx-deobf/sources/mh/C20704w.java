package mh;

import android.os.Build;
import p048C4.C0558f;
import p253M0.C3584q;
import p984z0.C25512C0;

/* JADX INFO: renamed from: mh.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20704w {

    /* JADX INFO: renamed from: a */
    public final C3584q<C20688g> f67266a;

    /* JADX INFO: renamed from: b */
    public final C25512C0 f67267b;

    public C20704w(boolean z10) {
        this.f67266a = new C3584q<>();
        this.f67267b = C0558f.m1093h(Boolean.valueOf(z10));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C20704w() {
        this(Build.VERSION.SDK_INT >= 31);
        float f10 = C20690i.f67217a;
    }
}
