package p477X;

import com.apple.android.music.common.fragment.C11885c;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import java.util.Date;
import kotlin.Unit;
import p174I3.C2256z;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p558b0.C9592D1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p920w0.C23930J2;
import p920w0.C24154n4;
import p920w0.EnumC24162o4;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: X.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7543f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25638a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25639b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25640c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f25641d;

    public /* synthetic */ C7543f(Object obj, Object obj2, Object obj3, int i10) {
        this.f25638a = i10;
        this.f25639b = obj;
        this.f25640c = obj2;
        this.f25641d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f25640c;
        Object obj2 = this.f25641d;
        Object obj3 = this.f25639b;
        switch (this.f25638a) {
            case 0:
                return new C7515C((InterfaceC21239r) ((InterfaceC25623t0) obj3).getValue(), (InterfaceC21233l) ((InterfaceC25623t0) obj).getValue(), ((Number) ((InterfaceC21222a) obj2).invoke()).intValue());
            case 1:
                int i10 = ChildAccountCreationBirthdayFragment.f44536e;
                ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment = (ChildAccountCreationBirthdayFragment) obj3;
                childAccountCreationBirthdayFragment.getClass();
                C11885c c11885c = new C11885c();
                Date date = (Date) obj;
                if (date != null) {
                    c11885c.f42734b = date;
                }
                c11885c.f42733a = new C2256z((C9592D1) obj2);
                c11885c.show(childAccountCreationBirthdayFragment.getChildFragmentManager(), C11885c.class.getSimpleName());
                return Unit.f64582a;
            default:
                if (((C24154n4) obj3).f81236d.f84559d.invoke(EnumC24162o4.Expanded).booleanValue()) {
                    C4101g.m6221c((InterfaceC4052G) obj, null, null, new C23930J2((C24154n4) obj2, null), 3);
                }
                return Boolean.TRUE;
        }
    }
}
