package p912v7;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0100f;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p315P0.C4569o;
import p377S.InterfaceC5635v;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25661T;
import p985z1.C25662U;
import p985z1.C25665X;

/* JADX INFO: renamed from: v7.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23679D implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f79185a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23684I f79186b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f79187c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0100f f79188d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f79189e;

    public C23679D(String str, C23684I c23684i, boolean z10, C0100f c0100f, long j10) {
        this.f79185a = str;
        this.f79186b = c23684i;
        this.f79187c = z10;
        this.f79188d = c0100f;
        this.f79189e = j10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        String str;
        InterfaceC5635v BoxWithConstraints = interfaceC5635v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1626093855);
            C23684I c23684i = this.f79186b;
            C25665X c25665xM6874o = C4569o.m6874o(c23684i, true, interfaceC25604n2);
            C25661T c25661tM31983a = C25662U.m31983a(interfaceC25604n2);
            int iM6453h = C4287a.m6453h(BoxWithConstraints.mo8235c());
            interfaceC25604n2.mo31810P(2118291533);
            String str2 = this.f79185a;
            boolean zMo31815e = interfaceC25604n2.mo31815e(iM6453h) | interfaceC25604n2.mo31809O(str2) | interfaceC25604n2.mo31809O(c23684i) | interfaceC25604n2.mo31809O(c25661tM31983a);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
                str = str2;
                objMo31795A = Boolean.valueOf(C25661T.m31981a(c25661tM31983a, str, c25665xM6874o, 0, C4288b.m6460b(C4287a.m6453h(BoxWithConstraints.mo8235c()), 0, 13), 984).f88232b.f88320f == 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            } else {
                str = str2;
            }
            boolean zBooleanValue = ((Boolean) objMo31795A).booleanValue();
            interfaceC25604n2.mo31804J();
            if (!zBooleanValue) {
                c25665xM6874o = C4569o.m6874o(c23684i, false, interfaceC25604n2);
            }
            C25665X c25665x = c25665xM6874o;
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(interfaceC4280iM4801c, "com.apple.android.music:id/artist_name", interfaceC25604n2);
            boolean z10 = this.f79187c;
            if (z10) {
                interfaceC4280iM19296b = interfaceC4280iM19296b.mo6436d1(C23680E.f79190a);
            }
            if (!z10) {
                interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4801c, false, null, null, this.f79188d, 15);
            }
            C23995S5.m30325b(str, interfaceC4280iM19296b.mo6436d1(interfaceC4280iM4801c), this.f79189e, 0L, null, null, null, 0L, null, null, 0L, 2, false, 3, 0, null, c25665x, interfaceC25604n2, 0, C13449BR.showDescription, 110584);
        }
        return Unit.f64582a;
    }
}
