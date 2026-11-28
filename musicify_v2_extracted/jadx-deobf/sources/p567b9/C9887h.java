package p567b9;

import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import gi.AbstractC18781i;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p073D7.C0802h;
import p073D7.InterfaceC0810p;
import p073D7.InterfaceC0815u;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p807p0.C21369x0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9887h implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36072a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36073b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36074c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C9887h(InterfaceC4052G interfaceC4052G, InterfaceC21233l interfaceC21233l) {
        this.f36072a = 1;
        this.f36073b = interfaceC4052G;
        this.f36074c = (AbstractC18781i) interfaceC21233l;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [gi.i, oi.l] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f36074c;
        Object obj2 = this.f36073b;
        switch (this.f36072a) {
            case 0:
                Date date = (Date) obj2;
                if (date != null) {
                    int i10 = ChildAccountCreationBirthdayFragment.f44536e;
                    ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment = (ChildAccountCreationBirthdayFragment) obj;
                    ChildAccount childAccountM14181y1 = childAccountCreationBirthdayFragment.m14181y1();
                    if (childAccountM14181y1 != null) {
                        String str = new SimpleDateFormat("yyyy/MM/dd", Locale.ROOT).format(date);
                        C19981l.m26524f(str, "format(...)");
                        childAccountM14181y1.birthday = str;
                    }
                    GregorianCalendar gregorianCalendar = new GregorianCalendar();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    Calendar calendar2 = Calendar.getInstance();
                    int i11 = calendar2.get(1) - calendar.get(1);
                    int i12 = calendar2.get(6);
                    if (gregorianCalendar.isLeapYear(calendar2.get(1)) && calendar2.get(2) > 1) {
                        i12--;
                    }
                    int i13 = calendar.get(6);
                    if (gregorianCalendar.isLeapYear(calendar.get(1)) && calendar.get(2) > 1) {
                        i13--;
                    }
                    if (i12 < i13) {
                        i11--;
                    }
                    if (i11 < 0 || i11 >= childAccountCreationBirthdayFragment.m14175t1().getMaximumChildAge()) {
                        childAccountCreationBirthdayFragment.m14178w1(childAccountCreationBirthdayFragment.getString(R.string.error_invalid_birthday_title), childAccountCreationBirthdayFragment.getString(R.string.error_invalid_birthday_body), new C0324k0(1));
                    } else {
                        C3671p.m5699p(C0953M.m1666g(childAccountCreationBirthdayFragment), R.id.family_child_account_parental_disclosure_fragment, null, null, null, 14);
                    }
                }
                return Unit.f64582a;
            case 1:
                C4101g.m6221c((InterfaceC4052G) obj2, null, EnumC4056I.UNDISPATCHED, new C21369x0((AbstractC18781i) obj, null), 1);
                return Unit.f64582a;
            default:
                Map trackStates = (Map) ((InterfaceC25623t0) obj2).getValue();
                C0802h item = ((InterfaceC0810p.b) obj).f2736a;
                C19981l.m26525g(trackStates, "trackStates");
                C19981l.m26525g(item, "item");
                InterfaceC0815u interfaceC0815u = (InterfaceC0815u) trackStates.get(item.f2695c.f2713a);
                return interfaceC0815u == null ? InterfaceC0815u.b.f2754a : interfaceC0815u;
        }
    }

    public /* synthetic */ C9887h(Object obj, int i10, Object obj2) {
        this.f36072a = i10;
        this.f36073b = obj;
        this.f36074c = obj2;
    }
}
