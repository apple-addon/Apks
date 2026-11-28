package p421uc;

import H0.i;
import X2.s;
import Y2.e;
import android.graphics.Bitmap;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.f;
import p135g3.j;
import p135g3.t;
import p135g3.z;
import p302oc.b;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x implements q<z, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f76702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f76703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f76704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f76706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f76707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f76709h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f76710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f76711k;

    public x(float f10, Bitmap bitmap, int i10, String str, boolean z10, e eVar, String str2, float f11, String str3, String str4) {
        this.f76702a = f10;
        this.f76703b = bitmap;
        this.f76704c = i10;
        this.f76705d = str;
        this.f76706e = z10;
        this.f76707f = eVar;
        this.f76708g = str2;
        this.f76709h = f11;
        this.f76710j = str3;
        this.f76711k = str4;
    }

    @Override // p308oi.q
    public final Unit invoke(z zVar, InterfaceC6988n interfaceC6988n, Integer num) {
        z Row = zVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Row, "$this$Row");
        String str = this.f76705d;
        Bitmap bitmap = this.f76703b;
        int i10 = this.f76704c;
        float f10 = this.f76702a;
        f.a(null, null, i.c(662001673, true, new u(bitmap, i10, f10, str), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 3);
        j.a(t.d(B.d(s.a.f25535a, f10), b.f67341j, 0.0f, 0.0f, 0.0f, 14), 2, 0, i.c(296636657, true, new w(this.f76706e, this.f76707f, this.f76708g, this.f76709h, this.f76710j, this.f76711k), interfaceC6988n2), interfaceC6988n2, 3072, 4);
        return Unit.f62964a;
    }
}
