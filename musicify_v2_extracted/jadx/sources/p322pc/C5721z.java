package p322pc;

import H0.i;
import X2.j;
import X2.s;
import android.text.SpannableString;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.B;
import p135g3.C4987a;
import p135g3.D;
import p135g3.f;
import p135g3.k;
import p236l3.e;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p302oc.b;
import p302oc.c;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5721z implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f68546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f68547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f68550e;

    public C5721z(float f10, boolean z10, InterfaceC5482a interfaceC5482a, float f11, Integer num) {
        this.f68546a = f10;
        this.f68547b = z10;
        this.f68548c = interfaceC5482a;
        this.f68549d = f11;
        this.f68550e = num;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x006c A[PHI: r9
      0x006c: PHI (r9v11 java.lang.String) = (r9v9 java.lang.String), (r9v14 java.lang.String), (r9v15 java.lang.String) binds: [B:16:0x007a, B:13:0x0072, B:9:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        String title;
        String str;
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        s.a aVar = s.a.f25535a;
        float f10 = this.f68546a;
        s sVarE = B.e(aVar, f10);
        C4987a c4987a = C4987a.f58551h;
        InterfaceC5482a interfaceC5482a = this.f68548c;
        f.a(sVarE, c4987a, i.c(-1261189320, true, new C5720y(f10, interfaceC5482a, this.f68550e), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 0);
        if (this.f68547b) {
            D.a(B.d(aVar, b.f67352v), interfaceC6988n2, 0);
            p236l3.f fVarA = c.a(c.f67361f, ((a) interfaceC6988n2.y(j.f25520e)).f57863t, interfaceC6988n2, 0);
            if (interfaceC5482a.isExplicit()) {
                O o10 = O.f65263a;
                String title2 = interfaceC5482a.getTitle();
                o10.getClass();
                SpannableString spannableStringB = O.b(title2);
                if ((spannableStringB == null || (title = spannableStringB.toString()) == null) && (title = interfaceC5482a.getTitle()) == null) {
                    str = "";
                } else {
                    str = title;
                }
            } else {
                title = interfaceC5482a.getTitle();
                if (title == null) {
                    str = "";
                } else {
                    str = title;
                }
            }
            e.a(str, B.g(B.c(aVar)), fVarA, ((double) this.f68549d) > 1.5d ? 3 : 2, interfaceC6988n2, 0, 0);
        }
        return Unit.f62964a;
    }
}
