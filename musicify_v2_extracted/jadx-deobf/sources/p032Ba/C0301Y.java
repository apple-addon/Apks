package p032Ba;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import kotlin.Unit;
import p388Sa.C5819x;
import p418U.C6509L;
import p803oi.InterfaceC21237p;
import p920w0.C23900F0;
import p920w0.C24004U0;
import p941x0.AbstractC24786M;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0301Y implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1044a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1045b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1046c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1047d;

    public /* synthetic */ C0301Y(int i10, int i11, Object obj, Object obj2) {
        this.f1044a = i11;
        this.f1046c = obj;
        this.f1047d = obj2;
        this.f1045b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f1047d;
        Object obj4 = this.f1046c;
        int i10 = this.f1045b;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f1044a) {
            case 0:
                num.getClass();
                ((C0322j0) obj4).m549f(i10, C13017o.m16738m(385), (C6509L) obj3, interfaceC25604n);
                break;
            case 1:
                num.intValue();
                int i11 = InternalDebugSettingsFragment.f50743l0;
                ((InternalDebugSettingsFragment) obj4).m19000s1((C5819x) obj3, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
            default:
                num.intValue();
                C24004U0.m30344g((C23900F0) obj4, (AbstractC24786M) obj3, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C0301Y(C0322j0 c0322j0, C6509L c6509l, int i10, int i11) {
        this.f1044a = 0;
        this.f1046c = c0322j0;
        this.f1047d = c6509l;
        this.f1045b = i10;
    }
}
