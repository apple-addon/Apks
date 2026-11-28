package la;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import mh.C20704w;
import p135G5.C1550f;
import p294O0.InterfaceC4280i;
import p361R4.C5012i;
import p368Rb.C5046A;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p930wa.C24637v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C20140A1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65089a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65090b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f65091c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f65092d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f65093e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f65094f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f65095g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21233l f65096h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC8529f f65097j;

    public /* synthetic */ C20140A1(MediaEntity mediaEntity, InterfaceC4280i interfaceC4280i, C20704w c20704w, String str, C5046A c5046a, C5012i c5012i, C1550f c1550f, int i10) {
        this.f65092d = mediaEntity;
        this.f65093e = interfaceC4280i;
        this.f65094f = c20704w;
        this.f65090b = str;
        this.f65095g = c5046a;
        this.f65096h = c5012i;
        this.f65097j = c1550f;
        this.f65091c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f65089a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f65091c | 1);
                MediaEntity mediaEntity = (MediaEntity) this.f65092d;
                C20704w c20704w = (C20704w) this.f65094f;
                C5046A c5046a = (C5046A) this.f65095g;
                C5012i c5012i = (C5012i) this.f65096h;
                C1550f c1550f = (C1550f) this.f65097j;
                C20143B1.m26671c(mediaEntity, (InterfaceC4280i) this.f65093e, c20704w, this.f65090b, c5046a, c5012i, c1550f, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                List list = (List) this.f65094f;
                List list2 = (List) this.f65095g;
                InterfaceC21233l interfaceC21233l = this.f65096h;
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) this.f65097j;
                C24637v.m30675d(this.f65090b, (List) this.f65092d, (List) this.f65093e, this.f65091c, list, list2, interfaceC21233l, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C20140A1(String str, List list, List list2, int i10, List list3, List list4, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, int i11) {
        this.f65090b = str;
        this.f65092d = list;
        this.f65093e = list2;
        this.f65091c = i10;
        this.f65094f = list3;
        this.f65095g = list4;
        this.f65096h = interfaceC21233l;
        this.f65097j = interfaceC21233l2;
    }
}
