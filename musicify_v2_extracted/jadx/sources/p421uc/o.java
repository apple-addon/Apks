package p421uc;

import H0.i;
import X2.C2699a;
import X2.C2703e;
import X2.D;
import X2.E;
import X2.s;
import Y2.e;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p135g3.B;
import p135g3.j;
import p135g3.k;
import p302oc.b;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f76653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f76654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f76655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f76656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f76659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f76660h;

    public o(Bitmap bitmap, int i10, String str, String str2, String str3, String str4, boolean z10, e eVar) {
        this.f76653a = bitmap;
        this.f76654b = i10;
        this.f76655c = str;
        this.f76656d = str2;
        this.f76657e = str3;
        this.f76658f = str4;
        this.f76659g = z10;
        this.f76660h = eVar;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        Bitmap bitmap = this.f76653a;
        E c2703e = bitmap != null ? new C2703e(bitmap) : new C2699a(this.f76654b);
        s.a aVar = s.a.f25535a;
        D.a(c2703e, this.f76655c, Column.a(B.g(aVar)), 1, null, interfaceC6988n2, 0, 16);
        p135g3.D.a(B.d(aVar, b.f67328X), interfaceC6988n2, 0);
        j.a(B.g(aVar), 0, 1, i.c(1762653642, true, new n(this.f76656d, this.f76657e, this.f76658f, this.f76659g, this.f76660h), interfaceC6988n2), interfaceC6988n2, 3072, 2);
        return Unit.f62964a;
    }
}
