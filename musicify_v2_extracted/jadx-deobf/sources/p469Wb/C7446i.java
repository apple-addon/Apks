package p469Wb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.C21866j;
import p970y7.C25304O;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Wb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7446i implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25237a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f25238b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f25239c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f25240d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f25241e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f25242f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f25243g;

    public /* synthetic */ C7446i(InterfaceC4280i interfaceC4280i, Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f25237a = i11;
        this.f25238b = interfaceC4280i;
        this.f25240d = obj;
        this.f25241e = obj2;
        this.f25242f = obj3;
        this.f25243g = obj4;
        this.f25239c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25237a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f25239c | 1);
                C7435A c7435a = (C7435A) this.f25242f;
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f25243g;
                C7455r.m9891c(this.f25238b, (List) this.f25240d, (List) this.f25241e, c7435a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f25239c | 1);
                String str = (String) this.f25242f;
                String str2 = (String) this.f25243g;
                C25304O.m31370a(this.f25238b, (MediaEntity) this.f25240d, (C21866j) this.f25241e, str, str2, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
