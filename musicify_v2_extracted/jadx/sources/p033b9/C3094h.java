package p033b9;

import Ba.k0;
import D7.h;
import D7.u;
import E1.M;
import M9.p;
import Nj.C1699g;
import Nj.G;
import Nj.I;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import p150gi.i;
import p308oi.a;
import p308oi.l;
import p311p0.x0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3094h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35527c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C3094h(G g10, l lVar) {
        this.f35525a = 1;
        this.f35526b = g10;
        this.f35527c = (i) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [gi.i, oi.l] */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f35527c;
        Object obj2 = this.f35526b;
        switch (this.f35525a) {
            case 0:
                Date date = (Date) obj2;
                if (date != null) {
                    int i10 = ChildAccountCreationBirthdayFragment.f43318e;
                    ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment = (ChildAccountCreationBirthdayFragment) obj;
                    ChildAccount childAccountY1 = childAccountCreationBirthdayFragment.y1();
                    if (childAccountY1 != null) {
                        String str = new SimpleDateFormat("yyyy/MM/dd", Locale.ROOT).format(date);
                        kotlin.jvm.internal.l.f(str, "format(...)");
                        childAccountY1.birthday = str;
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
                    if (i11 < 0 || i11 >= childAccountCreationBirthdayFragment.t1().getMaximumChildAge()) {
                        childAccountCreationBirthdayFragment.w1(childAccountCreationBirthdayFragment.getString(R.string.error_invalid_birthday_title), childAccountCreationBirthdayFragment.getString(R.string.error_invalid_birthday_body), new k0(1));
                    } else {
                        p.p(M.g(childAccountCreationBirthdayFragment), R.id.family_child_account_parental_disclosure_fragment, null, null, null, 14);
                    }
                }
                return Unit.f62964a;
            case 1:
                C1699g.c((G) obj2, null, I.UNDISPATCHED, new x0((i) obj, null), 1);
                return Unit.f62964a;
            default:
                Map trackStates = (Map) ((InterfaceC7000t0) obj2).getValue();
                h item = ((D7.p.b) obj).f2734a;
                kotlin.jvm.internal.l.g(trackStates, "trackStates");
                kotlin.jvm.internal.l.g(item, "item");
                u uVar = (u) trackStates.get(item.f2693c.f2711a);
                return uVar == null ? u.b.f2752a : uVar;
        }
    }

    public /* synthetic */ C3094h(Object obj, int i10, Object obj2) {
        this.f35525a = i10;
        this.f35526b = obj;
        this.f35527c = obj2;
    }
}
