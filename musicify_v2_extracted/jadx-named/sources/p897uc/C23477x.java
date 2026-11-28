package p897uc;

import android.graphics.Bitmap;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p500Y2.C7900e;
import p651g3.C18637B;
import p651g3.C18646f;
import p651g3.C18650j;
import p651g3.C18660t;
import p651g3.InterfaceC18666z;
import p797oc.C21181b;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: uc.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23477x implements InterfaceC21238q<InterfaceC18666z, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f78453a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Bitmap f78454b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f78455c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f78456d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f78457e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7900e f78458f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f78459g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f78460h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f78461j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f78462k;

    public C23477x(float f10, Bitmap bitmap, int i10, String str, boolean z10, C7900e c7900e, String str2, float f11, String str3, String str4) {
        this.f78453a = f10;
        this.f78454b = bitmap;
        this.f78455c = i10;
        this.f78456d = str;
        this.f78457e = z10;
        this.f78458f = c7900e;
        this.f78459g = str2;
        this.f78460h = f11;
        this.f78461j = str3;
        this.f78462k = str4;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC18666z interfaceC18666z, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC18666z Row = interfaceC18666z;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(Row, "$this$Row");
        String str = this.f78456d;
        Bitmap bitmap = this.f78454b;
        int i10 = this.f78455c;
        float f10 = this.f78453a;
        C18646f.m24781a(null, null, C1853i.m3073c(662001673, true, new C23474u(bitmap, i10, f10, str), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 3);
        C18650j.m24782a(C18660t.m24789d(C18637B.m24771d(InterfaceC7616s.a.f25880a, f10), C21181b.f69016j, 0.0f, 0.0f, 0.0f, 14), 2, 0, C1853i.m3073c(296636657, true, new C23476w(this.f78457e, this.f78458f, this.f78459g, this.f78460h, this.f78461j, this.f78462k), interfaceC25604n2), interfaceC25604n2, 3072, 4);
        return Unit.f64582a;
    }
}
