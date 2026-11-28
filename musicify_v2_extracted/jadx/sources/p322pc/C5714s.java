package p322pc;

import X2.j;
import android.text.SpannableString;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p114f3.a;
import p135g3.k;
import p236l3.e;
import p263mc.InterfaceC5482a;
import p263mc.O;
import p302oc.c;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: pc.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5714s implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5482a f68528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f68529b;

    public C5714s(float f10, InterfaceC5482a interfaceC5482a) {
        this.f68528a = interfaceC5482a;
        this.f68529b = f10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    /* JADX WARN: Code duplicated, block: B:13:0x0039 A[PHI: r8
      0x0039: PHI (r8v4 java.lang.String) = (r8v3 java.lang.String), (r8v6 java.lang.String) binds: [B:15:0x003f, B:11:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        String title;
        String str;
        String string;
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        InterfaceC5482a interfaceC5482a = this.f68528a;
        if (interfaceC5482a.isExplicit()) {
            O o10 = O.f65263a;
            String title2 = interfaceC5482a.getTitle();
            o10.getClass();
            SpannableString spannableStringB = O.b(title2);
            if (spannableStringB == null || (string = spannableStringB.toString()) == null) {
                title = interfaceC5482a.getTitle();
                if (title == null) {
                    str = "";
                } else {
                    str = title;
                }
            } else {
                str = string;
            }
        } else {
            title = interfaceC5482a.getTitle();
            if (title == null) {
                str = "";
            } else {
                str = title;
            }
        }
        e.a(str, null, c.a(c.f67358c, ((a) interfaceC6988n2.y(j.f25520e)).f57863t, interfaceC6988n2, 4), ((double) this.f68529b) < 1.5d ? 2 : 1, interfaceC6988n2, 0, 2);
        return Unit.f62964a;
    }
}
