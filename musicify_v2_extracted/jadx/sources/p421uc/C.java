package p421uc;

import H0.i;
import X2.s;
import Y2.e;
import android.graphics.Bitmap;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.D;
import p135g3.f;
import p135g3.j;
import p135g3.k;
import p302oc.b;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f76543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f76548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f76549g;

    public C(Bitmap bitmap, int i10, String str, String str2, String str3, boolean z10, e eVar) {
        float f10 = b.f67331a;
        this.f76543a = bitmap;
        this.f76544b = i10;
        this.f76545c = str;
        this.f76546d = str2;
        this.f76547e = str3;
        this.f76548f = z10;
        this.f76549g = eVar;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        float f10 = b.f67331a;
        f.a(null, null, i.c(1244700594, true, new A(this.f76543a, this.f76544b, this.f76545c), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 3);
        s.a aVar = s.a.f25535a;
        D.a(B.d(aVar, 4), interfaceC6988n2, 0);
        j.a(B.g(aVar), 2, 0, i.c(-1535817062, true, new B(this.f76546d, this.f76547e, this.f76548f, this.f76549g), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        return Unit.f62964a;
    }
}
