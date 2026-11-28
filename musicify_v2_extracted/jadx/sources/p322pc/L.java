package p322pc;

import Gj.A;
import X2.j;
import android.content.Context;
import android.text.SpannableString;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.k;
import p236l3.e;
import p236l3.f;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p302oc.c;
import p308oi.q;
import p506z0.E1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f68387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f68388d;

    public L(String str, InterfaceC5482a interfaceC5482a, String str2, float f10) {
        this.f68385a = str;
        this.f68386b = interfaceC5482a;
        this.f68387c = str2;
        this.f68388d = f10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007b A[PHI: r11
      0x007b: PHI (r11v13 java.lang.String) = (r11v12 java.lang.String), (r11v18 java.lang.String) binds: [B:21:0x0081, B:17:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        String title;
        String string;
        String str;
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        interfaceC6988n2.P(1598820952);
        if (((Context) interfaceC6988n2.y(j.f25517b)).getResources().getConfiguration().fontScale <= 1.2d && (str = this.f68385a) != null) {
            e.a(str, null, c.a(c.f67363h, ((a) interfaceC6988n2.y(j.f25520e)).f57849e, interfaceC6988n2, 4), 1, interfaceC6988n2, 3072, 2);
        }
        interfaceC6988n2.J();
        InterfaceC5482a interfaceC5482a = this.f68386b;
        String str2 = "";
        if (interfaceC5482a.isExplicit()) {
            O o10 = O.f65263a;
            String title2 = interfaceC5482a.getTitle();
            o10.getClass();
            SpannableString spannableStringB = O.b(title2);
            if (spannableStringB == null || (string = spannableStringB.toString()) == null) {
                title = interfaceC5482a.getTitle();
                if (title != null) {
                    str2 = title;
                }
            } else {
                str2 = string;
            }
        } else {
            title = interfaceC5482a.getTitle();
            if (title != null) {
                str2 = title;
            }
        }
        f fVar = c.f67358c;
        E1 e10 = j.f25520e;
        f fVarA = c.a(fVar, ((a) interfaceC6988n2.y(e10)).f57863t, interfaceC6988n2, 4);
        float f10 = this.f68388d;
        String str3 = this.f68387c;
        e.a(str2, null, fVarA, ((str3 == null || A.Q(str3)) && ((double) f10) < 1.5d) ? 2 : 1, interfaceC6988n2, 0, 2);
        if (str3 != null && !A.Q(str3) && f10 < 1.5d) {
            e.a(this.f68387c, null, c.a(c.f67359d, ((a) interfaceC6988n2.y(e10)).f57849e, interfaceC6988n2, 4), 1, interfaceC6988n2, 3072, 2);
        }
        return Unit.f62964a;
    }
}
