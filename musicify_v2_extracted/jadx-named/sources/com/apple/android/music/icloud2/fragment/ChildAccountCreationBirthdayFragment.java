package com.apple.android.music.icloud2.fragment;

import android.content.Context;
import android.provider.Settings;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.settings2.model.AbstractC15100b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p151H0.C1853i;
import p234L0.C3411d;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C6111o2;
import p477X.C7543f;
import p548a9.C8458o;
import p558b0.C9592D1;
import p567b9.AbstractC9876b;
import p567b9.C9850B;
import p567b9.C9886g;
import p567b9.C9887h;
import p712ja.C19374E0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, m26487d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;", "Lb9/b;", "<init>", "()V", "", "chosenDateMillis", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChildAccountCreationBirthdayFragment extends AbstractC9876b {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f44536e = 0;

    /* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12459a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Date f44537a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ChildAccountCreationBirthdayFragment f44538b;

        public C12459a(Date date, ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment) {
            this.f44537a = date;
            this.f44538b = childAccountCreationBirthdayFragment;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.confirm);
                Date date = this.f44537a;
                boolean z10 = date != null;
                interfaceC25604n2.mo31810P(-1993456807);
                boolean zMo31797C = interfaceC25604n2.mo31797C(date);
                ChildAccountCreationBirthdayFragment childAccountCreationBirthdayFragment = this.f44538b;
                boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(childAccountCreationBirthdayFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C9887h(date, 0, childAccountCreationBirthdayFragment);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8458o.m10968a(strM6520s, z10, 0, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0, 4);
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p567b9.AbstractC9873Z
    /* JADX INFO: renamed from: s1 */
    public final void mo14174s1(InterfaceC25604n interfaceC25604n, int i10) {
        String str;
        DateFormat dateFormat;
        int i11 = 1;
        interfaceC25604n.mo31810P(-835266684);
        Object[] objArr = new Object[0];
        interfaceC25604n.mo31810P(487579432);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            objMo31795A = new C9886g(0);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, interfaceC25604n, 48);
        Long l = (Long) interfaceC25623t0.getValue();
        Date date = l != null ? new Date(l.longValue()) : null;
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.add_child_birthday_edit_hint);
        Object obj2 = (Long) interfaceC25623t0.getValue();
        interfaceC25604n.mo31810P(487589962);
        boolean zMo31809O = interfaceC25604n.mo31809O(obj2) | interfaceC25604n.mo31809O(strM6520s);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            C9592D1 c9592d1 = new C9592D1(interfaceC25623t0, 1);
            if (date != null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                String string = Settings.System.getString(contextM15193a.getContentResolver(), "date_format");
                if (string == null || string.length() == 0) {
                    dateFormat = android.text.format.DateFormat.getDateFormat(contextM15193a);
                    if (dateFormat == null) {
                        dateFormat = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault());
                    }
                } else {
                    dateFormat = new SimpleDateFormat(string, Locale.getDefault());
                }
                String str2 = dateFormat.format(date);
                C19981l.m26524f(str2, "format(...)");
                str = str2;
            } else {
                str = null;
            }
            objMo31795A2 = C0354c.m568l(new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(strM6520s, null, false, str, null, new C7543f(this, date, c9592d1, i11), 494)), null, 59));
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        List list = (List) objMo31795A2;
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f);
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        C6111o2.m8434a(list, (C19374E0) this.f36010b.getValue(), null, null, C4303q.m6520s(interfaceC25604n, R.string.add_child_confirm_birthday_actionbar), 0.0f, null, C9850B.f35949a, C1853i.m3073c(-536710014, true, new C12459a(date, this), interfaceC25604n), interfaceC25604n, 113246208, 108);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }
}
